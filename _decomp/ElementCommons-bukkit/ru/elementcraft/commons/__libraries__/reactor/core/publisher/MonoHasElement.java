// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoHasElement<T> extends InternalMonoOperator<T, Boolean> implements Fuseable
{
    MonoHasElement(final Mono<? extends T> source) {
        super(source);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Boolean> actual) {
        return (CoreSubscriber<? super T>)new HasElementSubscriber(actual);
    }
    
    static final class HasElementSubscriber<T> extends Operators.BaseFluxToMonoOperator<T, Boolean>
    {
        boolean done;
        
        HasElementSubscriber(final CoreSubscriber<? super Boolean> actual) {
            super(actual);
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
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            this.done = true;
            Operators.onDiscard(t, this.currentContext());
            this.actual.onNext((Object)true);
            this.actual.onComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.currentContext());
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
