// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.providers;

import java.util.SortedMap;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.ShardedCommandArguments;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import java.util.Iterator;
import java.util.HashMap;
import me.yic.xc_libs.redis.jedis.DefaultJedisClientConfig;
import java.util.List;
import me.yic.xc_libs.redis.jedis.util.Hashing;
import me.yic.xc_libs.redis.jedis.Connection;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import me.yic.xc_libs.redis.jedis.JedisClientConfig;
import me.yic.xc_libs.redis.jedis.ConnectionPool;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.HostAndPort;
import java.util.TreeMap;

public class ShardedConnectionProvider implements ConnectionProvider
{
    private final TreeMap<Long, HostAndPort> nodes;
    private final Map<String, ConnectionPool> resources;
    private final JedisClientConfig clientConfig;
    private final GenericObjectPoolConfig<Connection> poolConfig;
    private final Hashing algo;
    
    public ShardedConnectionProvider(final List<HostAndPort> shards) {
        this(shards, DefaultJedisClientConfig.builder().build());
    }
    
    public ShardedConnectionProvider(final List<HostAndPort> shards, final JedisClientConfig clientConfig) {
        this(shards, clientConfig, new GenericObjectPoolConfig<Connection>());
    }
    
    public ShardedConnectionProvider(final List<HostAndPort> shards, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(shards, clientConfig, poolConfig, Hashing.MURMUR_HASH);
    }
    
    public ShardedConnectionProvider(final List<HostAndPort> shards, final JedisClientConfig clientConfig, final Hashing algo) {
        this(shards, clientConfig, new GenericObjectPoolConfig<Connection>(), algo);
    }
    
    public ShardedConnectionProvider(final List<HostAndPort> shards, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig, final Hashing algo) {
        this.nodes = new TreeMap<Long, HostAndPort>();
        this.resources = new HashMap<String, ConnectionPool>();
        this.clientConfig = clientConfig;
        this.poolConfig = poolConfig;
        this.algo = algo;
        this.initialize(shards);
    }
    
    private void initialize(final List<HostAndPort> shards) {
        for (int i = 0; i < shards.size(); ++i) {
            final HostAndPort shard = shards.get(i);
            for (int n = 0; n < 160; ++n) {
                final Long hash = this.algo.hash("SHARD-" + i + "-NODE-" + n);
                this.nodes.put(hash, shard);
                this.setupNodeIfNotExist(shard);
            }
        }
    }
    
    private ConnectionPool setupNodeIfNotExist(final HostAndPort node) {
        final String nodeKey = node.toString();
        final ConnectionPool existingPool = this.resources.get(nodeKey);
        if (existingPool != null) {
            return existingPool;
        }
        final ConnectionPool nodePool = new ConnectionPool(node, this.clientConfig, this.poolConfig);
        this.resources.put(nodeKey, nodePool);
        return nodePool;
    }
    
    public Hashing getHashingAlgo() {
        return this.algo;
    }
    
    private void reset() {
        for (final ConnectionPool pool : this.resources.values()) {
            try {
                if (pool == null) {
                    continue;
                }
                pool.destroy();
            }
            catch (final RuntimeException ex) {}
        }
        this.resources.clear();
        this.nodes.clear();
    }
    
    @Override
    public void close() {
        this.reset();
    }
    
    public HostAndPort getNode(final Long hash) {
        return (hash != null) ? this.getNodeFromHash(hash) : null;
    }
    
    public Connection getConnection(final HostAndPort node) {
        return (node != null) ? this.setupNodeIfNotExist(node).getResource() : this.getConnection();
    }
    
    @Override
    public Connection getConnection(final CommandArguments args) {
        final Long hash = ((ShardedCommandArguments)args).getKeyHash();
        return (hash != null) ? this.getConnection(this.getNodeFromHash(hash)) : this.getConnection();
    }
    
    private List<ConnectionPool> getShuffledNodesPool() {
        final List<ConnectionPool> pools = new ArrayList<ConnectionPool>(this.resources.values());
        Collections.shuffle(pools);
        return pools;
    }
    
    @Override
    public Connection getConnection() {
        final List<ConnectionPool> pools = this.getShuffledNodesPool();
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
        final JedisException noReachableNode = new JedisException("No reachable shard.");
        if (suppressed != null) {
            noReachableNode.addSuppressed(suppressed);
        }
        throw noReachableNode;
    }
    
    private HostAndPort getNodeFromHash(final Long hash) {
        final SortedMap<Long, HostAndPort> tail = this.nodes.tailMap(hash);
        if (tail.isEmpty()) {
            return this.nodes.get(this.nodes.firstKey());
        }
        return tail.get(tail.firstKey());
    }
}
