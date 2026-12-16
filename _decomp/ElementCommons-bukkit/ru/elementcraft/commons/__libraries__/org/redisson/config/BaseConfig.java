// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.client.DefaultCredentialsResolver;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NameMapper;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManagerFactory;
import java.net.URL;
import org.slf4j.Logger;

public class BaseConfig<T extends BaseConfig<T>>
{
    protected static final Logger log;
    private int idleConnectionTimeout;
    private int connectTimeout;
    private int timeout;
    private int subscriptionTimeout;
    private int retryAttempts;
    private int retryInterval;
    private String password;
    private String username;
    private CredentialsResolver credentialsResolver;
    private int subscriptionsPerConnection;
    private String clientName;
    private SslVerificationMode sslVerificationMode;
    private String sslKeystoreType;
    private SslProvider sslProvider;
    private URL sslTruststore;
    private String sslTruststorePassword;
    private URL sslKeystore;
    private String sslKeystorePassword;
    private String[] sslProtocols;
    private String[] sslCiphers;
    private TrustManagerFactory sslTrustManagerFactory;
    private KeyManagerFactory sslKeyManagerFactory;
    private int pingConnectionInterval;
    private boolean keepAlive;
    private int tcpKeepAliveCount;
    private int tcpKeepAliveIdle;
    private int tcpKeepAliveInterval;
    private int tcpUserTimeout;
    private boolean tcpNoDelay;
    private NameMapper nameMapper;
    private CommandMapper commandMapper;
    
    BaseConfig() {
        this.idleConnectionTimeout = 10000;
        this.connectTimeout = 10000;
        this.timeout = 3000;
        this.subscriptionTimeout = 7500;
        this.retryAttempts = 3;
        this.retryInterval = 1500;
        this.credentialsResolver = new DefaultCredentialsResolver();
        this.subscriptionsPerConnection = 5;
        this.sslVerificationMode = SslVerificationMode.STRICT;
        this.sslProvider = SslProvider.JDK;
        this.pingConnectionInterval = 30000;
        this.tcpNoDelay = true;
        this.nameMapper = NameMapper.direct();
        this.commandMapper = CommandMapper.direct();
    }
    
    BaseConfig(final T config) {
        this.idleConnectionTimeout = 10000;
        this.connectTimeout = 10000;
        this.timeout = 3000;
        this.subscriptionTimeout = 7500;
        this.retryAttempts = 3;
        this.retryInterval = 1500;
        this.credentialsResolver = new DefaultCredentialsResolver();
        this.subscriptionsPerConnection = 5;
        this.sslVerificationMode = SslVerificationMode.STRICT;
        this.sslProvider = SslProvider.JDK;
        this.pingConnectionInterval = 30000;
        this.tcpNoDelay = true;
        this.nameMapper = NameMapper.direct();
        this.commandMapper = CommandMapper.direct();
        this.setPassword(config.getPassword());
        this.setUsername(config.getUsername());
        this.setSubscriptionsPerConnection(config.getSubscriptionsPerConnection());
        this.setRetryAttempts(config.getRetryAttempts());
        this.setRetryInterval(config.getRetryInterval());
        this.setTimeout(config.getTimeout());
        this.setClientName(config.getClientName());
        this.setConnectTimeout(config.getConnectTimeout());
        this.setIdleConnectionTimeout(config.getIdleConnectionTimeout());
        this.setSslProvider(config.getSslProvider());
        this.setSslTruststore(config.getSslTruststore());
        this.setSslTruststorePassword(config.getSslTruststorePassword());
        this.setSslKeystoreType(config.getSslKeystoreType());
        this.setSslKeystore(config.getSslKeystore());
        this.setSslKeystorePassword(config.getSslKeystorePassword());
        this.setSslProtocols(config.getSslProtocols());
        this.setSslCiphers(config.getSslCiphers());
        this.setSslKeyManagerFactory(config.getSslKeyManagerFactory());
        this.setSslTrustManagerFactory(config.getSslTrustManagerFactory());
        this.setPingConnectionInterval(config.getPingConnectionInterval());
        this.setKeepAlive(config.isKeepAlive());
        this.setTcpKeepAliveCount(config.getTcpKeepAliveCount());
        this.setTcpKeepAliveIdle(config.getTcpKeepAliveIdle());
        this.setTcpKeepAliveInterval(config.getTcpKeepAliveInterval());
        this.setTcpUserTimeout(config.getTcpUserTimeout());
        this.setTcpNoDelay(config.isTcpNoDelay());
        this.setNameMapper(config.getNameMapper());
        this.setCredentialsResolver(config.getCredentialsResolver());
        this.setCommandMapper(config.getCommandMapper());
        this.setSslVerificationMode(config.getSslVerificationMode());
        this.setSubscriptionTimeout(config.getSubscriptionTimeout());
    }
    
