// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoCount<T> extends MonoFromFluxOperator<T, Long> implements Fuseable
{
    MonoCount(final Flux<? extends T> source) {
        super(source);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Long> actual) {
        return (CoreSubscriber<? super T>)new CountSubscriber(actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class CountSubscriber<T> extends Operators.BaseFluxToMonoOperator<T, Long>
    {
        boolean done;
        long counter;
        
        CountSubscriber(final CoreSubscriber<? super Long> actual) {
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
            Operators.onDiscard(t, this.currentContext());
            ++this.counter;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.completePossiblyEmpty();
        }
        
        @Override
        Long accumulatedValue() {
            return this.counter;
        }
    }
}
