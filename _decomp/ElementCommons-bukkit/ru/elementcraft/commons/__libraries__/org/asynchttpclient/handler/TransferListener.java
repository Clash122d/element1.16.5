// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler;

import io.netty.handler.codec.http.HttpHeaders;

public interface TransferListener
{
    void onRequestHeadersSent(final HttpHeaders p0);
    
    void onResponseHeadersReceived(final HttpHeaders p0);
    
    void onBytesReceived(final byte[] p0);
    
    void onBytesSent(final long p0, final long p1, final long p2);
    
    void onRequestResponseCompleted();
    
    void onThrowable(final Throwable p0);
}
