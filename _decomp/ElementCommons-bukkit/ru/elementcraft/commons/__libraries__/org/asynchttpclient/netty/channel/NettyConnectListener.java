// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import org.slf4j.LoggerFactory;
import io.netty.util.concurrent.Future;
import java.net.ConnectException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.future.StackTraceInspector;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.timeout.TimeoutsHolder;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.handler.ssl.SslHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.SimpleFutureListener;
import java.net.InetSocketAddress;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import org.slf4j.Logger;

public final class NettyConnectListener<T>
{
    private static final Logger LOGGER;
    private final NettyRequestSender requestSender;
    private final NettyResponseFuture<T> future;
    private final ChannelManager channelManager;
    private final ConnectionSemaphore connectionSemaphore;
    
    public NettyConnectListener(final NettyResponseFuture<T> future, final NettyRequestSender requestSender, final ChannelManager channelManager, final ConnectionSemaphore connectionSemaphore) {
        this.future = future;
        this.requestSender = requestSender;
        this.channelManager = channelManager;
        this.connectionSemaphore = connectionSemaphore;
    }
    
    private boolean futureIsAlreadyCancelled(final Channel channel) {
        if (this.future.isDone()) {
            Channels.silentlyCloseChannel(channel);
            return true;
        }
        return false;
    }
    
    private void writeRequest(final Channel channel) {
        if (this.futureIsAlreadyCancelled(channel)) {
            return;
        }
        if (NettyConnectListener.LOGGER.isDebugEnabled()) {
            final HttpRequest httpRequest = this.future.getNettyRequest().getHttpRequest();
            NettyConnectListener.LOGGER.debug("Using new Channel '{}' for '{}' to '{}'", new Object[] { channel, httpRequest.method(), httpRequest.uri() });
        }
        Channels.setAttribute(channel, this.future);
        this.channelManager.registerOpenChannel(channel);
        this.future.attachChannel(channel, false);
        this.requestSender.writeRequest(this.future, channel);
    }
    
    public void onSuccess(final Channel channel, final InetSocketAddress remoteAddress) {
        if (this.connectionSemaphore != null) {
            final Object partitionKeyLock = this.future.takePartitionKeyLock();
            if (partitionKeyLock != null) {
                channel.closeFuture().addListener(future -> this.connectionSemaphore.releaseChannelLock(partitionKeyLock));
            }
        }
        Channels.setActiveToken(channel);
        final TimeoutsHolder timeoutsHolder = this.future.getTimeoutsHolder();
        if (this.futureIsAlreadyCancelled(channel)) {
            return;
        }
        final Request request = this.future.getTargetRequest();
        final Uri uri = request.getUri();
        timeoutsHolder.setResolvedRemoteAddress(remoteAddress);
        final ProxyServer proxyServer = this.future.getProxyServer();
        if ((proxyServer == null || proxyServer.getProxyType().isSocks()) && uri.isSecured()) {
            SslHandler sslHandler;
            try {
                sslHandler = this.channelManager.addSslHandler(channel.pipeline(), uri, request.getVirtualHost(), proxyServer != null);
            }
            catch (final Exception sslError) {
                this.onFailure(channel, sslError);
                return;
            }
            final AsyncHandler<?> asyncHandler = this.future.getAsyncHandler();
            try {
                asyncHandler.onTlsHandshakeAttempt();
            }
            catch (final Exception e) {
                NettyConnectListener.LOGGER.error("onTlsHandshakeAttempt crashed", (Throwable)e);
                this.onFailure(channel, e);
                return;
            }
            sslHandler.handshakeFuture().addListener((GenericFutureListener)new SimpleFutureListener<Channel>() {
                @Override
                protected void onSuccess(final Channel value) {
                    try {
                        asyncHandler.onTlsHandshakeSuccess(sslHandler.engine().getSession());
                    }
                    catch (final Exception e) {
                        NettyConnectListener.LOGGER.error("onTlsHandshakeSuccess crashed", (Throwable)e);
                        NettyConnectListener.this.onFailure(channel, e);
                        return;
                    }
                    NettyConnectListener.this.writeRequest(channel);
                }
                
                @Override
                protected void onFailure(final Throwable cause) {
                    try {
                        asyncHandler.onTlsHandshakeFailure(cause);
                    }
                    catch (final Exception e) {
                        NettyConnectListener.LOGGER.error("onTlsHandshakeFailure crashed", (Throwable)e);
                        NettyConnectListener.this.onFailure(channel, e);
                        return;
                    }
                    NettyConnectListener.this.onFailure(channel, cause);
                }
            });
        }
        else {
            this.writeRequest(channel);
        }
    }
    
    public void onFailure(final Channel channel, final Throwable cause) {
        Channels.silentlyCloseChannel(channel);
        final boolean canRetry = this.future.incrementRetryAndCheck();
        NettyConnectListener.LOGGER.debug("Trying to recover from failing to connect channel {} with a retry value of {} ", (Object)channel, (Object)canRetry);
        if (canRetry && cause != null && (this.future.getChannelState() != ChannelState.NEW || StackTraceInspector.recoverOnNettyDisconnectException(cause)) && this.requestSender.retry(this.future)) {
            return;
        }
        NettyConnectListener.LOGGER.debug("Failed to recover from connect exception: {} with channel {}", (Object)cause, (Object)channel);
        final String message = (cause.getMessage() != null) ? cause.getMessage() : this.future.getUri().getBaseUrl();
        final ConnectException e = new ConnectException(message);
        e.initCause(cause);
        this.future.abort(e);
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)NettyConnectListener.class);
    }
}
