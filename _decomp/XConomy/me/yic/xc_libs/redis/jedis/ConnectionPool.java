// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.pool2.pool2.PooledObjectFactory;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import me.yic.xc_libs.redis.jedis.util.Pool;

public class ConnectionPool extends Pool<Connection>
{
    public ConnectionPool(final HostAndPort hostAndPort, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(new ConnectionFactory(hostAndPort, clientConfig), poolConfig);
    }
    
    public ConnectionPool(final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this(new ConnectionFactory(hostAndPort, clientConfig));
    }
    
    public ConnectionPool(final PooledObjectFactory<Connection> factory) {
        this(factory, new GenericObjectPoolConfig<Connection>());
    }
    
    public ConnectionPool(final PooledObjectFactory<Connection> factory, final GenericObjectPoolConfig<Connection> poolConfig) {
        super(factory, poolConfig);
    }
    
    @Override
    public Connection getResource() {
        final Connection conn = super.getResource();
        conn.setHandlingPool(this);
        return conn;
    }
}
