// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.LoggerFactory;
import io.netty.util.concurrent.EventExecutor;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import ru.elementcraft.commons.__libraries__.com.typesafe.netty.HandlerPublisher;

public class StreamedResponsePublisher extends HandlerPublisher<HttpResponseBodyPart>
{
    protected final Logger logger;
    private final ChannelManager channelManager;
    private final NettyResponseFuture<?> future;
    private final Channel channel;
    private volatile boolean hasOutstandingRequest;
    private Throwable error;
    
    StreamedResponsePublisher(final EventExecutor executor, final ChannelManager channelManager, final NettyResponseFuture<?> future, final Channel channel) {
        super(executor, HttpResponseBodyPart.class);
        this.logger = LoggerFactory.getLogger((Class)this.getClass());
        this.hasOutstandingRequest = false;
        this.channelManager = channelManager;
        this.future = future;
        this.channel = channel;
    }
    
    @Override
    protected void cancelled() {
        this.logger.debug("Subscriber cancelled, ignoring the rest of the body");
        try {
            this.future.done();
        }
        catch (final Exception t) {
            this.logger.debug(t.getMessage(), (Throwable)t);
        }
        this.channelManager.closeChannel(this.channel);
    }
    
    @Override
    protected void requestDemand() {
        this.hasOutstandingRequest = true;
        super.requestDemand();
    }
    
    @Override
    public void channelReadComplete(final ChannelHandlerContext ctx) throws Exception {
        this.hasOutstandingRequest = false;
        super.channelReadComplete(ctx);
    }
    
    @Override
    public void subscribe(final Subscriber<? super HttpResponseBodyPart> subscriber) {
        super.subscribe(new ErrorReplacingSubscriber(subscriber));
    }
    
    public boolean hasOutstandingRequest() {
        return this.hasOutstandingRequest;
    }
    
    NettyResponseFuture<?> future() {
        return this.future;
    }
    
    public void setError(final Throwable t) {
        this.error = t;
    }
    
    private class ErrorReplacingSubscriber implements Subscriber<HttpResponseBodyPart>
    {
        private final Subscriber<? super HttpResponseBodyPart> subscriber;
        
        ErrorReplacingSubscriber(final Subscriber<? super HttpResponseBodyPart> subscriber) {
            this.subscriber = subscriber;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.subscriber.onSubscribe(s);
        }
        
        @Override
        public void onNext(final HttpResponseBodyPart httpResponseBodyPart) {
            this.subscriber.onNext(httpResponseBodyPart);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.subscriber.onError(t);
        }
        
        @Override
        public void onComplete() {
            final Throwable replacementError = StreamedResponsePublisher.this.error;
            if (replacementError == null) {
                this.subscriber.onComplete();
            }
            else {
                this.subscriber.onError(replacementError);
            }
        }
    }
}
