// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BooleanSupplier;

final class FluxRepeatPredicate<T> extends InternalFluxOperator<T, T>
{
    final BooleanSupplier predicate;
    
    FluxRepeatPredicate(final Flux<? extends T> source, final BooleanSupplier predicate) {
        super(source);
        this.predicate = Objects.requireNonNull(predicate, "predicate");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final RepeatPredicateSubscriber<T> parent = new RepeatPredicateSubscriber<T>((CorePublisher<? extends T>)this.source, actual, this.predicate);
        actual.onSubscribe(parent);
        if (!parent.isCancelled()) {
            parent.resubscribe();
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
    
    static final class RepeatPredicateSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final CorePublisher<? extends T> source;
        final BooleanSupplier predicate;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<RepeatPredicateSubscriber> WIP;
        long produced;
        
        RepeatPredicateSubscriber(final CorePublisher<? extends T> source, final CoreSubscriber<? super T> actual, final BooleanSupplier predicate) {
            super(actual);
            this.source = source;
            this.predicate = predicate;
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.actual.onNext((Object)t);
        }
        
        @Override
        public void onComplete() {
            boolean b;
            try {
                b = this.predicate.getAsBoolean();
            }
            catch (final Throwable e) {
                this.actual.onError(Operators.onOperatorError(e, this.actual.currentContext()));
                return;
            }
            if (b) {
                this.resubscribe();
            }
            else {
                this.actual.onComplete();
            }
        }
        
        void resubscribe() {
            if (RepeatPredicateSubscriber.WIP.getAndIncrement(this) == 0) {
                while (!this.isCancelled()) {
                    final long c = this.produced;
                    if (c != 0L) {
                        this.produced = 0L;
                        this.produced(c);
                    }
                    this.source.subscribe(this);
                    if (RepeatPredicateSubscriber.WIP.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(RepeatPredicateSubscriber.class, "wip");
        }
    }
}
