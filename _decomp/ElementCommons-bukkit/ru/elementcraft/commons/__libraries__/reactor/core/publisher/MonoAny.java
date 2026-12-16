// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoAny<T> extends MonoFromFluxOperator<T, Boolean> implements Fuseable
{
    final Predicate<? super T> predicate;
    
    MonoAny(final Flux<? extends T> source, final Predicate<? super T> predicate) {
        super(source);
        this.predicate = Objects.requireNonNull(predicate, "predicate");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Boolean> actual) {
        return (CoreSubscriber<? super T>)new AnySubscriber(actual, (Predicate<? super Object>)this.predicate);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class AnySubscriber<T> extends Operators.BaseFluxToMonoOperator<T, Boolean>
    {
        final Predicate<? super T> predicate;
        boolean done;
        
        AnySubscriber(final CoreSubscriber<? super Boolean> actual, final Predicate<? super T> predicate) {
            super(actual);
            this.predicate = predicate;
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
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            boolean b;
            try {
                b = this.predicate.test(t);
            }
            catch (final Throwable e) {
                this.done = true;
                this.actual.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                return;
            }
            if (b) {
                this.done = true;
                this.s.cancel();
                this.actual.onNext((Object)true);
                this.actual.onComplete();
            }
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
            this.completePossiblyEmpty();
        }
        
        @Override
        Boolean accumulatedValue() {
            return false;
        }
    }
}
