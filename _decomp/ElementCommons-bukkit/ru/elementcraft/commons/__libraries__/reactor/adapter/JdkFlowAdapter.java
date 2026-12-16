// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.adapter;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.util.concurrent.Flow;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public abstract class JdkFlowAdapter
{
    public static <T> Flow.Publisher<T> publisherToFlowPublisher(final Publisher<T> publisher) {
        return new PublisherAsFlowPublisher<T>((Publisher)publisher);
    }
    
    public static <T> Flux<T> flowPublisherToFlux(final Flow.Publisher<T> publisher) {
        return new FlowPublisherAsFlux<T>((Flow.Publisher)publisher);
    }
    
    JdkFlowAdapter() {
    }
    
    private static class FlowPublisherAsFlux<T> extends Flux<T> implements Scannable
    {
        private final Flow.Publisher<T> pub;
        
        private FlowPublisherAsFlux(final Flow.Publisher<T> pub) {
            this.pub = pub;
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super T> actual) {
            this.pub.subscribe(new SubscriberToRS<Object>(actual));
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            return null;
        }
    }
    
    private static class PublisherAsFlowPublisher<T> implements Flow.Publisher<T>
    {
        private final ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher<T> pub;
        
        private PublisherAsFlowPublisher(final ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher<T> pub) {
            this.pub = pub;
        }
        
        @Override
        public void subscribe(final Flow.Subscriber<? super T> subscriber) {
            this.pub.subscribe(new FlowSubscriber<Object>(subscriber));
        }
    }
    
    private static class FlowSubscriber<T> implements CoreSubscriber<T>, Flow.Subscription
    {
        private final Flow.Subscriber<? super T> subscriber;
        ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription subscription;
        
        public FlowSubscriber(final Flow.Subscriber<? super T> subscriber) {
            this.subscriber = subscriber;
        }
        
        @Override
        public void onSubscribe(final ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription s) {
            this.subscription = s;
            this.subscriber.onSubscribe(this);
        }
        
        @Override
        public void onNext(final T o) {
            this.subscriber.onNext(o);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.subscriber.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.subscriber.onComplete();
        }
        
        @Override
        public void request(final long n) {
            this.subscription.request(n);
        }
        
        @Override
        public void cancel() {
            this.subscription.cancel();
        }
    }
    
    private static class SubscriberToRS<T> implements Flow.Subscriber<T>, Subscription
    {
        private final ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber<? super T> s;
        Flow.Subscription subscription;
        
        public SubscriberToRS(final ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber<? super T> s) {
            this.s = s;
        }
        
        @Override
        public void onSubscribe(final Flow.Subscription subscription) {
            this.subscription = subscription;
            this.s.onSubscribe(this);
        }
        
        @Override
        public void onNext(final T o) {
            this.s.onNext(o);
        }
        
        @Override
        public void onError(final Throwable throwable) {
            this.s.onError(throwable);
        }
        
        @Override
        public void onComplete() {
            this.s.onComplete();
        }
        
        @Override
        public void request(final long n) {
            this.subscription.request(n);
        }
        
        @Override
        public void cancel() {
            this.subscription.cancel();
        }
    }
}
