// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.providers;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.ConnectionPool;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import me.yic.xc_libs.redis.jedis.JedisClientConfig;
import me.yic.xc_libs.pool2.pool2.PooledObjectFactory;
import me.yic.xc_libs.redis.jedis.ConnectionFactory;
import me.yic.xc_libs.redis.jedis.HostAndPort;
import me.yic.xc_libs.redis.jedis.Connection;
import me.yic.xc_libs.redis.jedis.util.Pool;

public class PooledConnectionProvider implements ConnectionProvider
{
    private final Pool<Connection> pool;
    
    public PooledConnectionProvider(final HostAndPort hostAndPort) {
        this(new ConnectionFactory(hostAndPort));
    }
    
    public PooledConnectionProvider(final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this(new ConnectionFactory(hostAndPort, clientConfig));
    }
    
    public PooledConnectionProvider(final PooledObjectFactory<Connection> factory) {
        this(factory, new GenericObjectPoolConfig<Connection>());
    }
    
    public PooledConnectionProvider(final PooledObjectFactory<Connection> factory, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(new ConnectionPool(factory, poolConfig));
    }
    
    private PooledConnectionProvider(final Pool<Connection> pool) {
        this.pool = pool;
    }
    
    @Override
    public void close() {
        this.pool.close();
    }
    
    public final Pool<Connection> getPool() {
        return this.pool;
    }
    
    @Override
    public Connection getConnection() {
        return this.pool.getResource();
    }
    
    @Override
    public Connection getConnection(final CommandArguments args) {
        return this.pool.getResource();
    }
}
