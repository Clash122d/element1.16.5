// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.executors.ClusterCommandExecutor;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.providers.ClusterConnectionProvider;
import java.time.Duration;
import java.util.Set;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import java.util.Collections;

public class JedisCluster extends UnifiedJedis
{
    public static final int DEFAULT_TIMEOUT = 2000;
    public static final int DEFAULT_MAX_ATTEMPTS = 5;
    
    public JedisCluster(final HostAndPort node) {
        this(Collections.singleton(node));
    }
    
    public JedisCluster(final HostAndPort node, final int timeout) {
        this(Collections.singleton(node), timeout);
    }
    
    public JedisCluster(final HostAndPort node, final int timeout, final int maxAttempts) {
        this(Collections.singleton(node), timeout, maxAttempts);
    }
    
    public JedisCluster(final HostAndPort node, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(Collections.singleton(node), poolConfig);
    }
    
    public JedisCluster(final HostAndPort node, final int timeout, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(Collections.singleton(node), timeout, poolConfig);
    }
    
    public JedisCluster(final HostAndPort node, final int timeout, final int maxAttempts, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(Collections.singleton(node), timeout, maxAttempts, poolConfig);
    }
    
    public JedisCluster(final HostAndPort node, final int connectionTimeout, final int soTimeout, final int maxAttempts, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(Collections.singleton(node), connectionTimeout, soTimeout, maxAttempts, poolConfig);
    }
    
    public JedisCluster(final HostAndPort node, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String password, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(Collections.singleton(node), connectionTimeout, soTimeout, maxAttempts, password, poolConfig);
    }
    
    public JedisCluster(final HostAndPort node, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(Collections.singleton(node), connectionTimeout, soTimeout, maxAttempts, password, clientName, poolConfig);
    }
    
    public JedisCluster(final HostAndPort node, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String user, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(Collections.singleton(node), connectionTimeout, soTimeout, maxAttempts, user, password, clientName, poolConfig);
    }
    
    public JedisCluster(final HostAndPort node, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig, final boolean ssl) {
        this(Collections.singleton(node), connectionTimeout, soTimeout, maxAttempts, password, clientName, poolConfig, ssl);
    }
    
    public JedisCluster(final HostAndPort node, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String user, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig, final boolean ssl) {
        this(Collections.singleton(node), connectionTimeout, soTimeout, maxAttempts, user, password, clientName, poolConfig, ssl);
    }
    
    public JedisCluster(final HostAndPort node, final JedisClientConfig clientConfig, final int maxAttempts, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(Collections.singleton(node), clientConfig, maxAttempts, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> nodes) {
        this(nodes, 2000);
    }
    
    public JedisCluster(final Set<HostAndPort> nodes, final int timeout) {
        this(nodes, DefaultJedisClientConfig.builder().timeoutMillis(timeout).build());
    }
    
    public JedisCluster(final Set<HostAndPort> nodes, final int timeout, final int maxAttempts) {
        this(nodes, DefaultJedisClientConfig.builder().timeoutMillis(timeout).build(), maxAttempts);
    }
    
    public JedisCluster(final Set<HostAndPort> nodes, final String user, final String password) {
        this(nodes, DefaultJedisClientConfig.builder().user(user).password(password).build());
    }
    
    public JedisCluster(final Set<HostAndPort> nodes, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(nodes, 2000, 5, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> nodes, final int timeout, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(nodes, timeout, 5, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final int timeout, final int maxAttempts, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(clusterNodes, timeout, timeout, maxAttempts, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final int connectionTimeout, final int soTimeout, final int maxAttempts, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(clusterNodes, connectionTimeout, soTimeout, maxAttempts, null, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String password, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(clusterNodes, connectionTimeout, soTimeout, maxAttempts, password, null, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(clusterNodes, connectionTimeout, soTimeout, maxAttempts, null, password, clientName, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String user, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(clusterNodes, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).user(user).password(password).clientName(clientName).build(), maxAttempts, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final int maxAttempts, final String user, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(clusterNodes, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).blockingSocketTimeoutMillis(infiniteSoTimeout).user(user).password(password).clientName(clientName).build(), maxAttempts, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig, final boolean ssl) {
        this(clusterNodes, connectionTimeout, soTimeout, maxAttempts, null, password, clientName, poolConfig, ssl);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final int connectionTimeout, final int soTimeout, final int maxAttempts, final String user, final String password, final String clientName, final GenericObjectPoolConfig<Connection> poolConfig, final boolean ssl) {
        this(clusterNodes, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).user(user).password(password).clientName(clientName).ssl(ssl).build(), maxAttempts, poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig, final int maxAttempts, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(clusterNodes, clientConfig, maxAttempts, Duration.ofMillis(clientConfig.getSocketTimeoutMillis() * (long)maxAttempts), poolConfig);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig, final int maxAttempts, final Duration maxTotalRetriesDuration, final GenericObjectPoolConfig<Connection> poolConfig) {
        super(clusterNodes, clientConfig, poolConfig, maxAttempts, maxTotalRetriesDuration);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig) {
        this(clusterNodes, clientConfig, 5);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig, final int maxAttempts) {
        super(clusterNodes, clientConfig, maxAttempts);
    }
    
    public JedisCluster(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig, final int maxAttempts, final Duration maxTotalRetriesDuration) {
        super(clusterNodes, clientConfig, maxAttempts, maxTotalRetriesDuration);
    }
    
    public JedisCluster(final ClusterConnectionProvider provider, final int maxAttempts, final Duration maxTotalRetriesDuration) {
        super(provider, maxAttempts, maxTotalRetriesDuration);
    }
    
    public Map<String, ConnectionPool> getClusterNodes() {
        return ((ClusterCommandExecutor)this.executor).provider.getNodes();
    }
    
    public Connection getConnectionFromSlot(final int slot) {
        return ((ClusterCommandExecutor)this.executor).provider.getConnectionFromSlot(slot);
    }
}
