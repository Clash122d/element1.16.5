// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.retry.Retry;

final class FluxRetryWhen<T> extends InternalFluxOperator<T, T>
{
    final Retry whenSourceFactory;
    
    FluxRetryWhen(final Flux<? extends T> source, final Retry whenSourceFactory) {
        super(source);
        this.whenSourceFactory = Objects.requireNonNull(whenSourceFactory, "whenSourceFactory");
    }
    
    static <T> void subscribe(final CoreSubscriber<? super T> s, final Retry whenSourceFactory, final CorePublisher<? extends T> source) {
        final CorePublisher<? extends T> wrapped = Operators.toFluxOrMono(source);
        final RetryWhenOtherSubscriber other = new RetryWhenOtherSubscriber();
        final CoreSubscriber<T> serial = Operators.serialize(s);
        final RetryWhenMainSubscriber<T> main = new RetryWhenMainSubscriber<T>(serial, other.completionSignal, wrapped, whenSourceFactory.retryContext());
        serial.onSubscribe(other.main = main);
        Publisher<?> p;
        try {
            p = Objects.requireNonNull(whenSourceFactory.generateCompanion(other), "The whenSourceFactory returned a null Publisher");
        }
        catch (final Throwable e) {
            s.onError(Operators.onOperatorError(e, s.currentContext()));
            return;
        }
        p = Operators.toFluxOrMono(p);
        p.subscribe(other);
        if (!main.cancelled) {
            wrapped.subscribe((CoreSubscriber<? super T>)main);
        }
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        subscribe((CoreSubscriber<? super Object>)actual, this.whenSourceFactory, (CorePublisher<?>)this.source);
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class RetryWhenMainSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> implements Retry.RetrySignal
    {
        final Operators.DeferredSubscription otherArbiter;
        final Sinks.Many<Retry.RetrySignal> signaller;
        final CorePublisher<? extends T> source;
        long totalFailureIndex;
        long subsequentFailureIndex;
        @Nullable
        Throwable lastFailure;
        final ContextView retryContext;
        Context context;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<RetryWhenMainSubscriber> WIP;
        long produced;
        
        RetryWhenMainSubscriber(final CoreSubscriber<? super T> actual, final Sinks.Many<Retry.RetrySignal> signaller, final CorePublisher<? extends T> source, final ContextView retryContext) {
            super(actual);
            this.totalFailureIndex = 0L;
            this.subsequentFailureIndex = 0L;
            this.lastFailure = null;
            this.signaller = signaller;
            this.source = source;
            this.otherArbiter = new Operators.DeferredSubscription();
            this.context = actual.currentContext();
            this.retryContext = retryContext;
        }
        
        @Override
        public long totalRetries() {
            return this.totalFailureIndex - 1L;
        }
        
        @Override
        public long totalRetriesInARow() {
            return this.subsequentFailureIndex - 1L;
        }
        
        @Override
        public Throwable failure() {
            assert this.lastFailure != null;
            return this.lastFailure;
        }
        
        @Override
        public ContextView retryContextView() {
            return this.retryContext;
        }
        
        @Override
        public Context currentContext() {
            return this.context;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])new Scannable[] { Scannable.from(this.signaller), this.otherArbiter });
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.otherArbiter.cancel();
                super.cancel();
            }
        }
        
        void swap(final Subscription w) {
            this.otherArbiter.set(w);
        }
        
        @Override
        public void onNext(final T t) {
            this.subsequentFailureIndex = 0L;
            this.actual.onNext((Object)t);
            ++this.produced;
        }
        
        @Override
        public void onError(final Throwable t) {
            ++this.totalFailureIndex;
            ++this.subsequentFailureIndex;
            this.lastFailure = t;
            final long p = this.produced;
            if (p != 0L) {
                this.produced = 0L;
                this.produced(p);
            }
            this.signaller.emitNext(this, Sinks.EmitFailureHandler.FAIL_FAST);
            this.otherArbiter.request(1L);
        }
        
        @Override
        public void onComplete() {
            this.lastFailure = null;
            this.otherArbiter.cancel();
            this.actual.onComplete();
        }
        
        void resubscribe(final Object trigger) {
            if (RetryWhenMainSubscriber.WIP.getAndIncrement(this) == 0) {
                while (!this.cancelled) {
                    if (trigger instanceof ContextView) {
                        this.context = this.context.putAll((ContextView)trigger);
                    }
                    this.source.subscribe(this);
                    if (RetryWhenMainSubscriber.WIP.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }
        
        void whenError(final Throwable e) {
            super.cancel();
            this.actual.onError(e);
        }
        
        void whenComplete() {
            super.cancel();
            this.actual.onComplete();
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(RetryWhenMainSubscriber.class, "wip");
        }
    }
    
    static final class RetryWhenOtherSubscriber extends Flux<Retry.RetrySignal> implements InnerConsumer<Object>, OptimizableOperator<Retry.RetrySignal, Retry.RetrySignal>
    {
        RetryWhenMainSubscriber<?> main;
        final Sinks.Many<Retry.RetrySignal> completionSignal;
        
        RetryWhenOtherSubscriber() {
            this.completionSignal = Sinks.many().multicast().onBackpressureBuffer();
        }
        
        @Override
        public Context currentContext() {
            return this.main.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.main.otherArbiter;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (key == InternalProducerAttr.INSTANCE) {
                return true;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.main.swap(s);
        }
        
        @Override
        public void onNext(final Object t) {
            this.main.resubscribe(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.main.whenError(t);
        }
        
        @Override
        public void onComplete() {
            this.main.whenComplete();
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super Retry.RetrySignal> actual) {
            this.completionSignal.asFlux().subscribe(actual);
        }
        
        @Override
        public CoreSubscriber<? super Retry.RetrySignal> subscribeOrReturn(final CoreSubscriber<? super Retry.RetrySignal> actual) {
            return actual;
        }
        
        @Override
        public CorePublisher<Retry.RetrySignal> source() {
            return this.completionSignal.asFlux();
        }
        
        @Override
        public OptimizableOperator<?, ? extends Retry.RetrySignal> nextOptimizableSource() {
            return null;
        }
    }
}
