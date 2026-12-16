// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxRepeatWhen<T> extends InternalFluxOperator<T, T>
{
    final Function<? super Flux<Long>, ? extends Publisher<?>> whenSourceFactory;
    
    FluxRepeatWhen(final Flux<? extends T> source, final Function<? super Flux<Long>, ? extends Publisher<?>> whenSourceFactory) {
        super(source);
        this.whenSourceFactory = Objects.requireNonNull(whenSourceFactory, "whenSourceFactory");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final RepeatWhenOtherSubscriber other = new RepeatWhenOtherSubscriber();
        final CoreSubscriber<T> serial = Operators.serialize(actual);
        final RepeatWhenMainSubscriber<T> main = new RepeatWhenMainSubscriber<T>(serial, other.completionSignal, (CorePublisher<? extends T>)this.source);
        serial.onSubscribe(other.main = main);
        Publisher<?> p;
        try {
            p = Objects.requireNonNull((Publisher<?>)this.whenSourceFactory.apply(other), "The whenSourceFactory returned a null Publisher");
        }
        catch (final Throwable e) {
            actual.onError(Operators.onOperatorError(e, actual.currentContext()));
            return null;
        }
        p = Operators.toFluxOrMono(p);
        p.subscribe(other);
        if (!main.cancelled) {
            return (CoreSubscriber<? super T>)main;
        }
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class RepeatWhenMainSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final Operators.DeferredSubscription otherArbiter;
        final Sinks.Many<Long> signaller;
        final CorePublisher<? extends T> source;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<RepeatWhenMainSubscriber> WIP;
        Context context;
        long produced;
        
        RepeatWhenMainSubscriber(final CoreSubscriber<? super T> actual, final Sinks.Many<Long> signaller, final CorePublisher<? extends T> source) {
            super(actual);
            this.signaller = signaller;
            this.source = source;
            this.otherArbiter = new Operators.DeferredSubscription();
            this.context = actual.currentContext();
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
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext((Object)t);
            ++this.produced;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.otherArbiter.cancel();
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            final long p = this.produced;
            if (p != 0L) {
                this.produced = 0L;
                this.produced(p);
            }
            this.signaller.emitNext(p, Sinks.EmitFailureHandler.FAIL_FAST);
            this.otherArbiter.request(1L);
        }
        
        void setWhen(final Subscription w) {
            this.otherArbiter.set(w);
        }
        
        void resubscribe(final Object trigger) {
            if (RepeatWhenMainSubscriber.WIP.getAndIncrement(this) == 0) {
                while (!this.cancelled) {
                    if (trigger instanceof ContextView) {
                        this.context = this.context.putAll((ContextView)trigger);
                    }
                    this.source.subscribe(this);
                    if (RepeatWhenMainSubscriber.WIP.decrementAndGet(this) == 0) {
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
            WIP = AtomicIntegerFieldUpdater.newUpdater(RepeatWhenMainSubscriber.class, "wip");
        }
    }
    
    static final class RepeatWhenOtherSubscriber extends Flux<Long> implements InnerConsumer<Object>, OptimizableOperator<Long, Long>
    {
        RepeatWhenMainSubscriber<?> main;
        final Sinks.Many<Long> completionSignal;
        
        RepeatWhenOtherSubscriber() {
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
            this.main.setWhen(s);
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
        public void subscribe(final CoreSubscriber<? super Long> actual) {
            this.completionSignal.asFlux().subscribe(actual);
        }
        
        @Override
        public CoreSubscriber<? super Long> subscribeOrReturn(final CoreSubscriber<? super Long> actual) {
            return actual;
        }
        
        @Override
        public Flux<Long> source() {
            return this.completionSignal.asFlux();
        }
        
        @Override
        public OptimizableOperator<?, ? extends Long> nextOptimizableSource() {
            return null;
        }
    }
}
