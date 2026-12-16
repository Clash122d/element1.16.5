// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reactivestreams;

import java.util.Objects;
import java.util.concurrent.Flow;

public final class FlowAdapters
{
    private FlowAdapters() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T> Publisher<T> toPublisher(final Flow.Publisher<? extends T> flowPublisher) {
        Objects.requireNonNull(flowPublisher, "flowPublisher");
        Publisher<T> publisher;
        if (flowPublisher instanceof FlowPublisherFromReactive) {
            publisher = (Publisher<T>)((FlowPublisherFromReactive)flowPublisher).reactiveStreams;
        }
        else if (flowPublisher instanceof Publisher) {
            publisher = (Publisher)flowPublisher;
        }
        else {
            publisher = new ReactivePublisherFromFlow<T>(flowPublisher);
        }
        return publisher;
    }
    
    public static <T> Flow.Publisher<T> toFlowPublisher(final Publisher<? extends T> reactiveStreamsPublisher) {
        Objects.requireNonNull(reactiveStreamsPublisher, "reactiveStreamsPublisher");
        Flow.Publisher<T> flowPublisher;
        if (reactiveStreamsPublisher instanceof ReactivePublisherFromFlow) {
            flowPublisher = (Flow.Publisher<T>)((ReactivePublisherFromFlow)reactiveStreamsPublisher).flow;
        }
        else if (reactiveStreamsPublisher instanceof Flow.Publisher) {
            flowPublisher = (Flow.Publisher)reactiveStreamsPublisher;
        }
        else {
            flowPublisher = new FlowPublisherFromReactive<T>(reactiveStreamsPublisher);
        }
        return flowPublisher;
    }
    
    public static <T, U> Processor<T, U> toProcessor(final Flow.Processor<? super T, ? extends U> flowProcessor) {
        Objects.requireNonNull(flowProcessor, "flowProcessor");
        Processor<T, U> processor;
        if (flowProcessor instanceof FlowToReactiveProcessor) {
            processor = (Processor<T, U>)((FlowToReactiveProcessor)flowProcessor).reactiveStreams;
        }
        else if (flowProcessor instanceof Processor) {
            processor = (Processor)flowProcessor;
        }
        else {
            processor = new ReactiveToFlowProcessor<T, U>(flowProcessor);
        }
        return processor;
    }
    
    public static <T, U> Flow.Processor<T, U> toFlowProcessor(final Processor<? super T, ? extends U> reactiveStreamsProcessor) {
        Objects.requireNonNull(reactiveStreamsProcessor, "reactiveStreamsProcessor");
        Flow.Processor<T, U> flowProcessor;
        if (reactiveStreamsProcessor instanceof ReactiveToFlowProcessor) {
            flowProcessor = (Flow.Processor<T, U>)((ReactiveToFlowProcessor)reactiveStreamsProcessor).flow;
        }
        else if (reactiveStreamsProcessor instanceof Flow.Processor) {
            flowProcessor = (Flow.Processor)reactiveStreamsProcessor;
        }
        else {
            flowProcessor = new FlowToReactiveProcessor<T, U>(reactiveStreamsProcessor);
        }
        return flowProcessor;
    }
    
    public static <T> Flow.Subscriber<T> toFlowSubscriber(final Subscriber<T> reactiveStreamsSubscriber) {
        Objects.requireNonNull(reactiveStreamsSubscriber, "reactiveStreamsSubscriber");
        Flow.Subscriber<T> flowSubscriber;
        if (reactiveStreamsSubscriber instanceof ReactiveToFlowSubscriber) {
            flowSubscriber = (Flow.Subscriber<T>)((ReactiveToFlowSubscriber)reactiveStreamsSubscriber).flow;
        }
        else if (reactiveStreamsSubscriber instanceof Flow.Subscriber) {
            flowSubscriber = (Flow.Subscriber)reactiveStreamsSubscriber;
        }
        else {
            flowSubscriber = new FlowToReactiveSubscriber<T>(reactiveStreamsSubscriber);
        }
        return flowSubscriber;
    }
    
    public static <T> Subscriber<T> toSubscriber(final Flow.Subscriber<T> flowSubscriber) {
        Objects.requireNonNull(flowSubscriber, "flowSubscriber");
        Subscriber<T> subscriber;
        if (flowSubscriber instanceof FlowToReactiveSubscriber) {
            subscriber = (Subscriber<T>)((FlowToReactiveSubscriber)flowSubscriber).reactiveStreams;
        }
        else if (flowSubscriber instanceof Subscriber) {
            subscriber = (Subscriber)flowSubscriber;
        }
        else {
            subscriber = new ReactiveToFlowSubscriber<T>(flowSubscriber);
        }
        return subscriber;
    }
    
    static final class FlowToReactiveSubscription implements Flow.Subscription
    {
        final ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription reactiveStreams;
        
        public FlowToReactiveSubscription(final ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription reactive) {
            this.reactiveStreams = reactive;
        }
        
