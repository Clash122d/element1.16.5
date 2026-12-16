// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.ssl;

import javax.net.ssl.SSLParameters;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import javax.net.ssl.SSLEngine;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.SslEngineFactory;

public abstract class SslEngineFactoryBase implements SslEngineFactory
{
    protected String domain(final String hostname) {
        final int fqdnLength = hostname.length() - 1;
        return (hostname.charAt(fqdnLength) == '.') ? hostname.substring(0, fqdnLength) : hostname;
    }
    
    protected void configureSslEngine(final SSLEngine sslEngine, final AsyncHttpClientConfig config) {
        sslEngine.setUseClientMode(true);
        if (!config.isDisableHttpsEndpointIdentificationAlgorithm()) {
            final SSLParameters params = sslEngine.getSSLParameters();
            params.setEndpointIdentificationAlgorithm("HTTPS");
            sslEngine.setSSLParameters(params);
        }
    }
}
