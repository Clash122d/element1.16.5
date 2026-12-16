// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import javax.net.ssl.SSLException;
import javax.net.ssl.SSLEngine;

public interface SslEngineFactory
{
    SSLEngine newSslEngine(final AsyncHttpClientConfig p0, final String p1, final int p2);
    
    default void init(final AsyncHttpClientConfig config) throws SSLException {
    }
    
    default void destroy() {
    }
}
