// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.ssl;

import javax.net.ssl.SSLEngine;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import javax.net.ssl.SSLContext;

public class JsseSslEngineFactory extends SslEngineFactoryBase
{
    private final SSLContext sslContext;
    
    public JsseSslEngineFactory(final SSLContext sslContext) {
        this.sslContext = sslContext;
    }
    
    @Override
    public SSLEngine newSslEngine(final AsyncHttpClientConfig config, final String peerHost, final int peerPort) {
        final SSLEngine sslEngine = this.sslContext.createSSLEngine(this.domain(peerHost), peerPort);
        this.configureSslEngine(sslEngine, config);
        return sslEngine;
    }
}
