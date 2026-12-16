// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.Objects;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocketFactory;

public final class DefaultJedisClientConfig implements JedisClientConfig
{
    private final int connectionTimeoutMillis;
    private final int socketTimeoutMillis;
    private final int blockingSocketTimeoutMillis;
    private final String user;
    private volatile String password;
    private final int database;
    private final String clientName;
    private final boolean ssl;
    private final SSLSocketFactory sslSocketFactory;
    private final SSLParameters sslParameters;
    private final HostnameVerifier hostnameVerifier;
    private final HostAndPortMapper hostAndPortMapper;
    
    private DefaultJedisClientConfig(final int connectionTimeoutMillis, final int soTimeoutMillis, final int blockingSocketTimeoutMillis, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier, final HostAndPortMapper hostAndPortMapper) {
        this.connectionTimeoutMillis = connectionTimeoutMillis;
        this.socketTimeoutMillis = soTimeoutMillis;
        this.blockingSocketTimeoutMillis = blockingSocketTimeoutMillis;
        this.user = user;
        this.password = password;
        this.database = database;
        this.clientName = clientName;
        this.ssl = ssl;
        this.sslSocketFactory = sslSocketFactory;
        this.sslParameters = sslParameters;
        this.hostnameVerifier = hostnameVerifier;
        this.hostAndPortMapper = hostAndPortMapper;
    }
    
    @Override
    public int getConnectionTimeoutMillis() {
        return this.connectionTimeoutMillis;
    }
    
    @Override
    public int getSocketTimeoutMillis() {
        return this.socketTimeoutMillis;
    }
    
    @Override
    public int getBlockingSocketTimeoutMillis() {
        return this.blockingSocketTimeoutMillis;
    }
    
    @Override
    public String getUser() {
        return this.user;
    }
    
    @Override
    public String getPassword() {
        return this.password;
    }
    
    @Override
    public synchronized void updatePassword(final String password) {
        if (!Objects.equals(this.password, password)) {
            this.password = password;
        }
    }
    
    @Override
    public int getDatabase() {
        return this.database;
    }
    
    @Override
    public String getClientName() {
        return this.clientName;
    }
    
    @Override
    public boolean isSsl() {
        return this.ssl;
    }
    
    @Override
    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }
    
    @Override
    public SSLParameters getSslParameters() {
        return this.sslParameters;
    }
    
    @Override
    public HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }
    
    @Override
    public HostAndPortMapper getHostAndPortMapper() {
        return this.hostAndPortMapper;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static DefaultJedisClientConfig create(final int connectionTimeoutMillis, final int soTimeoutMillis, final int blockingSocketTimeoutMillis, final String user, final String password, final int database, final String clientName, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier, final HostAndPortMapper hostAndPortMapper) {
        return new DefaultJedisClientConfig(connectionTimeoutMillis, soTimeoutMillis, blockingSocketTimeoutMillis, user, password, database, clientName, ssl, sslSocketFactory, sslParameters, hostnameVerifier, hostAndPortMapper);
    }
    
    public static DefaultJedisClientConfig copyConfig(final JedisClientConfig copy) {
        return new DefaultJedisClientConfig(copy.getConnectionTimeoutMillis(), copy.getSocketTimeoutMillis(), copy.getBlockingSocketTimeoutMillis(), copy.getUser(), copy.getPassword(), copy.getDatabase(), copy.getClientName(), copy.isSsl(), copy.getSslSocketFactory(), copy.getSslParameters(), copy.getHostnameVerifier(), copy.getHostAndPortMapper());
    }
    
    public static class Builder
    {
        private int connectionTimeoutMillis;
        private int socketTimeoutMillis;
        private int blockingSocketTimeoutMillis;
        private String user;
        private String password;
        private int database;
        private String clientName;
        private boolean ssl;
        private SSLSocketFactory sslSocketFactory;
        private SSLParameters sslParameters;
        private HostnameVerifier hostnameVerifier;
        private HostAndPortMapper hostAndPortMapper;
        
        private Builder() {
            this.connectionTimeoutMillis = 2000;
            this.socketTimeoutMillis = 2000;
            this.blockingSocketTimeoutMillis = 0;
            this.user = null;
            this.password = null;
            this.database = 0;
            this.clientName = null;
            this.ssl = false;
            this.sslSocketFactory = null;
            this.sslParameters = null;
            this.hostnameVerifier = null;
            this.hostAndPortMapper = null;
        }
        
        public DefaultJedisClientConfig build() {
            return new DefaultJedisClientConfig(this.connectionTimeoutMillis, this.socketTimeoutMillis, this.blockingSocketTimeoutMillis, this.user, this.password, this.database, this.clientName, this.ssl, this.sslSocketFactory, this.sslParameters, this.hostnameVerifier, this.hostAndPortMapper, null);
        }
        
        public Builder timeoutMillis(final int timeoutMillis) {
            this.connectionTimeoutMillis = timeoutMillis;
            this.socketTimeoutMillis = timeoutMillis;
            return this;
        }
        
        public Builder connectionTimeoutMillis(final int connectionTimeoutMillis) {
            this.connectionTimeoutMillis = connectionTimeoutMillis;
            return this;
        }
        
        public Builder socketTimeoutMillis(final int socketTimeoutMillis) {
            this.socketTimeoutMillis = socketTimeoutMillis;
            return this;
        }
        
        public Builder blockingSocketTimeoutMillis(final int blockingSocketTimeoutMillis) {
            this.blockingSocketTimeoutMillis = blockingSocketTimeoutMillis;
            return this;
        }
        
        public Builder user(final String user) {
            this.user = user;
            return this;
        }
        
        public Builder password(final String password) {
            this.password = password;
            return this;
        }
        
        public Builder database(final int database) {
            this.database = database;
            return this;
        }
        
        public Builder clientName(final String clientName) {
            this.clientName = clientName;
            return this;
        }
        
        public Builder ssl(final boolean ssl) {
            this.ssl = ssl;
            return this;
        }
        
        public Builder sslSocketFactory(final SSLSocketFactory sslSocketFactory) {
            this.sslSocketFactory = sslSocketFactory;
            return this;
        }
        
        public Builder sslParameters(final SSLParameters sslParameters) {
            this.sslParameters = sslParameters;
            return this;
        }
        
        public Builder hostnameVerifier(final HostnameVerifier hostnameVerifier) {
            this.hostnameVerifier = hostnameVerifier;
            return this;
        }
        
        public Builder hostAndPortMapper(final HostAndPortMapper hostAndPortMapper) {
            this.hostAndPortMapper = hostAndPortMapper;
            return this;
        }
    }
}
