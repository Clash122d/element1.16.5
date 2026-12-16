// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import org.slf4j.LoggerFactory;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.pool2.pool2.impl.DefaultPooledObject;
import me.yic.xc_libs.pool2.pool2.PooledObject;
import org.slf4j.Logger;
import me.yic.xc_libs.pool2.pool2.PooledObjectFactory;

public class ConnectionFactory implements PooledObjectFactory<Connection>
{
    private static final Logger logger;
    private final JedisSocketFactory jedisSocketFactory;
    private final JedisClientConfig clientConfig;
    
    public ConnectionFactory(final HostAndPort hostAndPort) {
        this.clientConfig = DefaultJedisClientConfig.builder().build();
        this.jedisSocketFactory = new DefaultJedisSocketFactory(hostAndPort);
    }
    
    public ConnectionFactory(final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this.clientConfig = DefaultJedisClientConfig.copyConfig(clientConfig);
        this.jedisSocketFactory = new DefaultJedisSocketFactory(hostAndPort, this.clientConfig);
    }
    
    public ConnectionFactory(final JedisSocketFactory jedisSocketFactory, final JedisClientConfig clientConfig) {
        this.clientConfig = DefaultJedisClientConfig.copyConfig(clientConfig);
        this.jedisSocketFactory = jedisSocketFactory;
    }
    
    public void setPassword(final String password) {
        this.clientConfig.updatePassword(password);
    }
    
    @Override
    public void activateObject(final PooledObject<Connection> pooledConnection) throws Exception {
    }
    
    @Override
    public void destroyObject(final PooledObject<Connection> pooledConnection) throws Exception {
        final Connection jedis = pooledConnection.getObject();
        if (jedis.isConnected()) {
            try {
                if (!jedis.isBroken()) {
                    jedis.quit();
                }
            }
            catch (final RuntimeException e) {
                ConnectionFactory.logger.debug("Error while QUIT", (Throwable)e);
            }
            try {
                jedis.close();
            }
            catch (final RuntimeException e) {
                ConnectionFactory.logger.debug("Error while close", (Throwable)e);
            }
        }
    }
    
    @Override
    public PooledObject<Connection> makeObject() throws Exception {
        Connection jedis = null;
        try {
            jedis = new Connection(this.jedisSocketFactory, this.clientConfig);
            jedis.connect();
            return new DefaultPooledObject<Connection>(jedis);
        }
        catch (final JedisException je) {
            if (jedis != null) {
                try {
                    jedis.quit();
                }
                catch (final RuntimeException e) {
                    ConnectionFactory.logger.debug("Error while QUIT", (Throwable)e);
                }
                try {
                    jedis.close();
                }
                catch (final RuntimeException e) {
                    ConnectionFactory.logger.debug("Error while close", (Throwable)e);
                }
            }
            throw je;
        }
    }
    
    @Override
    public void passivateObject(final PooledObject<Connection> pooledConnection) throws Exception {
    }
    
    @Override
    public boolean validateObject(final PooledObject<Connection> pooledConnection) {
        final Connection jedis = pooledConnection.getObject();
        try {
            return jedis.isConnected() && jedis.ping();
        }
        catch (final Exception e) {
            ConnectionFactory.logger.error("Error while validating pooled Connection object.", (Throwable)e);
            return false;
        }
    }
    
    static {
        logger = LoggerFactory.getLogger((Class)ConnectionFactory.class);
    }
}
