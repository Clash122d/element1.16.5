// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler;

import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http.websocketx.WebSocketFrame;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseStatus;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketUtils;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.ws.NettyWebSocket;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketUpgradeHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import io.netty.channel.ChannelHandler;

@ChannelHandler.Sharable
public final class WebSocketHandler extends AsyncHttpClientHandler
{
    public WebSocketHandler(final AsyncHttpClientConfig config, final ChannelManager channelManager, final NettyRequestSender requestSender) {
        super(config, channelManager, requestSender);
    }
    
    private static WebSocketUpgradeHandler getWebSocketUpgradeHandler(final NettyResponseFuture<?> future) {
        return (WebSocketUpgradeHandler)future.getAsyncHandler();
    }
    
    private static NettyWebSocket getNettyWebSocket(final NettyResponseFuture<?> future) throws Exception {
        return getWebSocketUpgradeHandler(future).onCompleted();
    }
    
    private void upgrade(final Channel channel, final NettyResponseFuture<?> future, final WebSocketUpgradeHandler handler, final HttpResponse response, final HttpHeaders responseHeaders) throws Exception {
        final boolean validStatus = response.status().equals((Object)HttpResponseStatus.SWITCHING_PROTOCOLS);
        final boolean validUpgrade = response.headers().get((CharSequence)HttpHeaderNames.UPGRADE) != null;
        final String connection = response.headers().get((CharSequence)HttpHeaderNames.CONNECTION);
        final boolean validConnection = HttpHeaderValues.UPGRADE.contentEqualsIgnoreCase((CharSequence)connection);
        final boolean headerOK = handler.onHeadersReceived(responseHeaders) == AsyncHandler.State.CONTINUE;
        if (!headerOK || !validStatus || !validUpgrade || !validConnection) {
            this.requestSender.abort(channel, future, new IOException("Invalid handshake response"));
            return;
        }
        final String accept = response.headers().get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_ACCEPT);
        final String key = WebSocketUtils.getAcceptKey(future.getNettyRequest().getHttpRequest().headers().get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY));
        if (accept == null || !accept.equals(key)) {
            this.requestSender.abort(channel, future, new IOException("Invalid challenge. Actual: " + accept + ". Expected: " + key));
        }
        Channels.setAttribute(channel, future);
        handler.setWebSocket(new NettyWebSocket(channel, responseHeaders));
        this.channelManager.upgradePipelineForWebSockets(channel.pipeline());
        try {
            handler.onOpen();
        }
        catch (final Exception ex) {
            this.logger.warn("onSuccess unexpected exception", (Throwable)ex);
        }
        future.done();
    }
    
    private void abort(final Channel channel, final NettyResponseFuture<?> future, final WebSocketUpgradeHandler handler, final ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus status) {
        try {
            handler.onThrowable(new IOException("Invalid Status code=" + status.getStatusCode() + " text=" + status.getStatusText()));
        }
        finally {
            this.finishUpdate(future, channel, true);
        }
    }
    
    @Override
    public void handleRead(final Channel channel, final NettyResponseFuture<?> future, final Object e) throws Exception {
        if (e instanceof HttpResponse) {
            final HttpResponse response = (HttpResponse)e;
            if (this.logger.isDebugEnabled()) {
                final HttpRequest httpRequest = future.getNettyRequest().getHttpRequest();
                this.logger.debug("\n\nRequest {}\n\nResponse {}\n", (Object)httpRequest, (Object)response);
            }
            final WebSocketUpgradeHandler handler = getWebSocketUpgradeHandler(future);
            final ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus status = new NettyResponseStatus(future.getUri(), response, channel);
            final HttpHeaders responseHeaders = response.headers();
            if (!this.interceptors.exitAfterIntercept(channel, future, handler, response, status, responseHeaders)) {
                switch (handler.onStatusReceived(status)) {
                    case CONTINUE: {
                        this.upgrade(channel, future, handler, response, responseHeaders);
                        break;
                    }
                    default: {
                        this.abort(channel, future, handler, status);
                        break;
                    }
                }
            }
        }
        else if (e instanceof WebSocketFrame) {
            final WebSocketFrame frame = (WebSocketFrame)e;
            final NettyWebSocket webSocket = getNettyWebSocket(future);
            if (webSocket.isReady()) {
                webSocket.handleFrame(frame);
            }
            else {
                webSocket.bufferFrame(frame);
            }
        }
        else if (!(e instanceof LastHttpContent)) {
            this.logger.error("Invalid message {}", e);
        }
    }
    
    @Override
    public void handleException(final NettyResponseFuture<?> future, final Throwable e) {
        this.logger.warn("onError", e);
        try {
            final NettyWebSocket webSocket = getNettyWebSocket(future);
            if (webSocket != null) {
                webSocket.onError(e);
                webSocket.sendCloseFrame();
            }
        }
        catch (final Throwable t) {
            this.logger.error("onError", t);
        }
    }
    
    @Override
    public void handleChannelInactive(final NettyResponseFuture<?> future) {
        this.logger.trace("Connection was closed abnormally (that is, with no close frame being received).");
        try {
            final NettyWebSocket webSocket = getNettyWebSocket(future);
            if (webSocket != null) {
                webSocket.onClose(1006, "Connection was closed abnormally (that is, with no close frame being received).");
            }
        }
        catch (final Throwable t) {
            this.logger.error("onError", t);
        }
    }
}
