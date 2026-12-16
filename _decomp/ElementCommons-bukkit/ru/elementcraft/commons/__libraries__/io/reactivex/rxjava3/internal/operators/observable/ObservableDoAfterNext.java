// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicFuseableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class ObservableDoAfterNext<T> extends AbstractObservableWithUpstream<T, T>
{
    final Consumer<? super T> onAfterNext;
    
    public ObservableDoAfterNext(final ObservableSource<T> source, final Consumer<? super T> onAfterNext) {
        super(source);
        this.onAfterNext = onAfterNext;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe((Observer<? super T>)new DoAfterObserver((Observer<? super Object>)observer, (Consumer<? super Object>)this.onAfterNext));
    }
    
    static final class DoAfterObserver<T> extends BasicFuseableObserver<T, T>
    {
        final Consumer<? super T> onAfterNext;
        
        DoAfterObserver(final Observer<? super T> actual, final Consumer<? super T> onAfterNext) {
            super(actual);
            this.onAfterNext = onAfterNext;
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext((Object)t);
            if (this.sourceMode == 0) {
                try {
                    this.onAfterNext.accept(t);
                }
                catch (final Throwable ex) {
                    this.fail(ex);
                }
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final T v = (T)this.qd.poll();
            if (v != null) {
                this.onAfterNext.accept(v);
            }
            return v;
        }
    }
}
