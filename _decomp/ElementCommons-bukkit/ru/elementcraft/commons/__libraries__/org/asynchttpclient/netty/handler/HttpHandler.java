// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler;

import java.io.IOException;
import io.netty.handler.codec.DecoderResultProvider;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpRequest;
import java.net.InetSocketAddress;
import io.netty.handler.codec.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.concurrent.EventExecutor;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.StreamedAsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseStatus;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import io.netty.channel.ChannelHandler;

@ChannelHandler.Sharable
public final class HttpHandler extends AsyncHttpClientHandler
{
    public HttpHandler(final AsyncHttpClientConfig config, final ChannelManager channelManager, final NettyRequestSender requestSender) {
        super(config, channelManager, requestSender);
    }
    
    private boolean abortAfterHandlingStatus(final AsyncHandler<?> handler, final NettyResponseStatus status) throws Exception {
        return handler.onStatusReceived(status) == AsyncHandler.State.ABORT;
    }
    
    private boolean abortAfterHandlingHeaders(final AsyncHandler<?> handler, final HttpHeaders responseHeaders) throws Exception {
        return !responseHeaders.isEmpty() && handler.onHeadersReceived(responseHeaders) == AsyncHandler.State.ABORT;
    }
    
    private boolean abortAfterHandlingReactiveStreams(final Channel channel, final NettyResponseFuture<?> future, final AsyncHandler<?> handler) {
        if (handler instanceof StreamedAsyncHandler) {
            final StreamedAsyncHandler<?> streamedAsyncHandler = (StreamedAsyncHandler)handler;
            final StreamedResponsePublisher publisher = new StreamedResponsePublisher((EventExecutor)channel.eventLoop(), this.channelManager, future, channel);
            channel.pipeline().addLast((EventExecutorGroup)channel.eventLoop(), "streamedAsyncHandler", (ChannelHandler)publisher);
            Channels.setAttribute(channel, publisher);
            return streamedAsyncHandler.onStream(publisher) == AsyncHandler.State.ABORT;
        }
        return false;
    }
    
    private void handleHttpResponse(final HttpResponse response, final Channel channel, final NettyResponseFuture<?> future, final AsyncHandler<?> handler) throws Exception {
        final HttpRequest httpRequest = future.getNettyRequest().getHttpRequest();
        this.logger.debug("\n\nRequest {}\n\nResponse {}\n", (Object)httpRequest, (Object)response);
        future.setKeepAlive(this.config.getKeepAliveStrategy().keepAlive((InetSocketAddress)channel.remoteAddress(), future.getTargetRequest(), httpRequest, response));
        final NettyResponseStatus status = new NettyResponseStatus(future.getUri(), response, channel);
        final HttpHeaders responseHeaders = response.headers();
        if (!this.interceptors.exitAfterIntercept(channel, future, handler, response, status, responseHeaders)) {
            final boolean abort = this.abortAfterHandlingStatus(handler, status) || this.abortAfterHandlingHeaders(handler, responseHeaders) || this.abortAfterHandlingReactiveStreams(channel, future, handler);
            if (abort) {
                this.finishUpdate(future, channel, true);
            }
        }
    }
    
    private void handleChunk(final HttpContent chunk, final Channel channel, final NettyResponseFuture<?> future, final AsyncHandler<?> handler) throws Exception {
        boolean abort = false;
        final boolean last = chunk instanceof LastHttpContent;
        if (last) {
            final LastHttpContent lastChunk = (LastHttpContent)chunk;
            final HttpHeaders trailingHeaders = lastChunk.trailingHeaders();
            if (!trailingHeaders.isEmpty()) {
                abort = (handler.onTrailingHeadersReceived(trailingHeaders) == AsyncHandler.State.ABORT);
            }
        }
        final ByteBuf buf = chunk.content();
        if (!abort && !(handler instanceof StreamedAsyncHandler) && (buf.isReadable() || last)) {
            final HttpResponseBodyPart bodyPart = this.config.getResponseBodyPartFactory().newResponseBodyPart(buf, last);
            abort = (handler.onBodyPartReceived(bodyPart) == AsyncHandler.State.ABORT);
        }
        if (abort || last) {
            final boolean close = abort || !future.isKeepAlive();
            this.finishUpdate(future, channel, close);
        }
    }
    
    @Override
    public void handleRead(final Channel channel, final NettyResponseFuture<?> future, final Object e) throws Exception {
        if (future.isDone()) {
            this.channelManager.closeChannel(channel);
            return;
        }
        final AsyncHandler<?> handler = future.getAsyncHandler();
        try {
            if (e instanceof DecoderResultProvider) {
                final DecoderResultProvider object = (DecoderResultProvider)e;
                final Throwable t = object.decoderResult().cause();
                if (t != null) {
                    this.readFailed(channel, future, t);
                    return;
                }
            }
            if (e instanceof HttpResponse) {
                this.handleHttpResponse((HttpResponse)e, channel, future, handler);
            }
            else if (e instanceof HttpContent) {
                this.handleChunk((HttpContent)e, channel, future, handler);
            }
        }
        catch (final Exception t2) {
            if (this.hasIOExceptionFilters && t2 instanceof IOException && this.requestSender.applyIoExceptionFiltersAndReplayRequest(future, (IOException)t2, channel)) {
                return;
            }
            this.readFailed(channel, future, t2);
            throw t2;
        }
    }
    
    private void readFailed(final Channel channel, final NettyResponseFuture<?> future, final Throwable t) {
        try {
            this.requestSender.abort(channel, future, t);
        }
        catch (final Exception abortException) {
            this.logger.debug("Abort failed", (Throwable)abortException);
        }
        finally {
            this.finishUpdate(future, channel, true);
        }
    }
    
    @Override
    public void handleException(final NettyResponseFuture<?> future, final Throwable error) {
    }
    
    @Override
    public void handleChannelInactive(final NettyResponseFuture<?> future) {
    }
}
