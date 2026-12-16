// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.util.IOUtils;
import javax.net.ssl.SSLSocket;
import java.util.Iterator;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocketFactory;

public class DefaultJedisSocketFactory implements JedisSocketFactory
{
    protected static final HostAndPort DEFAULT_HOST_AND_PORT;
    private volatile HostAndPort hostAndPort;
    private int connectionTimeout;
    private int socketTimeout;
    private boolean ssl;
    private SSLSocketFactory sslSocketFactory;
    private SSLParameters sslParameters;
    private HostnameVerifier hostnameVerifier;
    private HostAndPortMapper hostAndPortMapper;
    
    public DefaultJedisSocketFactory() {
        this.hostAndPort = DefaultJedisSocketFactory.DEFAULT_HOST_AND_PORT;
        this.connectionTimeout = 2000;
        this.socketTimeout = 2000;
        this.ssl = false;
        this.sslSocketFactory = null;
        this.sslParameters = null;
        this.hostnameVerifier = null;
        this.hostAndPortMapper = null;
    }
    
    public DefaultJedisSocketFactory(final HostAndPort hostAndPort) {
        this(hostAndPort, null);
    }
    
    public DefaultJedisSocketFactory(final JedisClientConfig config) {
        this(null, config);
    }
    
    public DefaultJedisSocketFactory(final HostAndPort hostAndPort, final JedisClientConfig config) {
        this.hostAndPort = DefaultJedisSocketFactory.DEFAULT_HOST_AND_PORT;
        this.connectionTimeout = 2000;
        this.socketTimeout = 2000;
        this.ssl = false;
        this.sslSocketFactory = null;
        this.sslParameters = null;
        this.hostnameVerifier = null;
        this.hostAndPortMapper = null;
        if (hostAndPort != null) {
            this.hostAndPort = hostAndPort;
        }
        if (config != null) {
            this.connectionTimeout = config.getConnectionTimeoutMillis();
            this.socketTimeout = config.getSocketTimeoutMillis();
            this.ssl = config.isSsl();
            this.sslSocketFactory = config.getSslSocketFactory();
            this.sslParameters = config.getSslParameters();
            this.hostnameVerifier = config.getHostnameVerifier();
            this.hostAndPortMapper = config.getHostAndPortMapper();
        }
    }
    
    private Socket connectToFirstSuccessfulHost(final HostAndPort hostAndPort) throws Exception {
        final List<InetAddress> hosts = Arrays.asList(InetAddress.getAllByName(hostAndPort.getHost()));
        if (hosts.size() > 1) {
            Collections.shuffle(hosts);
        }
        final JedisConnectionException jce = new JedisConnectionException("Failed to connect to any host resolved for DNS name.");
        for (final InetAddress host : hosts) {
            try {
                final Socket socket = new Socket();
                socket.setReuseAddress(true);
                socket.setKeepAlive(true);
                socket.setTcpNoDelay(true);
                socket.setSoLinger(true, 0);
                socket.connect(new InetSocketAddress(host.getHostAddress(), hostAndPort.getPort()), this.connectionTimeout);
                return socket;
            }
            catch (final Exception e) {
                jce.addSuppressed(e);
                continue;
            }
            break;
        }
        throw jce;
    }
    
    @Override
    public Socket createSocket() throws JedisConnectionException {
        Socket socket = null;
        try {
            final HostAndPort _hostAndPort = this.getSocketHostAndPort();
            socket = this.connectToFirstSuccessfulHost(_hostAndPort);
            socket.setSoTimeout(this.socketTimeout);
            if (this.ssl) {
                SSLSocketFactory _sslSocketFactory = this.sslSocketFactory;
                if (null == _sslSocketFactory) {
                    _sslSocketFactory = (SSLSocketFactory)SSLSocketFactory.getDefault();
                }
                socket = _sslSocketFactory.createSocket(socket, _hostAndPort.getHost(), _hostAndPort.getPort(), true);
                if (null != this.sslParameters) {
                    ((SSLSocket)socket).setSSLParameters(this.sslParameters);
                }
                if (null != this.hostnameVerifier && !this.hostnameVerifier.verify(_hostAndPort.getHost(), ((SSLSocket)socket).getSession())) {
                    final String message = String.format("The connection to '%s' failed ssl/tls hostname verification.", _hostAndPort.getHost());
                    throw new JedisConnectionException(message);
                }
            }
            return socket;
        }
        catch (final Exception ex) {
            IOUtils.closeQuietly(socket);
            if (ex instanceof JedisConnectionException) {
                throw (JedisConnectionException)ex;
            }
            throw new JedisConnectionException("Failed to create socket.", ex);
        }
    }
    
    public void updateHostAndPort(final HostAndPort hostAndPort) {
        this.hostAndPort = hostAndPort;
    }
    
    public HostAndPort getHostAndPort() {
        return this.hostAndPort;
    }
    
    protected HostAndPort getSocketHostAndPort() {
        final HostAndPortMapper mapper = this.hostAndPortMapper;
        final HostAndPort hap = this.hostAndPort;
        if (mapper != null) {
            final HostAndPort mapped = mapper.getHostAndPort(hap);
            if (mapped != null) {
                return mapped;
            }
        }
        return hap;
    }
    
    @Override
    public String toString() {
        return "DefaultJedisSocketFactory{" + this.hostAndPort.toString() + "}";
    }
    
    static {
        DEFAULT_HOST_AND_PORT = new HostAndPort("127.0.0.1", 6379);
    }
}