        @Override
        public void request(final long n) {
            this.reactiveStreams.request(n);
        }
        
        @Override
        public void cancel() {
            this.reactiveStreams.cancel();
        }
    }
    
    static final class ReactiveToFlowSubscription implements Subscription
    {
        final Flow.Subscription flow;
        
        public ReactiveToFlowSubscription(final Flow.Subscription flow) {
            this.flow = flow;
        }
        
        @Override
        public void request(final long n) {
            this.flow.request(n);
        }
        
        @Override
        public void cancel() {
            this.flow.cancel();
        }
    }
    
    static final class FlowToReactiveSubscriber<T> implements Flow.Subscriber<T>
    {
        final ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber<? super T> reactiveStreams;
        
        public FlowToReactiveSubscriber(final ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber<? super T> reactive) {
            this.reactiveStreams = reactive;
        }
        
        @Override
        public void onSubscribe(final Flow.Subscription subscription) {
            this.reactiveStreams.onSubscribe((subscription == null) ? null : new ReactiveToFlowSubscription(subscription));
        }
        
        @Override
        public void onNext(final T item) {
            this.reactiveStreams.onNext(item);
        }
        
        @Override
        public void onError(final Throwable throwable) {
            this.reactiveStreams.onError(throwable);
        }
        
        @Override
        public void onComplete() {
            this.reactiveStreams.onComplete();
        }
    }
    
    static final class ReactiveToFlowSubscriber<T> implements Subscriber<T>
    {
        final Flow.Subscriber<? super T> flow;
        
        public ReactiveToFlowSubscriber(final Flow.Subscriber<? super T> flow) {
            this.flow = flow;
        }
        
        @Override
        public void onSubscribe(final Subscription subscription) {
            this.flow.onSubscribe((subscription == null) ? null : new FlowToReactiveSubscription(subscription));
        }
        
        @Override
        public void onNext(final T item) {
            this.flow.onNext(item);
        }
        
        @Override
        public void onError(final Throwable throwable) {
            this.flow.onError(throwable);
        }
        
        @Override
        public void onComplete() {
            this.flow.onComplete();
        }
    }
    
    static final class ReactiveToFlowProcessor<T, U> implements Processor<T, U>
    {
        final Flow.Processor<? super T, ? extends U> flow;
        
        public ReactiveToFlowProcessor(final Flow.Processor<? super T, ? extends U> flow) {
            this.flow = flow;
        }
        
        @Override
        public void onSubscribe(final Subscription subscription) {
            this.flow.onSubscribe((subscription == null) ? null : new FlowToReactiveSubscription(subscription));
        }
        
        @Override
        public void onNext(final T t) {
            this.flow.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.flow.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.flow.onComplete();
        }
        
        @Override
        public void subscribe(final Subscriber<? super U> s) {
            this.flow.subscribe((s == null) ? null : new FlowToReactiveSubscriber<Object>((Subscriber<? super Object>)s));
        }
    }
    
    static final class FlowToReactiveProcessor<T, U> implements Flow.Processor<T, U>
    {
        final ru.elementcraft.commons.__libraries__.org.reactivestreams.Processor<? super T, ? extends U> reactiveStreams;
        
        public FlowToReactiveProcessor(final ru.elementcraft.commons.__libraries__.org.reactivestreams.Processor<? super T, ? extends U> reactive) {
            this.reactiveStreams = reactive;
        }
        
        @Override
        public void onSubscribe(final Flow.Subscription subscription) {
            this.reactiveStreams.onSubscribe((subscription == null) ? null : new ReactiveToFlowSubscription(subscription));
        }
        
        @Override
        public void onNext(final T t) {
            this.reactiveStreams.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.reactiveStreams.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.reactiveStreams.onComplete();
        }
        
        @Override
        public void subscribe(final Flow.Subscriber<? super U> s) {
            this.reactiveStreams.subscribe((s == null) ? null : new ReactiveToFlowSubscriber<Object>((Flow.Subscriber<? super Object>)s));
        }
    }
    
    static final class ReactivePublisherFromFlow<T> implements Publisher<T>
    {
        final Flow.Publisher<? extends T> flow;
        
        public ReactivePublisherFromFlow(final Flow.Publisher<? extends T> flowPublisher) {
            this.flow = flowPublisher;
        }
        
        @Override
        public void subscribe(final Subscriber<? super T> reactive) {
            this.flow.subscribe((reactive == null) ? null : new FlowToReactiveSubscriber<Object>(reactive));
        }
    }
    
    static final class FlowPublisherFromReactive<T> implements Flow.Publisher<T>
    {
        final ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher<? extends T> reactiveStreams;
        
        public FlowPublisherFromReactive(final ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher<? extends T> reactivePublisher) {
            this.reactiveStreams = reactivePublisher;
        }
        
        @Override
        public void subscribe(final Flow.Subscriber<? super T> flow) {
            this.reactiveStreams.subscribe((flow == null) ? null : new ReactiveToFlowSubscriber<Object>(flow));
        }
    }
}
