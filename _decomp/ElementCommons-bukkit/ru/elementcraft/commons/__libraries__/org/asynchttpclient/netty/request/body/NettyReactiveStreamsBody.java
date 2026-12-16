// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import io.netty.util.concurrent.Future;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.concurrent.EventExecutor;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.com.typesafe.netty.HandlerSubscriber;
import io.netty.handler.codec.http.DefaultHttpContent;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import org.slf4j.LoggerFactory;
import io.netty.handler.codec.http.HttpContent;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import io.netty.channel.ChannelHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import org.slf4j.Logger;

public class NettyReactiveStreamsBody implements NettyBody
{
    private static final Logger LOGGER;
    private static final String NAME_IN_CHANNEL_PIPELINE = "request-body-streamer";
    private final Publisher<ByteBuf> publisher;
    private final long contentLength;
    
    public NettyReactiveStreamsBody(final Publisher<ByteBuf> publisher, final long contentLength) {
        this.publisher = publisher;
        this.contentLength = contentLength;
    }
    
    @Override
    public long getContentLength() {
        return this.contentLength;
    }
    
    @Override
    public void write(final Channel channel, final NettyResponseFuture<?> future) {
        if (future.isStreamConsumed()) {
            NettyReactiveStreamsBody.LOGGER.warn("Stream has already been consumed and cannot be reset");
        }
        else {
            future.setStreamConsumed(true);
            final NettySubscriber subscriber = new NettySubscriber(channel, future);
            channel.pipeline().addLast("request-body-streamer", (ChannelHandler)subscriber);
            this.publisher.subscribe(new SubscriberAdapter(subscriber));
            subscriber.delayedStart();
        }
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)NettyReactiveStreamsBody.class);
    }
    
    private static class SubscriberAdapter implements Subscriber<ByteBuf>
    {
        private final Subscriber<HttpContent> subscriber;
        
        SubscriberAdapter(final Subscriber<HttpContent> subscriber) {
            this.subscriber = subscriber;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.subscriber.onSubscribe(s);
        }
        
        @Override
        public void onNext(final ByteBuf buffer) {
            final HttpContent content = (HttpContent)new DefaultHttpContent(buffer);
            this.subscriber.onNext(content);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.subscriber.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.subscriber.onComplete();
        }
    }
    
    private static class NettySubscriber extends HandlerSubscriber<HttpContent>
    {
        private static final Logger LOGGER;
        private static final Subscription DO_NOT_DELAY;
        private final Channel channel;
        private final NettyResponseFuture<?> future;
        private AtomicReference<Subscription> deferredSubscription;
        
        NettySubscriber(final Channel channel, final NettyResponseFuture<?> future) {
            super((EventExecutor)channel.eventLoop());
            this.deferredSubscription = new AtomicReference<Subscription>();
            this.channel = channel;
            this.future = future;
        }
        
        @Override
        protected void complete() {
            this.channel.eventLoop().execute(() -> this.channel.writeAndFlush((Object)LastHttpContent.EMPTY_LAST_CONTENT).addListener(future -> this.removeFromPipeline()));
        }
        
        @Override
        public void onSubscribe(final Subscription subscription) {
            if (!this.deferredSubscription.compareAndSet(null, subscription)) {
                super.onSubscribe(subscription);
            }
        }
        
        void delayedStart() {
            final Subscription subscription = this.deferredSubscription.getAndSet(NettySubscriber.DO_NOT_DELAY);
            if (subscription != null) {
                super.onSubscribe(subscription);
            }
        }
        
        @Override
        protected void error(final Throwable error) {
            Assertions.assertNotNull(error, "error");
            this.removeFromPipeline();
            this.future.abort(error);
        }
        
        private void removeFromPipeline() {
            try {
                this.channel.pipeline().remove((ChannelHandler)this);
                NettySubscriber.LOGGER.debug(String.format("Removed handler %s from pipeline.", "request-body-streamer"));
            }
            catch (final NoSuchElementException e) {
                NettySubscriber.LOGGER.debug(String.format("Failed to remove handler %s from pipeline.", "request-body-streamer"), (Throwable)e);
            }
        }
        
        static {
            LOGGER = LoggerFactory.getLogger((Class)NettySubscriber.class);
            DO_NOT_DELAY = new Subscription() {
                @Override
                public void cancel() {
                }
                
                @Override
                public void request(final long l) {
                }
            };
        }
    }
}
