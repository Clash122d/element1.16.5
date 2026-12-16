// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableElementAt<T> extends AbstractObservableWithUpstream<T, T>
{
    final long index;
    final T defaultValue;
    final boolean errorOnFewer;
    
    public ObservableElementAt(final ObservableSource<T> source, final long index, final T defaultValue, final boolean errorOnFewer) {
        super(source);
        this.index = index;
        this.defaultValue = defaultValue;
        this.errorOnFewer = errorOnFewer;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new ElementAtObserver<Object>((Observer<? super T>)t, this.index, (Object)this.defaultValue, this.errorOnFewer));
    }
    
    static final class ElementAtObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        final long index;
        final T defaultValue;
        final boolean errorOnFewer;
        Disposable upstream;
        long count;
        boolean done;
        
        ElementAtObserver(final Observer<? super T> actual, final long index, final T defaultValue, final boolean errorOnFewer) {
            this.downstream = actual;
            this.index = index;
            this.defaultValue = defaultValue;
            this.errorOnFewer = errorOnFewer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            final long c = this.count;
            if (c == this.index) {
                this.done = true;
                this.upstream.dispose();
                this.downstream.onNext(t);
                this.downstream.onComplete();
                return;
            }
            this.count = c + 1L;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                final T v = this.defaultValue;
                if (v == null && this.errorOnFewer) {
                    this.downstream.onError(new NoSuchElementException());
                }
                else {
                    if (v != null) {
                        this.downstream.onNext(v);
                    }
                    this.downstream.onComplete();
                }
            }
        }
    }
}
