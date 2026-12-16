// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.HashSet;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import java.util.HashMap;
import java.util.Set;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.Map;

public class JedisClusterInfoCache
{
    private final Map<String, ConnectionPool> nodes;
    private final Map<Integer, ConnectionPool> slots;
    private final Map<Integer, HostAndPort> slotNodes;
    private final ReentrantReadWriteLock rwl;
    private final Lock r;
    private final Lock w;
    private final Lock rediscoverLock;
    private final GenericObjectPoolConfig<Connection> poolConfig;
    private final JedisClientConfig clientConfig;
    private final Set<HostAndPort> startNodes;
    private static final int MASTER_NODE_INDEX = 2;
    
    @Deprecated
    public JedisClusterInfoCache(final JedisClientConfig clientConfig) {
        this(clientConfig, new GenericObjectPoolConfig<Connection>());
    }
    
    @Deprecated
    public JedisClusterInfoCache(final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(clientConfig, poolConfig, null);
    }
    
    public JedisClusterInfoCache(final JedisClientConfig clientConfig, final Set<HostAndPort> startNodes) {
        this(clientConfig, new GenericObjectPoolConfig<Connection>(), startNodes);
    }
    
    public JedisClusterInfoCache(final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig, final Set<HostAndPort> startNodes) {
        this.nodes = new HashMap<String, ConnectionPool>();
        this.slots = new HashMap<Integer, ConnectionPool>();
        this.slotNodes = new HashMap<Integer, HostAndPort>();
        this.rwl = new ReentrantReadWriteLock();
        this.r = this.rwl.readLock();
        this.w = this.rwl.writeLock();
        this.rediscoverLock = new ReentrantLock();
        this.poolConfig = poolConfig;
        this.clientConfig = clientConfig;
        this.startNodes = startNodes;
    }
    
    public void discoverClusterNodesAndSlots(final Connection jedis) {
        final List<Object> slotsInfo = this.executeClusterSlots(jedis);
        this.w.lock();
        try {
            this.reset();
            for (final Object slotInfoObj : slotsInfo) {
                final List<Object> slotInfo = (List<Object>)slotInfoObj;
                if (slotInfo.size() <= 2) {
                    continue;
                }
                final List<Integer> slotNums = this.getAssignedSlotArray(slotInfo);
                for (int size = slotInfo.size(), i = 2; i < size; ++i) {
                    final List<Object> hostInfos = slotInfo.get(i);
                    if (!hostInfos.isEmpty()) {
                        final HostAndPort targetNode = this.generateHostAndPort(hostInfos);
                        this.setupNodeIfNotExist(targetNode);
                        if (i == 2) {
                            this.assignSlotsToNode(slotNums, targetNode);
                        }
                    }
                }
            }
        }
        finally {
            this.w.unlock();
        }
    }
    
    public void renewClusterSlots(final Connection jedis) {
        if (this.rediscoverLock.tryLock()) {
            try {
                if (jedis != null) {
                    try {
                        this.discoverClusterSlots(jedis);
                        return;
                    }
                    catch (final JedisException ex) {}
                }
                if (this.startNodes != null) {
                    for (final HostAndPort hostAndPort : this.startNodes) {
                        try (final Connection j = new Connection(hostAndPort, this.clientConfig)) {
                            this.discoverClusterSlots(j);
                            return;
                        }
                        catch (final JedisException ex2) {
                            continue;
                        }
                        break;
                    }
                }
                for (final ConnectionPool jp : this.getShuffledNodesPool()) {
                    try (final Connection j = jp.getResource()) {
                        if (this.startNodes != null && this.startNodes.contains(j.getHostAndPort())) {
                            continue;
                        }
                        this.discoverClusterSlots(j);
                        return;
                    }
                    catch (final JedisException ex3) {
                        continue;
                    }
                    break;
                }
            }
            finally {
                this.rediscoverLock.unlock();
            }
        }
    }
    
