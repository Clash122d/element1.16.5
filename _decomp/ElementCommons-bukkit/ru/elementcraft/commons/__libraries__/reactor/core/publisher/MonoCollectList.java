// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.List;

final class MonoCollectList<T> extends MonoFromFluxOperator<T, List<T>> implements Fuseable
{
    MonoCollectList(final Flux<? extends T> source) {
        super(source);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super List<T>> actual) {
        return (CoreSubscriber<? super T>)new MonoCollectListSubscriber((CoreSubscriber<? super List<Object>>)actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MonoCollectListSubscriber<T> extends Operators.BaseFluxToMonoOperator<T, List<T>>
    {
        List<T> list;
        boolean done;
        
        MonoCollectListSubscriber(final CoreSubscriber<? super List<T>> actual) {
            super(actual);
            this.list = new ArrayList<T>();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return !this.done && this.list == null;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            synchronized (this) {
                final List<T> l = this.list;
                if (l != null) {
                    l.add(t);
                    return;
                }
            }
            Operators.onDiscard(t, this.actual.currentContext());
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final List<T> l;
            synchronized (this) {
                l = this.list;
                this.list = null;
            }
            if (l == null) {
                return;
            }
            Operators.onDiscardMultiple(l, this.actual.currentContext());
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
        public void cancel() {
            this.s.cancel();
            final List<T> l;
            synchronized (this) {
                l = this.list;
                this.list = null;
            }
            if (l != null) {
                Operators.onDiscardMultiple(l, this.actual.currentContext());
            }
        }
        
        @Override
        List<T> accumulatedValue() {
            final List<T> l;
            synchronized (this) {
                l = this.list;
                this.list = null;
            }
            return l;
        }
    }
}
