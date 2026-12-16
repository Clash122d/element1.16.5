// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws;

import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpConstants;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.ws.NettyWebSocket;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;

public class WebSocketUpgradeHandler implements AsyncHandler<NettyWebSocket>
{
    private final List<WebSocketListener> listeners;
    private NettyWebSocket webSocket;
    
    public WebSocketUpgradeHandler(final List<WebSocketListener> listeners) {
        this.listeners = listeners;
    }
    
    protected void setWebSocket0(final NettyWebSocket webSocket) {
    }
    
    protected void onStatusReceived0(final HttpResponseStatus responseStatus) throws Exception {
    }
    
    protected void onHeadersReceived0(final HttpHeaders headers) throws Exception {
    }
    
    protected void onBodyPartReceived0(final HttpResponseBodyPart bodyPart) throws Exception {
    }
    
    protected void onCompleted0() throws Exception {
    }
    
    protected void onThrowable0(final Throwable t) {
    }
    
    protected void onOpen0() {
    }
    
    @Override
    public final State onStatusReceived(final HttpResponseStatus responseStatus) throws Exception {
        this.onStatusReceived0(responseStatus);
        return (responseStatus.getStatusCode() == HttpConstants.ResponseStatusCodes.SWITCHING_PROTOCOLS_101) ? State.CONTINUE : State.ABORT;
    }
    
    @Override
    public final State onHeadersReceived(final HttpHeaders headers) throws Exception {
        this.onHeadersReceived0(headers);
        return State.CONTINUE;
    }
    
    @Override
    public final State onBodyPartReceived(final HttpResponseBodyPart bodyPart) throws Exception {
        this.onBodyPartReceived0(bodyPart);
        return State.CONTINUE;
    }
    
    @Override
    public final NettyWebSocket onCompleted() throws Exception {
        this.onCompleted0();
        return this.webSocket;
    }
    
    @Override
    public final void onThrowable(final Throwable t) {
        this.onThrowable0(t);
        for (final WebSocketListener listener : this.listeners) {
            if (this.webSocket != null) {
                this.webSocket.addWebSocketListener(listener);
            }
            listener.onError(t);
        }
    }
    
    public final void setWebSocket(final NettyWebSocket webSocket) {
        this.setWebSocket0(this.webSocket = webSocket);
    }
    
    public final void onOpen() {
        this.onOpen0();
        for (final WebSocketListener listener : this.listeners) {
            this.webSocket.addWebSocketListener(listener);
            listener.onOpen(this.webSocket);
        }
        this.webSocket.processBufferedFrames();
    }
    
    public static final class Builder
    {
        private List<WebSocketListener> listeners;
        
        public Builder() {
            this.listeners = new ArrayList<WebSocketListener>(1);
        }
        
        public Builder addWebSocketListener(final WebSocketListener listener) {
            this.listeners.add(listener);
            return this;
        }
        
        public Builder removeWebSocketListener(final WebSocketListener listener) {
            this.listeners.remove(listener);
            return this;
        }
        
        public WebSocketUpgradeHandler build() {
            return new WebSocketUpgradeHandler(this.listeners);
        }
    }
}
