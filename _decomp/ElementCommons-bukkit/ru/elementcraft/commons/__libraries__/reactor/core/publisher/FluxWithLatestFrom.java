// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxWithLatestFrom<T, U, R> extends InternalFluxOperator<T, R>
{
    final Publisher<? extends U> other;
    final BiFunction<? super T, ? super U, ? extends R> combiner;
    
    FluxWithLatestFrom(final Flux<? extends T> source, final Publisher<? extends U> other, final BiFunction<? super T, ? super U, ? extends R> combiner) {
        super(source);
        this.other = (Publisher<? extends U>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)other, "other"));
        this.combiner = Objects.requireNonNull(combiner, "combiner");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final CoreSubscriber<R> serial = Operators.serialize(actual);
        final WithLatestFromSubscriber<T, U, R> main = new WithLatestFromSubscriber<T, U, R>(serial, this.combiner);
        final WithLatestFromOtherSubscriber<U> secondary = new WithLatestFromOtherSubscriber<U>(main);
        this.other.subscribe(secondary);
        return main;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class WithLatestFromSubscriber<T, U, R> implements InnerOperator<T, R>
    {
        final CoreSubscriber<? super R> actual;
        final BiFunction<? super T, ? super U, ? extends R> combiner;
        volatile Subscription main;
        static final AtomicReferenceFieldUpdater<WithLatestFromSubscriber, Subscription> MAIN;
        volatile Subscription other;
        static final AtomicReferenceFieldUpdater<WithLatestFromSubscriber, Subscription> OTHER;
        volatile U otherValue;
        
        WithLatestFromSubscriber(final CoreSubscriber<? super R> actual, final BiFunction<? super T, ? super U, ? extends R> combiner) {
            this.actual = actual;
            this.combiner = combiner;
        }
        
        void setOther(final Subscription s) {
            if (!WithLatestFromSubscriber.OTHER.compareAndSet(this, null, s)) {
                s.cancel();
                if (this.other != Operators.cancelledSubscription()) {
                    Operators.reportSubscriptionSet();
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.main == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.PARENT) {
                return this.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.other));
        }
        
        @Override
        public void request(final long n) {
            this.main.request(n);
        }
        
        void cancelMain() {
            Subscription s = this.main;
            if (s != Operators.cancelledSubscription()) {
                s = WithLatestFromSubscriber.MAIN.getAndSet(this, Operators.cancelledSubscription());
                if (s != null && s != Operators.cancelledSubscription()) {
                    s.cancel();
                }
            }
        }
        
        void cancelOther() {
            Subscription s = this.other;
            if (s != Operators.cancelledSubscription()) {
                s = WithLatestFromSubscriber.OTHER.getAndSet(this, Operators.cancelledSubscription());
                if (s != null && s != Operators.cancelledSubscription()) {
                    s.cancel();
                }
            }
        }
        
        @Override
        public void cancel() {
            this.cancelMain();
            this.cancelOther();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (!WithLatestFromSubscriber.MAIN.compareAndSet(this, null, s)) {
                s.cancel();
                if (this.main != Operators.cancelledSubscription()) {
                    Operators.reportSubscriptionSet();
                }
            }
            else {
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final U u = this.otherValue;
            if (u != null) {
                R r;
                try {
                    r = Objects.requireNonNull((R)this.combiner.apply((Object)t, (Object)u), "The combiner returned a null value");
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this, e, t, this.actual.currentContext()));
                    return;
                }
                this.actual.onNext(r);
            }
            else {
                this.main.request(1L);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.main == null && WithLatestFromSubscriber.MAIN.compareAndSet(this, null, Operators.cancelledSubscription())) {
                this.cancelOther();
                Operators.error(this.actual, t);
                return;
            }
            this.cancelOther();
            this.otherValue = null;
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.cancelOther();
            this.otherValue = null;
            this.actual.onComplete();
        }
        
        void otherError(final Throwable t) {
            if (this.main == null && WithLatestFromSubscriber.MAIN.compareAndSet(this, null, Operators.cancelledSubscription())) {
                this.cancelMain();
                Operators.error(this.actual, t);
                return;
            }
            this.cancelMain();
            this.otherValue = null;
            this.actual.onError(t);
        }
        
        void otherComplete() {
            if (this.otherValue == null) {
                if (this.main == null && WithLatestFromSubscriber.MAIN.compareAndSet(this, null, Operators.cancelledSubscription())) {
                    this.cancelMain();
                    Operators.complete(this.actual);
                    return;
                }
                this.cancelMain();
                this.actual.onComplete();
            }
        }
        
        static {
            MAIN = AtomicReferenceFieldUpdater.newUpdater(WithLatestFromSubscriber.class, Subscription.class, "main");
            OTHER = AtomicReferenceFieldUpdater.newUpdater(WithLatestFromSubscriber.class, Subscription.class, "other");
        }
    }
    
    static final class WithLatestFromOtherSubscriber<U> implements InnerConsumer<U>
    {
        final WithLatestFromSubscriber<?, U, ?> main;
        
        WithLatestFromOtherSubscriber(final WithLatestFromSubscriber<?, U, ?> main) {
            this.main = main;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.main.setOther(s);
            s.request(Long.MAX_VALUE);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ACTUAL) {
                return this.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public Context currentContext() {
            return this.main.currentContext();
        }
        
        @Override
        public void onNext(final U t) {
            this.main.otherValue = t;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.main.otherError(t);
        }
        
        @Override
        public void onComplete() {
            this.main.otherComplete();
        }
    }
}
