// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.intercept;

import org.slf4j.LoggerFactory;
import io.netty.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import org.slf4j.Logger;

public class ConnectSuccessInterceptor
{
    private static final Logger LOGGER;
    private final ChannelManager channelManager;
    private final NettyRequestSender requestSender;
    
    ConnectSuccessInterceptor(final ChannelManager channelManager, final NettyRequestSender requestSender) {
        this.channelManager = channelManager;
        this.requestSender = requestSender;
    }
    
    public boolean exitAfterHandlingConnect(final Channel channel, final NettyResponseFuture<?> future, final Request request, final ProxyServer proxyServer) {
        if (future.isKeepAlive()) {
            future.attachChannel(channel, true);
        }
        final Uri requestUri = request.getUri();
        ConnectSuccessInterceptor.LOGGER.debug("Connecting to proxy {} for scheme {}", (Object)proxyServer, (Object)requestUri.getScheme());
        final Future<Channel> whenHandshaked = this.channelManager.updatePipelineForHttpTunneling(channel.pipeline(), requestUri);
        future.setReuseChannel(true);
        future.setConnectAllowed(false);
        final Request targetRequest = future.getTargetRequest().toBuilder().build();
        if (whenHandshaked == null) {
            this.requestSender.drainChannelAndExecuteNextRequest(channel, future, targetRequest);
        }
        else {
            this.requestSender.drainChannelAndExecuteNextRequest(channel, future, targetRequest, whenHandshaked);
        }
        return true;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)ConnectSuccessInterceptor.class);
    }
}
