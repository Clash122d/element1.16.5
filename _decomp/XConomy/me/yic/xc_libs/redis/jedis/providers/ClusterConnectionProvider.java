// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.providers;

import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.redis.jedis.ClusterCommandArguments;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.ConnectionPool;
import java.util.Map;
import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.exceptions.JedisClusterOperationException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.Connection;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import me.yic.xc_libs.redis.jedis.JedisClientConfig;
import me.yic.xc_libs.redis.jedis.HostAndPort;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.JedisClusterInfoCache;

public class ClusterConnectionProvider implements ConnectionProvider
{
    protected final JedisClusterInfoCache cache;
    
    public ClusterConnectionProvider(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig) {
        this.cache = new JedisClusterInfoCache(clientConfig, clusterNodes);
        this.initializeSlotsCache(clusterNodes, clientConfig);
    }
    
    public ClusterConnectionProvider(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig) {
        this.cache = new JedisClusterInfoCache(clientConfig, poolConfig, clusterNodes);
        this.initializeSlotsCache(clusterNodes, clientConfig);
    }
    
    private void initializeSlotsCache(final Set<HostAndPort> startNodes, final JedisClientConfig clientConfig) {
        final ArrayList<HostAndPort> startNodeList = new ArrayList<HostAndPort>(startNodes);
        Collections.shuffle(startNodeList);
        for (final HostAndPort hostAndPort : startNodeList) {
            try (final Connection jedis = new Connection(hostAndPort, clientConfig)) {
                this.cache.discoverClusterNodesAndSlots(jedis);
                return;
            }
            catch (final JedisConnectionException ex) {
                continue;
            }
            break;
        }
        throw new JedisClusterOperationException("Could not initialize cluster slots cache.");
    }
    
    @Override
    public void close() {
        this.cache.reset();
    }
    
    public void renewSlotCache() {
        this.cache.renewClusterSlots(null);
    }
    
    public void renewSlotCache(final Connection jedis) {
        this.cache.renewClusterSlots(jedis);
    }
    
    public Map<String, ConnectionPool> getNodes() {
        return this.cache.getNodes();
    }
    
    public HostAndPort getNode(final int slot) {
        return (slot >= 0) ? this.cache.getSlotNode(slot) : null;
    }
    
    public Connection getConnection(final HostAndPort node) {
        return (node != null) ? this.cache.setupNodeIfNotExist(node).getResource() : this.getConnection();
    }
    
    @Override
    public Connection getConnection(final CommandArguments args) {
        final int slot = ((ClusterCommandArguments)args).getCommandHashSlot();
        return (slot >= 0) ? this.getConnectionFromSlot(slot) : this.getConnection();
    }
    
    @Override
    public Connection getConnection() {
        final List<ConnectionPool> pools = this.cache.getShuffledNodesPool();
        JedisException suppressed = null;
        for (final ConnectionPool pool : pools) {
            Connection jedis = null;
            try {
                jedis = pool.getResource();
                if (jedis == null) {
                    continue;
                }
                jedis.ping();
                return jedis;
            }
            catch (final JedisException ex) {
                if (suppressed == null) {
                    suppressed = ex;
                }
                if (jedis == null) {
                    continue;
                }
                jedis.close();
                continue;
            }
            break;
        }
        final JedisClusterOperationException noReachableNode = new JedisClusterOperationException("No reachable node in cluster.");
        if (suppressed != null) {
            noReachableNode.addSuppressed(suppressed);
        }
        throw noReachableNode;
    }
    
    public Connection getConnectionFromSlot(final int slot) {
        ConnectionPool connectionPool = this.cache.getSlotPool(slot);
        if (connectionPool != null) {
            return connectionPool.getResource();
        }
        this.renewSlotCache();
        connectionPool = this.cache.getSlotPool(slot);
        if (connectionPool != null) {
            return connectionPool.getResource();
        }
        return this.getConnection();
    }
}
