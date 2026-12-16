// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.future.StackTraceInspector;
import java.nio.channels.ClosedChannelException;
import io.netty.handler.codec.PrematureChannelClosureException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception.ChannelClosedException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.util.ReferenceCountUtil;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.DiscardEvent;
import io.netty.channel.ChannelHandler;
import io.netty.handler.codec.http.HttpContent;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.handler.codec.http.LastHttpContent;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.OnLastHttpContentCallback;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.intercept.Interceptors;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import org.slf4j.Logger;
import io.netty.channel.ChannelInboundHandlerAdapter;

public abstract class AsyncHttpClientHandler extends ChannelInboundHandlerAdapter
{
    protected final Logger logger;
    protected final AsyncHttpClientConfig config;
    protected final ChannelManager channelManager;
    protected final NettyRequestSender requestSender;
    final Interceptors interceptors;
    final boolean hasIOExceptionFilters;
    
    AsyncHttpClientHandler(final AsyncHttpClientConfig config, final ChannelManager channelManager, final NettyRequestSender requestSender) {
        this.logger = LoggerFactory.getLogger((Class)this.getClass());
        this.config = config;
        this.channelManager = channelManager;
        this.requestSender = requestSender;
        this.interceptors = new Interceptors(config, channelManager, requestSender);
        this.hasIOExceptionFilters = !config.getIoExceptionFilters().isEmpty();
    }
    
    public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
        final Channel channel = ctx.channel();
        final Object attribute = Channels.getAttribute(channel);
        try {
            if (attribute instanceof OnLastHttpContentCallback) {
                if (msg instanceof LastHttpContent) {
                    ((OnLastHttpContentCallback)attribute).call();
                }
            }
            else if (attribute instanceof NettyResponseFuture) {
                final NettyResponseFuture<?> future = (NettyResponseFuture<?>)attribute;
                future.touch();
                this.handleRead(channel, future, msg);
            }
            else if (attribute instanceof StreamedResponsePublisher) {
                final StreamedResponsePublisher publisher = (StreamedResponsePublisher)attribute;
                publisher.future().touch();
                if (msg instanceof HttpContent) {
                    final ByteBuf content = ((HttpContent)msg).content();
                    if (content.isReadable()) {
                        final HttpResponseBodyPart part = this.config.getResponseBodyPartFactory().newResponseBodyPart(content, false);
                        ctx.fireChannelRead((Object)part);
                    }
                    if (msg instanceof LastHttpContent) {
                        ctx.pipeline().remove((ChannelHandler)publisher);
                        ctx.read();
                        this.handleRead(channel, publisher.future(), msg);
                    }
                }
                else {
                    this.logger.info("Received unexpected message while expecting a chunk: " + msg);
                    ctx.pipeline().remove((ChannelHandler)publisher);
                    Channels.setDiscard(channel);
                }
            }
            else if (attribute != DiscardEvent.DISCARD) {
                this.logger.debug("Orphan channel {} with attribute {} received message {}, closing", new Object[] { channel, attribute, msg });
                Channels.silentlyCloseChannel(channel);
            }
        }
        finally {
            ReferenceCountUtil.release(msg);
        }
    }
    
    public void channelInactive(final ChannelHandlerContext ctx) throws Exception {
        if (this.requestSender.isClosed()) {
            return;
        }
        final Channel channel = ctx.channel();
        this.channelManager.removeAll(channel);
        Object attribute = Channels.getAttribute(channel);
        this.logger.debug("Channel Closed: {} with attribute {}", (Object)channel, attribute);
        if (attribute instanceof StreamedResponsePublisher) {
            attribute = ((StreamedResponsePublisher)attribute).future();
        }
        if (attribute instanceof OnLastHttpContentCallback) {
            final OnLastHttpContentCallback callback = (OnLastHttpContentCallback)attribute;
            Channels.setAttribute(channel, callback.future());
            callback.call();
        }
        else if (attribute instanceof NettyResponseFuture) {
            final NettyResponseFuture<?> future = (NettyResponseFuture<?>)attribute;
            future.touch();
            if (this.hasIOExceptionFilters && this.requestSender.applyIoExceptionFiltersAndReplayRequest(future, ChannelClosedException.INSTANCE, channel)) {
                return;
            }
            this.handleChannelInactive(future);
            this.requestSender.handleUnexpectedClosedChannel(channel, future);
        }
    }
    
    public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable e) {
        Throwable cause = MiscUtils.getCause(e);
        if (cause instanceof PrematureChannelClosureException || cause instanceof ClosedChannelException) {
            return;
        }
        final Channel channel = ctx.channel();
        NettyResponseFuture<?> future = null;
        this.logger.debug("Unexpected I/O exception on channel {}", (Object)channel, (Object)cause);
        try {
            Object attribute = Channels.getAttribute(channel);
            if (attribute instanceof StreamedResponsePublisher) {
                ctx.fireExceptionCaught(e);
                attribute = ((StreamedResponsePublisher)attribute).future();
            }
            if (attribute instanceof NettyResponseFuture) {
                future = (NettyResponseFuture)attribute;
                future.attachChannel(null, false);
                future.touch();
                if (cause instanceof IOException && this.hasIOExceptionFilters) {
                    if (!this.requestSender.applyIoExceptionFiltersAndReplayRequest(future, ChannelClosedException.INSTANCE, channel)) {
                        Channels.silentlyCloseChannel(channel);
                    }
                    return;
                }
                if (StackTraceInspector.recoverOnReadOrWriteException(cause)) {
                    this.logger.debug("Trying to recover from dead Channel: {}", (Object)channel);
                    future.pendingException = cause;
                    return;
                }
            }
            else if (attribute instanceof OnLastHttpContentCallback) {
                future = OnLastHttpContentCallback.class.cast(attribute).future();
            }
        }
        catch (final Throwable t) {
            cause = t;
        }
        if (future != null) {
            try {
                this.logger.debug("Was unable to recover Future: {}", (Object)future);
                this.requestSender.abort(channel, future, cause);
                this.handleException(future, e);
            }
            catch (final Throwable t) {
                this.logger.error(t.getMessage(), t);
            }
        }
        this.channelManager.closeChannel(channel);
        Channels.silentlyCloseChannel(channel);
    }
    
    public void channelActive(final ChannelHandlerContext ctx) {
        ctx.read();
    }
    
    public void channelReadComplete(final ChannelHandlerContext ctx) {
        if (!this.isHandledByReactiveStreams(ctx)) {
            ctx.read();
        }
        else {
            ctx.fireChannelReadComplete();
        }
    }
    
    private boolean isHandledByReactiveStreams(final ChannelHandlerContext ctx) {
        return Channels.getAttribute(ctx.channel()) instanceof StreamedResponsePublisher;
    }
    
    void finishUpdate(final NettyResponseFuture<?> future, final Channel channel, final boolean close) {
        future.cancelTimeouts();
        if (close) {
            this.channelManager.closeChannel(channel);
        }
        else {
            this.channelManager.tryToOfferChannelToPool(channel, future.getAsyncHandler(), true, future.getPartitionKey());
        }
        try {
            future.done();
        }
        catch (final Exception t) {
            this.logger.debug(t.getMessage(), (Throwable)t);
        }
    }
    
    public abstract void handleRead(final Channel p0, final NettyResponseFuture<?> p1, final Object p2) throws Exception;
    
    public abstract void handleException(final NettyResponseFuture<?> p0, final Throwable p1);
    
    public abstract void handleChannelInactive(final NettyResponseFuture<?> p0);
}
