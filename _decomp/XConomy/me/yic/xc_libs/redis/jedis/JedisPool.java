// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import org.slf4j.LoggerFactory;
import me.yic.xc_libs.pool2.pool2.PooledObjectFactory;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocketFactory;
import java.net.URI;
import org.slf4j.Logger;
import me.yic.xc_libs.redis.jedis.util.Pool;

public class JedisPool extends Pool<Jedis>
{
    private static final Logger log;
    
    public JedisPool() {
        this("127.0.0.1", 6379);
    }
    
    public JedisPool(final String url) {
        this(URI.create(url));
    }
    
    public JedisPool(final String url, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new GenericObjectPoolConfig<Jedis>(), new JedisFactory(URI.create(url), 2000, 2000, null, sslSocketFactory, sslParameters, hostnameVerifier));
    }
    
    public JedisPool(final String host, final int port) {
        this(new GenericObjectPoolConfig<Jedis>(), host, port);
    }
    
    public JedisPool(final String host, final int port, final boolean ssl) {
        this(new GenericObjectPoolConfig<Jedis>(), host, port, ssl);
    }
    
    public JedisPool(final String host, final int port, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new GenericObjectPoolConfig<Jedis>(), host, port, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final String host, final int port, final String user, final String password) {
        this(new GenericObjectPoolConfig<Jedis>(), host, port, user, password);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig) {
        this(poolConfig, "127.0.0.1", 6379);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String url) {
        this(poolConfig, URI.create(url));
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port) {
        this(poolConfig, host, port, 2000);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final boolean ssl) {
        this(poolConfig, host, port, 2000, ssl);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, 2000, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final String user, final String password) {
        this(poolConfig, host, port, 2000, user, password, 0);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout) {
        this(poolConfig, host, port, timeout, null);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final boolean ssl) {
        this(poolConfig, host, port, timeout, null, ssl);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, timeout, null, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password) {
        this(poolConfig, host, port, timeout, password, 0);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password, final boolean ssl) {
        this(poolConfig, host, port, timeout, password, 0, ssl);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, timeout, password, 0, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String user, final String password) {
        this(poolConfig, host, port, timeout, user, password, 0);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final boolean ssl) {
        this(poolConfig, host, port, timeout, user, password, 0, ssl);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password, final int database) {
        this(poolConfig, host, port, timeout, password, database, null);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final boolean ssl) {
        this(poolConfig, host, port, timeout, password, database, null, ssl);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, timeout, password, database, null, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final int database) {
        this(poolConfig, host, port, timeout, user, password, database, null);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final int database, final boolean ssl) {
        this(poolConfig, host, port, timeout, user, password, database, null, ssl);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final String clientName) {
        this(poolConfig, host, port, timeout, timeout, password, database, clientName);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final String clientName, final boolean ssl) {
        this(poolConfig, host, port, timeout, timeout, password, database, clientName, ssl);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, timeout, timeout, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final int database, final String clientName) {
        this(poolConfig, host, port, timeout, timeout, user, password, database, clientName);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final int database, final String clientName, final boolean ssl) {
        this(poolConfig, host, port, timeout, timeout, user, password, database, clientName, ssl);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName) {
        this(poolConfig, new JedisFactory(host, port, connectionTimeout, soTimeout, password, database, clientName));
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName, final boolean ssl) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, password, database, clientName, ssl, null, null, null);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, new JedisFactory(host, port, connectionTimeout, soTimeout, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier));
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName) {
        this(poolConfig, new JedisFactory(host, port, connectionTimeout, soTimeout, user, password, database, clientName));
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, user, password, database, clientName, ssl, null, null, null);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, 0, user, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, infiniteSoTimeout, null, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName) {
        this(poolConfig, new JedisFactory(host, port, connectionTimeout, soTimeout, infiniteSoTimeout, user, password, database, clientName));
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, new JedisFactory(host, port, connectionTimeout, soTimeout, infiniteSoTimeout, user, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier));
    }
    
    public JedisPool(final URI uri) {
        this(new GenericObjectPoolConfig<Jedis>(), uri);
    }
    
    public JedisPool(final URI uri, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new GenericObjectPoolConfig<Jedis>(), uri, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final URI uri, final int timeout) {
        this(new GenericObjectPoolConfig<Jedis>(), uri, timeout);
    }
    
    public JedisPool(final URI uri, final int timeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new GenericObjectPoolConfig<Jedis>(), uri, timeout, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final URI uri) {
        this(poolConfig, uri, 2000);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final URI uri, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, uri, 2000, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final URI uri, final int timeout) {
        this(poolConfig, uri, timeout, timeout);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final URI uri, final int timeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, uri, timeout, timeout, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final URI uri, final int connectionTimeout, final int soTimeout) {
        this(poolConfig, uri, connectionTimeout, soTimeout, null, null, null);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final URI uri, final int connectionTimeout, final int soTimeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, new JedisFactory(uri, connectionTimeout, soTimeout, null, sslSocketFactory, sslParameters, hostnameVerifier));
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final URI uri, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, new JedisFactory(uri, connectionTimeout, soTimeout, infiniteSoTimeout, null, sslSocketFactory, sslParameters, hostnameVerifier));
    }
    
    public JedisPool(final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this(new GenericObjectPoolConfig<Jedis>(), hostAndPort, clientConfig);
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this(poolConfig, new JedisFactory(hostAndPort, clientConfig));
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final JedisSocketFactory jedisSocketFactory, final JedisClientConfig clientConfig) {
        this(poolConfig, new JedisFactory(jedisSocketFactory, clientConfig));
    }
    
    public JedisPool(final GenericObjectPoolConfig<Jedis> poolConfig, final PooledObjectFactory<Jedis> factory) {
        super(poolConfig, factory);
    }
    
    @Override
    public Jedis getResource() {
        final Jedis jedis = super.getResource();
        jedis.setDataSource(this);
        return jedis;
    }
    
    @Override
    public void returnResource(final Jedis resource) {
        if (resource != null) {
            try {
                resource.resetState();
                super.returnResource(resource);
            }
            catch (final RuntimeException e) {
                super.returnBrokenResource(resource);
                JedisPool.log.warn("Resource is returned to the pool as broken", (Throwable)e);
            }
        }
    }
    
    static {
        log = LoggerFactory.getLogger((Class)JedisPool.class);
    }
}
