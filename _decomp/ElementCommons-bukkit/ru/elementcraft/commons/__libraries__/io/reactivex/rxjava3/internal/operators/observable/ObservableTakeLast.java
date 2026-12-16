// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableTakeLast<T> extends AbstractObservableWithUpstream<T, T>
{
    final int count;
    
    public ObservableTakeLast(final ObservableSource<T> source, final int count) {
        super(source);
        this.count = count;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new TakeLastObserver<Object>((Observer<? super T>)t, this.count));
    }
    
    static final class TakeLastObserver<T> extends ArrayDeque<T> implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 7240042530241604978L;
        final Observer<? super T> downstream;
        final int count;
        Disposable upstream;
        volatile boolean cancelled;
        
        TakeLastObserver(final Observer<? super T> actual, final int count) {
            this.downstream = actual;
            this.count = count;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.count == this.size()) {
                this.poll();
            }
            this.offer(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final Observer<? super T> a = this.downstream;
            while (!this.cancelled) {
                final T v = this.poll();
                if (v == null) {
                    a.onComplete();
                    return;
                }
                a.onNext(v);
            }
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
    }
}