    public T setSubscriptionsPerConnection(final int subscriptionsPerConnection) {
        this.subscriptionsPerConnection = subscriptionsPerConnection;
        return (T)this;
    }
    
    public int getSubscriptionsPerConnection() {
        return this.subscriptionsPerConnection;
    }
    
    public T setPassword(final String password) {
        this.password = password;
        return (T)this;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public T setUsername(final String username) {
        this.username = username;
        return (T)this;
    }
    
    public String getUsername() {
        return this.username;
    }
    
    public T setRetryAttempts(final int retryAttempts) {
        this.retryAttempts = retryAttempts;
        return (T)this;
    }
    
    public int getRetryAttempts() {
        return this.retryAttempts;
    }
    
    public T setRetryInterval(final int retryInterval) {
        this.retryInterval = retryInterval;
        return (T)this;
    }
    
    public int getRetryInterval() {
        return this.retryInterval;
    }
    
    public T setTimeout(final int timeout) {
        this.timeout = timeout;
        return (T)this;
    }
    
    public int getTimeout() {
        return this.timeout;
    }
    
    public int getSubscriptionTimeout() {
        return this.subscriptionTimeout;
    }
    
    public T setSubscriptionTimeout(final int subscriptionTimeout) {
        this.subscriptionTimeout = subscriptionTimeout;
        return (T)this;
    }
    
    public T setClientName(final String clientName) {
        this.clientName = clientName;
        return (T)this;
    }
    
    public String getClientName() {
        return this.clientName;
    }
    
    public T setConnectTimeout(final int connectTimeout) {
        this.connectTimeout = connectTimeout;
        return (T)this;
    }
    
    public int getConnectTimeout() {
        return this.connectTimeout;
    }
    
    public T setIdleConnectionTimeout(final int idleConnectionTimeout) {
        this.idleConnectionTimeout = idleConnectionTimeout;
        return (T)this;
    }
    
    public int getIdleConnectionTimeout() {
        return this.idleConnectionTimeout;
    }
    
    @Deprecated
    public boolean isSslEnableEndpointIdentification() {
        return this.sslVerificationMode == SslVerificationMode.STRICT;
    }
    
    @Deprecated
    public T setSslEnableEndpointIdentification(final boolean sslEnableEndpointIdentification) {
        BaseConfig.log.warn("sslEnableEndpointIdentification setting is deprecated. Use sslVerificationMode setting instead.");
        if (sslEnableEndpointIdentification) {
            this.sslVerificationMode = SslVerificationMode.STRICT;
        }
        else {
            this.sslVerificationMode = SslVerificationMode.NONE;
        }
        return (T)this;
    }
    
    public SslProvider getSslProvider() {
        return this.sslProvider;
    }
    
    public T setSslProvider(final SslProvider sslProvider) {
        this.sslProvider = sslProvider;
        return (T)this;
    }
    
    public URL getSslTruststore() {
        return this.sslTruststore;
    }
    
    public T setSslTruststore(final URL sslTruststore) {
        this.sslTruststore = sslTruststore;
        return (T)this;
    }
    
    public String getSslTruststorePassword() {
        return this.sslTruststorePassword;
    }
    
    public T setSslTruststorePassword(final String sslTruststorePassword) {
        this.sslTruststorePassword = sslTruststorePassword;
        return (T)this;
    }
    
    public URL getSslKeystore() {
        return this.sslKeystore;
    }
    
    public T setSslKeystore(final URL sslKeystore) {
        this.sslKeystore = sslKeystore;
        return (T)this;
    }
    
    public String getSslKeystorePassword() {
        return this.sslKeystorePassword;
    }
    
    public T setSslKeystorePassword(final String sslKeystorePassword) {
        this.sslKeystorePassword = sslKeystorePassword;
        return (T)this;
    }
    
    public String[] getSslProtocols() {
        return this.sslProtocols;
    }
    
    public T setSslProtocols(final String[] sslProtocols) {
        this.sslProtocols = sslProtocols;
        return (T)this;
    }
    
    public int getPingConnectionInterval() {
        return this.pingConnectionInterval;
    }
    
    public T setPingConnectionInterval(final int pingConnectionInterval) {
        this.pingConnectionInterval = pingConnectionInterval;
        return (T)this;
    }
    
    public boolean isKeepAlive() {
        return this.keepAlive;
    }
    
    public T setKeepAlive(final boolean keepAlive) {
        this.keepAlive = keepAlive;
        return (T)this;
    }
    
    public int getTcpKeepAliveCount() {
        return this.tcpKeepAliveCount;
    }
    
    public T setTcpKeepAliveCount(final int tcpKeepAliveCount) {
        this.tcpKeepAliveCount = tcpKeepAliveCount;
        return (T)this;
    }
    
    public int getTcpKeepAliveIdle() {
        return this.tcpKeepAliveIdle;
    }
    
    public T setTcpKeepAliveIdle(final int tcpKeepAliveIdle) {
        this.tcpKeepAliveIdle = tcpKeepAliveIdle;
        return (T)this;
    }
    
    public int getTcpKeepAliveInterval() {
        return this.tcpKeepAliveInterval;
    }
    
    public T setTcpKeepAliveInterval(final int tcpKeepAliveInterval) {
        this.tcpKeepAliveInterval = tcpKeepAliveInterval;
        return (T)this;
    }
    
    public int getTcpUserTimeout() {
        return this.tcpUserTimeout;
    }
    
    public T setTcpUserTimeout(final int tcpUserTimeout) {
        this.tcpUserTimeout = tcpUserTimeout;
        return (T)this;
    }
    
    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }
    
