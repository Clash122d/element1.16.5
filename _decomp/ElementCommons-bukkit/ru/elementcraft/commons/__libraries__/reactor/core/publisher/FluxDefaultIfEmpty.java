// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;

final class FluxDefaultIfEmpty<T> extends InternalFluxOperator<T, T>
{
    final T value;
    
    FluxDefaultIfEmpty(final Flux<? extends T> source, final T value) {
        super(source);
        this.value = Objects.requireNonNull(value, "value");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return (CoreSubscriber<? super T>)new DefaultIfEmptySubscriber((CoreSubscriber<? super Object>)actual, this.value);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class DefaultIfEmptySubscriber<T> extends Operators.BaseFluxToMonoOperator<T, T>
    {
        boolean done;
        boolean hasValue;
        volatile T fallbackValue;
        static final AtomicReferenceFieldUpdater<DefaultIfEmptySubscriber, Object> FALLBACK_VALUE;
        
        DefaultIfEmptySubscriber(final CoreSubscriber<? super T> actual, final T fallbackValue) {
            super(actual);
            DefaultIfEmptySubscriber.FALLBACK_VALUE.lazySet(this, fallbackValue);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            if (!this.hasRequest) {
                this.hasRequest = true;
                final int state = this.state;
                if (state != 1 && DefaultIfEmptySubscriber.STATE.compareAndSet(this, state, state | 0x1) && state > 1) {
                    final T fallbackValue = this.fallbackValue;
                    if (fallbackValue != null && DefaultIfEmptySubscriber.FALLBACK_VALUE.compareAndSet(this, fallbackValue, null)) {
                        this.actual.onNext((Object)fallbackValue);
                        this.actual.onComplete();
                    }
                    return;
                }
            }
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            super.cancel();
            final T fallbackValue = this.fallbackValue;
            if (fallbackValue != null && DefaultIfEmptySubscriber.FALLBACK_VALUE.compareAndSet(this, fallbackValue, null)) {
                Operators.onDiscard(fallbackValue, this.actual.currentContext());
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.hasValue) {
                this.hasValue = true;
                final T fallbackValue = this.fallbackValue;
                if (fallbackValue != null && DefaultIfEmptySubscriber.FALLBACK_VALUE.compareAndSet(this, fallbackValue, null)) {
                    Operators.onDiscard(fallbackValue, this.actual.currentContext());
                }
            }
            this.actual.onNext((Object)t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            if (!this.hasValue) {
                this.completePossiblyEmpty();
                return;
            }
            this.actual.onComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                return;
            }
            this.done = true;
            if (!this.hasValue) {
                final T fallbackValue = this.fallbackValue;
                if (fallbackValue != null && DefaultIfEmptySubscriber.FALLBACK_VALUE.compareAndSet(this, fallbackValue, null)) {
                    Operators.onDiscard(t, this.actual.currentContext());
                }
            }
            this.actual.onError(t);
        }
        
        @Override
        T accumulatedValue() {
            final T fallbackValue = this.fallbackValue;
            if (fallbackValue != null && DefaultIfEmptySubscriber.FALLBACK_VALUE.compareAndSet(this, fallbackValue, null)) {
                return fallbackValue;
            }
            return null;
        }
        
        static {
            FALLBACK_VALUE = AtomicReferenceFieldUpdater.newUpdater(DefaultIfEmptySubscriber.class, Object.class, "fallbackValue");
        }
    }
}
