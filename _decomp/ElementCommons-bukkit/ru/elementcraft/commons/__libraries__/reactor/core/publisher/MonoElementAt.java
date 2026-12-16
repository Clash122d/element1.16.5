// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoElementAt<T> extends MonoFromFluxOperator<T, T> implements Fuseable
{
    final long index;
    final T defaultValue;
    
    MonoElementAt(final Flux<? extends T> source, final long index) {
        super(source);
        if (index < 0L) {
            throw new IndexOutOfBoundsException("index >= required but it was " + index);
        }
        this.index = index;
        this.defaultValue = null;
    }
    
    MonoElementAt(final Flux<? extends T> source, final long index, final T defaultValue) {
        super(source);
        if (index < 0L) {
            throw new IndexOutOfBoundsException("index >= required but it was " + index);
        }
        this.index = index;
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return (CoreSubscriber<? super T>)new ElementAtSubscriber((CoreSubscriber<? super Object>)actual, this.index, this.defaultValue);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ElementAtSubscriber<T> extends Operators.BaseFluxToMonoOperator<T, T>
    {
        @Nullable
        final T defaultValue;
        long index;
        final long target;
        boolean done;
        
        ElementAtSubscriber(final CoreSubscriber<? super T> actual, final long index, @Nullable final T defaultValue) {
            super(actual);
            this.index = index;
            this.target = index;
            this.defaultValue = defaultValue;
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
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final long i = this.index;
            if (i == 0L) {
                this.done = true;
                this.s.cancel();
                this.actual.onNext((Object)t);
                this.actual.onComplete();
                return;
            }
            this.index = i - 1L;
            Operators.onDiscard(t, this.actual.currentContext());
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final T dv = this.defaultValue;
            if (dv != null) {
                this.completePossiblyEmpty();
            }
            else {
                final long count = this.target - this.index;
                this.actual.onError(Operators.onOperatorError(new IndexOutOfBoundsException("source had " + count + " elements, expected at least " + (this.target + 1L)), this.actual.currentContext()));
            }
        }
        
        @Override
        T accumulatedValue() {
            return this.defaultValue;
        }
    }
}
