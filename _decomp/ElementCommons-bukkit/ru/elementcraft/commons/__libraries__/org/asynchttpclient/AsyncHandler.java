// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequest;
import javax.net.ssl.SSLSession;
import io.netty.channel.Channel;
import java.net.InetSocketAddress;
import java.util.List;
import io.netty.handler.codec.http.HttpHeaders;

public interface AsyncHandler<T>
{
    State onStatusReceived(final HttpResponseStatus p0) throws Exception;
    
    State onHeadersReceived(final HttpHeaders p0) throws Exception;
    
    State onBodyPartReceived(final HttpResponseBodyPart p0) throws Exception;
    
    default State onTrailingHeadersReceived(final HttpHeaders headers) throws Exception {
        return State.CONTINUE;
    }
    
    void onThrowable(final Throwable p0);
    
    T onCompleted() throws Exception;
    
    default void onHostnameResolutionAttempt(final String name) {
    }
    
    default void onHostnameResolutionSuccess(final String name, final List<InetSocketAddress> addresses) {
    }
    
    default void onHostnameResolutionFailure(final String name, final Throwable cause) {
    }
    
    default void onTcpConnectAttempt(final InetSocketAddress remoteAddress) {
    }
    
    default void onTcpConnectSuccess(final InetSocketAddress remoteAddress, final Channel connection) {
    }
    
    default void onTcpConnectFailure(final InetSocketAddress remoteAddress, final Throwable cause) {
    }
    
    default void onTlsHandshakeAttempt() {
    }
    
    default void onTlsHandshakeSuccess(final SSLSession sslSession) {
    }
    
    default void onTlsHandshakeFailure(final Throwable cause) {
    }
    
    default void onConnectionPoolAttempt() {
    }
    
    default void onConnectionPooled(final Channel connection) {
    }
    
    default void onConnectionOffer(final Channel connection) {
    }
    
    default void onRequestSend(final NettyRequest request) {
    }
    
    default void onRetry() {
    }
    
    public enum State
    {
        ABORT, 
        CONTINUE;
    }
}