    public T setTcpNoDelay(final boolean tcpNoDelay) {
        this.tcpNoDelay = tcpNoDelay;
        return (T)this;
    }
    
    public NameMapper getNameMapper() {
        return this.nameMapper;
    }
    
    public T setNameMapper(final NameMapper nameMapper) {
        this.nameMapper = nameMapper;
        return (T)this;
    }
    
    public CredentialsResolver getCredentialsResolver() {
        return this.credentialsResolver;
    }
    
    public T setCredentialsResolver(final CredentialsResolver credentialsResolver) {
        this.credentialsResolver = credentialsResolver;
        return (T)this;
    }
    
    public String getSslKeystoreType() {
        return this.sslKeystoreType;
    }
    
    public T setSslKeystoreType(final String sslKeystoreType) {
        this.sslKeystoreType = sslKeystoreType;
        return (T)this;
    }
    
    public String[] getSslCiphers() {
        return this.sslCiphers;
    }
    
    public T setSslCiphers(final String[] sslCiphers) {
        this.sslCiphers = sslCiphers;
        return (T)this;
    }
    
    public TrustManagerFactory getSslTrustManagerFactory() {
        return this.sslTrustManagerFactory;
    }
    
    public T setSslTrustManagerFactory(final TrustManagerFactory trustManagerFactory) {
        this.sslTrustManagerFactory = trustManagerFactory;
        return (T)this;
    }
    
    public KeyManagerFactory getSslKeyManagerFactory() {
        return this.sslKeyManagerFactory;
    }
    
    public BaseConfig<T> setSslKeyManagerFactory(final KeyManagerFactory keyManagerFactory) {
        this.sslKeyManagerFactory = keyManagerFactory;
        return this;
    }
    
    public CommandMapper getCommandMapper() {
        return this.commandMapper;
    }
    
    public T setCommandMapper(final CommandMapper commandMapper) {
        this.commandMapper = commandMapper;
        return (T)this;
    }
    
    public SslVerificationMode getSslVerificationMode() {
        return this.sslVerificationMode;
    }
    
    public T setSslVerificationMode(final SslVerificationMode sslVerificationMode) {
        this.sslVerificationMode = sslVerificationMode;
        return (T)this;
    }
    
    static {
        log = LoggerFactory.getLogger("config");
    }
}
