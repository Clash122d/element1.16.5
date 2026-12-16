// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.util.Pool;
import me.yic.xc_libs.redis.jedis.providers.ConnectionProvider;
import me.yic.xc_libs.pool2.pool2.PooledObjectFactory;
import me.yic.xc_libs.redis.jedis.providers.PooledConnectionProvider;
import me.yic.xc_libs.redis.jedis.util.JedisURIHelper;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocketFactory;
import java.net.URI;

public class JedisPooled extends UnifiedJedis
{
    public JedisPooled() {
        this("127.0.0.1", 6379);
    }
    
    public JedisPooled(final String url) {
        this(URI.create(url));
    }
    
    public JedisPooled(final String url, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(URI.create(url), sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final String host, final int port) {
        this(new GenericObjectPoolConfig<Connection>(), host, port);
    }
    
    public JedisPooled(final String host, final int port, final boolean ssl) {
        this(new GenericObjectPoolConfig<Connection>(), host, port, ssl);
    }
    
    public JedisPooled(final String host, final int port, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new GenericObjectPoolConfig<Connection>(), host, port, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final String host, final int port, final String user, final String password) {
        this(new GenericObjectPoolConfig<Connection>(), host, port, user, password);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig) {
        this(poolConfig, "127.0.0.1", 6379);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String url) {
        this(poolConfig, URI.create(url));
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port) {
        this(poolConfig, host, port, 2000);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final boolean ssl) {
        this(poolConfig, host, port, 2000, ssl);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, 2000, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final String user, final String password) {
        this(poolConfig, host, port, 2000, user, password, 0);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout) {
        this(poolConfig, host, port, timeout, null);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final boolean ssl) {
        this(poolConfig, host, port, timeout, null, ssl);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, timeout, null, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password) {
        this(poolConfig, host, port, timeout, password, 0);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password, final boolean ssl) {
        this(poolConfig, host, port, timeout, password, 0, ssl);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, timeout, password, 0, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String user, final String password) {
        this(poolConfig, host, port, timeout, user, password, 0);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final boolean ssl) {
        this(poolConfig, host, port, timeout, user, password, 0, ssl);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password, final int database) {
        this(poolConfig, host, port, timeout, password, database, null);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final boolean ssl) {
        this(poolConfig, host, port, timeout, password, database, null, ssl);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, timeout, password, database, null, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final int database) {
        this(poolConfig, host, port, timeout, user, password, database, null);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final int database, final boolean ssl) {
        this(poolConfig, host, port, timeout, user, password, database, null, ssl);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final String clientName) {
        this(poolConfig, host, port, timeout, timeout, password, database, clientName);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final String clientName, final boolean ssl) {
        this(poolConfig, host, port, timeout, timeout, password, database, clientName, ssl);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, timeout, timeout, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final int database, final String clientName) {
        this(poolConfig, host, port, timeout, timeout, user, password, database, clientName);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int timeout, final String user, final String password, final int database, final String clientName, final boolean ssl) {
        this(poolConfig, host, port, timeout, timeout, user, password, database, clientName, ssl);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, null, password, database, clientName);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName, final boolean ssl) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, password, database, clientName, ssl, null, null, null);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, null, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, 0, user, password, database, clientName);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, user, password, database, clientName, ssl, null, null, null);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, 0, user, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, host, port, connectionTimeout, soTimeout, infiniteSoTimeout, null, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName) {
        this(new HostAndPort(host, port), DefaultJedisClientConfig.create(connectionTimeout, soTimeout, infiniteSoTimeout, user, password, database, clientName, false, null, null, null, null), poolConfig);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new HostAndPort(host, port), DefaultJedisClientConfig.create(connectionTimeout, soTimeout, infiniteSoTimeout, user, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier, null));
    }
    
    public JedisPooled(final URI uri) {
        super(uri);
    }
    
    public JedisPooled(final URI uri, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new GenericObjectPoolConfig<Connection>(), uri, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final URI uri, final int timeout) {
        this(new GenericObjectPoolConfig<Connection>(), uri, timeout);
    }
    
    public JedisPooled(final URI uri, final int timeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new GenericObjectPoolConfig<Connection>(), uri, timeout, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final URI uri) {
        this(poolConfig, uri, 2000);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final URI uri, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, uri, 2000, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final URI uri, final int timeout) {
        this(poolConfig, uri, timeout, timeout);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final URI uri, final int timeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, uri, timeout, timeout, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final URI uri, final int connectionTimeout, final int soTimeout) {
        this(poolConfig, uri, connectionTimeout, soTimeout, null, null, null);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final URI uri, final int connectionTimeout, final int soTimeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(poolConfig, uri, connectionTimeout, soTimeout, 0, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final URI uri, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(new HostAndPort(uri.getHost(), uri.getPort()), DefaultJedisClientConfig.create(connectionTimeout, soTimeout, infiniteSoTimeout, JedisURIHelper.getUser(uri), JedisURIHelper.getPassword(uri), JedisURIHelper.getDBIndex(uri), null, JedisURIHelper.isRedisSSLScheme(uri), sslSocketFactory, sslParameters, hostnameVerifier, null));
    }
    
    public JedisPooled(final HostAndPort hostAndPort) {
        this(new PooledConnectionProvider(hostAndPort));
    }
    
    public JedisPooled(final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this(new PooledConnectionProvider(hostAndPort, clientConfig));
    }
    
    public JedisPooled(final HostAndPort hostAndPort, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(new ConnectionFactory(hostAndPort), poolConfig);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this(hostAndPort, clientConfig, poolConfig);
    }
    
    public JedisPooled(final HostAndPort hostAndPort, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(new ConnectionFactory(hostAndPort, clientConfig), poolConfig);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final JedisSocketFactory jedisSocketFactory, final JedisClientConfig clientConfig) {
        this(new ConnectionFactory(jedisSocketFactory, clientConfig), poolConfig);
    }
    
    public JedisPooled(final GenericObjectPoolConfig<Connection> poolConfig, final PooledObjectFactory<Connection> factory) {
        this(factory, poolConfig);
    }
    
    public JedisPooled(final PooledObjectFactory<Connection> factory, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(new PooledConnectionProvider(factory, poolConfig));
    }
    
    public JedisPooled(final PooledConnectionProvider provider) {
        super(provider);
    }
    
    public final Pool<Connection> getPool() {
        return ((PooledConnectionProvider)this.provider).getPool();
    }
}
