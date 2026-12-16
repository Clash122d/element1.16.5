// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import io.netty.buffer.Unpooled;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public class ReactiveStreamsBodyGenerator implements FeedableBodyGenerator
{
    private final Publisher<ByteBuf> publisher;
    private final FeedableBodyGenerator feedableBodyGenerator;
    private final long contentLength;
    private volatile FeedListener feedListener;
    
    public ReactiveStreamsBodyGenerator(final Publisher<ByteBuf> publisher, final long contentLength) {
        this.publisher = publisher;
        this.feedableBodyGenerator = new UnboundedQueueFeedableBodyGenerator();
        this.contentLength = contentLength;
    }
    
    public Publisher<ByteBuf> getPublisher() {
        return this.publisher;
    }
    
    @Override
    public boolean feed(final ByteBuf buffer, final boolean isLast) throws Exception {
        return this.feedableBodyGenerator.feed(buffer, isLast);
    }
    
    @Override
    public void setListener(final FeedListener listener) {
        this.feedListener = listener;
        this.feedableBodyGenerator.setListener(listener);
    }
    
    public long getContentLength() {
        return this.contentLength;
    }
    
    @Override
    public Body createBody() {
        return new StreamedBody(this.feedableBodyGenerator, this.contentLength);
    }
    
    private class StreamedBody implements Body
    {
        private final AtomicBoolean initialized;
        private final SimpleSubscriber subscriber;
        private final Body body;
        private final long contentLength;
        
        public StreamedBody(final FeedableBodyGenerator bodyGenerator, final long contentLength) {
            this.initialized = new AtomicBoolean(false);
            this.body = bodyGenerator.createBody();
            this.subscriber = new SimpleSubscriber(bodyGenerator);
            this.contentLength = contentLength;
        }
        
        @Override
        public void close() throws IOException {
            this.body.close();
        }
        
        @Override
        public long getContentLength() {
            return this.contentLength;
        }
        
        @Override
        public BodyState transferTo(final ByteBuf target) throws IOException {
            if (this.initialized.compareAndSet(false, true)) {
                ReactiveStreamsBodyGenerator.this.publisher.subscribe(this.subscriber);
            }
            return this.body.transferTo(target);
        }
    }
    
    private class SimpleSubscriber implements Subscriber<ByteBuf>
    {
        private final Logger LOGGER;
        private final FeedableBodyGenerator feeder;
        private volatile Subscription subscription;
        
        public SimpleSubscriber(final FeedableBodyGenerator feeder) {
            this.LOGGER = LoggerFactory.getLogger((Class)SimpleSubscriber.class);
            this.feeder = feeder;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            Assertions.assertNotNull(s, "subscription");
            if (this.subscription != null) {
                s.cancel();
            }
            else {
                (this.subscription = s).request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final ByteBuf b) {
            Assertions.assertNotNull(b, "bytebuf");
            try {
                this.feeder.feed(b, false);
            }
            catch (final Exception e) {
                this.LOGGER.error("Exception occurred while processing element in stream.", (Throwable)e);
                this.subscription.cancel();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            Assertions.assertNotNull(t, "throwable");
            this.LOGGER.debug("Error occurred while consuming body stream.", t);
            final FeedListener listener = ReactiveStreamsBodyGenerator.this.feedListener;
            if (listener != null) {
                listener.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            try {
                this.feeder.feed(Unpooled.EMPTY_BUFFER, true);
            }
            catch (final Exception e) {
                this.LOGGER.info("Ignoring exception occurred while completing stream processing.", (Throwable)e);
                this.subscription.cancel();
            }
        }
    }
}
