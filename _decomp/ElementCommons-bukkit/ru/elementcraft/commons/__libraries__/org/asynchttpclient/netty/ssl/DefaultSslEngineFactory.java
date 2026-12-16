// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.ssl;

import io.netty.util.ReferenceCountUtil;
import io.netty.buffer.ByteBufAllocator;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import io.netty.handler.ssl.CipherSuiteFilter;
import io.netty.handler.ssl.IdentityCipherSuiteFilter;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import io.netty.handler.ssl.SslProvider;
import io.netty.handler.ssl.SslContextBuilder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import io.netty.handler.ssl.SslContext;

public class DefaultSslEngineFactory extends SslEngineFactoryBase
{
    private volatile SslContext sslContext;
    
    private SslContext buildSslContext(final AsyncHttpClientConfig config) throws SSLException {
        if (config.getSslContext() != null) {
            return config.getSslContext();
        }
        final SslContextBuilder sslContextBuilder = SslContextBuilder.forClient().sslProvider(config.isUseOpenSsl() ? SslProvider.OPENSSL : SslProvider.JDK).sessionCacheSize((long)config.getSslSessionCacheSize()).sessionTimeout((long)config.getSslSessionTimeout());
        if (MiscUtils.isNonEmpty(config.getEnabledProtocols())) {
            sslContextBuilder.protocols(config.getEnabledProtocols());
        }
        if (MiscUtils.isNonEmpty(config.getEnabledCipherSuites())) {
            sslContextBuilder.ciphers((Iterable)Arrays.asList(config.getEnabledCipherSuites()));
        }
        else if (!config.isFilterInsecureCipherSuites()) {
            sslContextBuilder.ciphers((Iterable)null, (CipherSuiteFilter)IdentityCipherSuiteFilter.INSTANCE_DEFAULTING_TO_SUPPORTED_CIPHERS);
        }
        if (config.isUseInsecureTrustManager()) {
            sslContextBuilder.trustManager(InsecureTrustManagerFactory.INSTANCE);
        }
        return this.configureSslContextBuilder(sslContextBuilder).build();
    }
    
    @Override
    public SSLEngine newSslEngine(final AsyncHttpClientConfig config, final String peerHost, final int peerPort) {
        final SSLEngine sslEngine = config.isDisableHttpsEndpointIdentificationAlgorithm() ? this.sslContext.newEngine(ByteBufAllocator.DEFAULT) : this.sslContext.newEngine(ByteBufAllocator.DEFAULT, this.domain(peerHost), peerPort);
        this.configureSslEngine(sslEngine, config);
        return sslEngine;
    }
    
    @Override
    public void init(final AsyncHttpClientConfig config) throws SSLException {
        this.sslContext = this.buildSslContext(config);
    }
    
    @Override
    public void destroy() {
        ReferenceCountUtil.release((Object)this.sslContext);
    }
    
    protected SslContextBuilder configureSslContextBuilder(final SslContextBuilder builder) {
        return builder;
    }
}
