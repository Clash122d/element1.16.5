// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableSwitchIfEmpty<T> extends AbstractObservableWithUpstream<T, T>
{
    final ObservableSource<? extends T> other;
    
    public ObservableSwitchIfEmpty(final ObservableSource<T> source, final ObservableSource<? extends T> other) {
        super(source);
        this.other = other;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        final SwitchIfEmptyObserver<T> parent = new SwitchIfEmptyObserver<T>(t, this.other);
        t.onSubscribe(parent.arbiter);
        this.source.subscribe((Observer<? super T>)parent);
    }
    
    static final class SwitchIfEmptyObserver<T> implements Observer<T>
    {
        final Observer<? super T> downstream;
        final ObservableSource<? extends T> other;
        final SequentialDisposable arbiter;
        boolean empty;
        
        SwitchIfEmptyObserver(final Observer<? super T> actual, final ObservableSource<? extends T> other) {
            this.downstream = actual;
            this.other = other;
            this.empty = true;
            this.arbiter = new SequentialDisposable();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.arbiter.update(d);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.empty) {
                this.empty = false;
            }
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.empty) {
                this.empty = false;
                this.other.subscribe(this);
            }
            else {
                this.downstream.onComplete();
            }
        }
    }
}
