// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoTakeLastOne<T> extends MonoFromFluxOperator<T, T> implements Fuseable
{
    final T defaultValue;
    
    MonoTakeLastOne(final Flux<? extends T> source) {
        super(source);
        this.defaultValue = null;
    }
    
    MonoTakeLastOne(final Flux<? extends T> source, final T defaultValue) {
        super(source);
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return (CoreSubscriber<? super T>)new TakeLastOneSubscriber((CoreSubscriber<? super Object>)actual, this.defaultValue, true);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class TakeLastOneSubscriber<T> extends Operators.BaseFluxToMonoOperator<T, T>
    {
        static final Object CANCELLED;
        final boolean mustEmit;
        T value;
        boolean done;
        
        TakeLastOneSubscriber(final CoreSubscriber<? super T> actual, @Nullable final T defaultValue, final boolean mustEmit) {
            super(actual);
            this.value = defaultValue;
            this.mustEmit = mustEmit;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done && this.value == null;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.value == TakeLastOneSubscriber.CANCELLED;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final T t) {
            T old = this.value;
            if (old == TakeLastOneSubscriber.CANCELLED) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            synchronized (this) {
                old = this.value;
                if (old != TakeLastOneSubscriber.CANCELLED) {
                    this.value = t;
                }
            }
            if (old == TakeLastOneSubscriber.CANCELLED) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            Operators.onDiscard(old, this.actual.currentContext());
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final T v;
            synchronized (this) {
                v = this.value;
                this.value = null;
            }
            if (v == TakeLastOneSubscriber.CANCELLED) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            if (v != null) {
                Operators.onDiscard(v, this.actual.currentContext());
            }
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final T v = this.value;
            if (v == TakeLastOneSubscriber.CANCELLED) {
                return;
            }
            if (v == null) {
                if (this.mustEmit) {
                    this.actual.onError(Operators.onOperatorError(new NoSuchElementException("Flux#last() didn't observe any onNext signal"), this.actual.currentContext()));
                }
                else {
                    this.actual.onComplete();
                }
                return;
            }
            this.completePossiblyEmpty();
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            final T v;
            synchronized (this) {
                v = this.value;
                this.value = (T)TakeLastOneSubscriber.CANCELLED;
            }
            if (v != null) {
                Operators.onDiscard(v, this.actual.currentContext());
            }
        }
        
        @Override
        T accumulatedValue() {
            final T v;
            synchronized (this) {
                v = this.value;
                this.value = null;
            }
            if (v == TakeLastOneSubscriber.CANCELLED) {
                return null;
            }
            return v;
        }
        
        static {
            CANCELLED = new Object();
        }
    }
}