    private void discoverClusterSlots(final Connection jedis) {
        final List<Object> slotsInfo = this.executeClusterSlots(jedis);
        this.w.lock();
        try {
            this.slots.clear();
            this.slotNodes.clear();
            final Set<String> hostAndPortKeys = new HashSet<String>();
            for (final Object slotInfoObj : slotsInfo) {
                final List<Object> slotInfo = (List<Object>)slotInfoObj;
                if (slotInfo.size() <= 2) {
                    continue;
                }
                final List<Integer> slotNums = this.getAssignedSlotArray(slotInfo);
                for (int size = slotInfo.size(), i = 2; i < size; ++i) {
                    final List<Object> hostInfos = slotInfo.get(i);
                    if (!hostInfos.isEmpty()) {
                        final HostAndPort targetNode = this.generateHostAndPort(hostInfos);
                        hostAndPortKeys.add(getNodeKey(targetNode));
                        this.setupNodeIfNotExist(targetNode);
                        if (i == 2) {
                            this.assignSlotsToNode(slotNums, targetNode);
                        }
                    }
                }
            }
            final Iterator<Map.Entry<String, ConnectionPool>> entryIt = this.nodes.entrySet().iterator();
            while (entryIt.hasNext()) {
                final Map.Entry<String, ConnectionPool> entry = entryIt.next();
                if (!hostAndPortKeys.contains(entry.getKey())) {
                    final ConnectionPool pool = entry.getValue();
                    try {
                        if (pool != null) {
                            pool.destroy();
                        }
                    }
                    catch (final Exception ex) {}
                    entryIt.remove();
                }
            }
        }
        finally {
            this.w.unlock();
        }
    }
    
    private HostAndPort generateHostAndPort(final List<Object> hostInfos) {
        final String host = SafeEncoder.encode(hostInfos.get(0));
        final int port = hostInfos.get(1).intValue();
        return new HostAndPort(host, port);
    }
    
    public ConnectionPool setupNodeIfNotExist(final HostAndPort node) {
        this.w.lock();
        try {
            final String nodeKey = getNodeKey(node);
            final ConnectionPool existingPool = this.nodes.get(nodeKey);
            if (existingPool != null) {
                return existingPool;
            }
            final ConnectionPool nodePool = new ConnectionPool(node, this.clientConfig, this.poolConfig);
            this.nodes.put(nodeKey, nodePool);
            return nodePool;
        }
        finally {
            this.w.unlock();
        }
    }
    
    public void assignSlotToNode(final int slot, final HostAndPort targetNode) {
        this.w.lock();
        try {
            final ConnectionPool targetPool = this.setupNodeIfNotExist(targetNode);
            this.slots.put(slot, targetPool);
            this.slotNodes.put(slot, targetNode);
        }
        finally {
            this.w.unlock();
        }
    }
    
    public void assignSlotsToNode(final List<Integer> targetSlots, final HostAndPort targetNode) {
        this.w.lock();
        try {
            final ConnectionPool targetPool = this.setupNodeIfNotExist(targetNode);
            for (final Integer slot : targetSlots) {
                this.slots.put(slot, targetPool);
                this.slotNodes.put(slot, targetNode);
            }
        }
        finally {
            this.w.unlock();
        }
    }
    
    public ConnectionPool getNode(final String nodeKey) {
        this.r.lock();
        try {
            return this.nodes.get(nodeKey);
        }
        finally {
            this.r.unlock();
        }
    }
    
    public ConnectionPool getNode(final HostAndPort node) {
        return this.getNode(getNodeKey(node));
    }
    
    public ConnectionPool getSlotPool(final int slot) {
        this.r.lock();
        try {
            return this.slots.get(slot);
        }
        finally {
            this.r.unlock();
        }
    }
    
    public HostAndPort getSlotNode(final int slot) {
        this.r.lock();
        try {
            return this.slotNodes.get(slot);
        }
        finally {
            this.r.unlock();
        }
    }
    
    public Map<String, ConnectionPool> getNodes() {
        this.r.lock();
        try {
            return new HashMap<String, ConnectionPool>(this.nodes);
        }
        finally {
            this.r.unlock();
        }
    }
    
    public List<ConnectionPool> getShuffledNodesPool() {
        this.r.lock();
        try {
            final List<ConnectionPool> pools = new ArrayList<ConnectionPool>(this.nodes.values());
            Collections.shuffle(pools);
            return pools;
        }
        finally {
            this.r.unlock();
        }
    }
    
    public void reset() {
        this.w.lock();
        try {
            for (final ConnectionPool pool : this.nodes.values()) {
                try {
                    if (pool == null) {
                        continue;
                    }
                    pool.destroy();
                }
                catch (final RuntimeException ex) {}
            }
            this.nodes.clear();
            this.slots.clear();
            this.slotNodes.clear();
        }
        finally {
            this.w.unlock();
        }
    }
    
    public static String getNodeKey(final HostAndPort hnp) {
        return hnp.toString();
    }
    
    private List<Object> executeClusterSlots(final Connection jedis) {
        jedis.sendCommand(Protocol.Command.CLUSTER, "SLOTS");
        return jedis.getObjectMultiBulkReply();
    }
    
    private List<Integer> getAssignedSlotArray(final List<Object> slotInfo) {
        final List<Integer> slotNums = new ArrayList<Integer>();
        for (int slot = slotInfo.get(0).intValue(); slot <= slotInfo.get(1).intValue(); ++slot) {
            slotNums.add(slot);
        }
        return slotNums;
    }
}
