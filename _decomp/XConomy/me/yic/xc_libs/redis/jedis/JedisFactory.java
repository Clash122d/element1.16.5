// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import org.slf4j.LoggerFactory;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.pool2.pool2.impl.DefaultPooledObject;
import me.yic.xc_libs.pool2.pool2.PooledObject;
import me.yic.xc_libs.redis.jedis.exceptions.InvalidURIException;
import me.yic.xc_libs.redis.jedis.util.JedisURIHelper;
import java.net.URI;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocketFactory;
import org.slf4j.Logger;
import me.yic.xc_libs.pool2.pool2.PooledObjectFactory;

public class JedisFactory implements PooledObjectFactory<Jedis>
{
    private static final Logger logger;
    private final JedisSocketFactory jedisSocketFactory;
    private final JedisClientConfig clientConfig;
    
    protected JedisFactory(final String host, final int port, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName) {
        this(host, port, connectionTimeout, soTimeout, password, database, clientName, false, null, null, null);
    }
    
    protected JedisFactory(final String host, final int port, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName) {
        this(host, port, connectionTimeout, soTimeout, 0, user, password, database, clientName);
    }
    
    protected JedisFactory(final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName) {
        this(host, port, connectionTimeout, soTimeout, infiniteSoTimeout, user, password, database, clientName, false, null, null, null);
    }
    
    JedisFactory(final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName) {
        this(connectionTimeout, soTimeout, infiniteSoTimeout, user, password, database, clientName, false, null, null, null);
    }
    
    protected JedisFactory(final String host, final int port, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(host, port, connectionTimeout, soTimeout, null, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    protected JedisFactory(final String host, final int port, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(host, port, connectionTimeout, soTimeout, 0, user, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    protected JedisFactory(final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this.clientConfig = DefaultJedisClientConfig.copyConfig(clientConfig);
        this.jedisSocketFactory = new DefaultJedisSocketFactory(hostAndPort, this.clientConfig);
    }
    
    protected JedisFactory(final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this.clientConfig = DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).blockingSocketTimeoutMillis(infiniteSoTimeout).user(user).password(password).database(database).clientName(clientName).ssl(ssl).sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build();
        this.jedisSocketFactory = new DefaultJedisSocketFactory(new HostAndPort(host, port), this.clientConfig);
    }
    
    protected JedisFactory(final JedisSocketFactory jedisSocketFactory, final JedisClientConfig clientConfig) {
        this.clientConfig = DefaultJedisClientConfig.copyConfig(clientConfig);
        this.jedisSocketFactory = jedisSocketFactory;
    }
    
    JedisFactory(final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).blockingSocketTimeoutMillis(infiniteSoTimeout).user(user).password(password).database(database).clientName(clientName).ssl(ssl).sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build());
    }
    
    JedisFactory(final JedisClientConfig clientConfig) {
        this.clientConfig = clientConfig;
        this.jedisSocketFactory = new DefaultJedisSocketFactory(clientConfig);
    }
    
    protected JedisFactory(final URI uri, final int connectionTimeout, final int soTimeout, final String clientName) {
        this(uri, connectionTimeout, soTimeout, clientName, null, null, null);
    }
    
    protected JedisFactory(final URI uri, final int connectionTimeout, final int soTimeout, final String clientName, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(uri, connectionTimeout, soTimeout, 0, clientName, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    protected JedisFactory(final URI uri, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String clientName, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        if (!JedisURIHelper.isValid(uri)) {
            throw new InvalidURIException(String.format("Cannot open Redis connection due invalid URI. %s", uri.toString()));
        }
        this.clientConfig = DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).blockingSocketTimeoutMillis(infiniteSoTimeout).user(JedisURIHelper.getUser(uri)).password(JedisURIHelper.getPassword(uri)).database(JedisURIHelper.getDBIndex(uri)).clientName(clientName).ssl(JedisURIHelper.isRedisSSLScheme(uri)).sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build();
        this.jedisSocketFactory = new DefaultJedisSocketFactory(new HostAndPort(uri.getHost(), uri.getPort()), this.clientConfig);
    }
    
    void setHostAndPort(final HostAndPort hostAndPort) {
        if (!(this.jedisSocketFactory instanceof DefaultJedisSocketFactory)) {
            throw new IllegalStateException("setHostAndPort method has limited capability.");
        }
        ((DefaultJedisSocketFactory)this.jedisSocketFactory).updateHostAndPort(hostAndPort);
    }
    
    public void setPassword(final String password) {
        this.clientConfig.updatePassword(password);
    }
    
    @Override
    public void activateObject(final PooledObject<Jedis> pooledJedis) throws Exception {
        final Jedis jedis = pooledJedis.getObject();
        if (jedis.getDB() != this.clientConfig.getDatabase()) {
            jedis.select(this.clientConfig.getDatabase());
        }
    }
    
    @Override
    public void destroyObject(final PooledObject<Jedis> pooledJedis) throws Exception {
        final Jedis jedis = pooledJedis.getObject();
        if (jedis.isConnected()) {
            try {
                if (!jedis.isBroken()) {
                    jedis.quit();
                }
            }
            catch (final RuntimeException e) {
                JedisFactory.logger.debug("Error while QUIT", (Throwable)e);
            }
            try {
                jedis.close();
            }
            catch (final RuntimeException e) {
                JedisFactory.logger.debug("Error while close", (Throwable)e);
            }
        }
    }
    
    @Override
    public PooledObject<Jedis> makeObject() throws Exception {
        Jedis jedis = null;
        try {
            jedis = new Jedis(this.jedisSocketFactory, this.clientConfig);
            jedis.connect();
            return new DefaultPooledObject<Jedis>(jedis);
        }
        catch (final JedisException je) {
            if (jedis != null) {
                try {
                    jedis.quit();
                }
                catch (final RuntimeException e) {
                    JedisFactory.logger.debug("Error while QUIT", (Throwable)e);
                }
                try {
                    jedis.close();
                }
                catch (final RuntimeException e) {
                    JedisFactory.logger.debug("Error while close", (Throwable)e);
                }
            }
            throw je;
        }
    }
    
    @Override
    public void passivateObject(final PooledObject<Jedis> pooledJedis) throws Exception {
    }
    
    @Override
    public boolean validateObject(final PooledObject<Jedis> pooledJedis) {
        final Jedis jedis = pooledJedis.getObject();
        try {
            boolean targetHasNotChanged = true;
            if (this.jedisSocketFactory instanceof DefaultJedisSocketFactory) {
                final HostAndPort targetAddress = ((DefaultJedisSocketFactory)this.jedisSocketFactory).getHostAndPort();
                final HostAndPort objectAddress = jedis.getConnection().getHostAndPort();
                targetHasNotChanged = (targetAddress.getHost().equals(objectAddress.getHost()) && targetAddress.getPort() == objectAddress.getPort());
            }
            return targetHasNotChanged && jedis.getConnection().isConnected() && jedis.ping().equals("PONG");
        }
        catch (final Exception e) {
            JedisFactory.logger.error("Error while validating pooled Jedis object.", (Throwable)e);
            return false;
        }
    }
    
    static {
        logger = LoggerFactory.getLogger((Class)JedisFactory.class);
    }
}
