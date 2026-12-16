// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicFuseableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;

public final class ObservableFilter<T> extends AbstractObservableWithUpstream<T, T>
{
    final Predicate<? super T> predicate;
    
    public ObservableFilter(final ObservableSource<T> source, final Predicate<? super T> predicate) {
        super(source);
        this.predicate = predicate;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe((Observer<? super T>)new FilterObserver((Observer<? super Object>)observer, (Predicate<? super Object>)this.predicate));
    }
    
    static final class FilterObserver<T> extends BasicFuseableObserver<T, T>
    {
        final Predicate<? super T> filter;
        
        FilterObserver(final Observer<? super T> actual, final Predicate<? super T> filter) {
            super(actual);
            this.filter = filter;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 0) {
                boolean b;
                try {
                    b = this.filter.test(t);
                }
                catch (final Throwable e) {
                    this.fail(e);
                    return;
                }
                if (b) {
                    this.downstream.onNext((Object)t);
                }
            }
            else {
                this.downstream.onNext(null);
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            T v;
            do {
                v = (T)this.qd.poll();
            } while (v != null && !this.filter.test(v));
            return v;
        }
    }
}
