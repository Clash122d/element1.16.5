// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableOnErrorNext<T> extends AbstractObservableWithUpstream<T, T>
{
    final Function<? super Throwable, ? extends ObservableSource<? extends T>> nextSupplier;
    
    public ObservableOnErrorNext(final ObservableSource<T> source, final Function<? super Throwable, ? extends ObservableSource<? extends T>> nextSupplier) {
        super(source);
        this.nextSupplier = nextSupplier;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        final OnErrorNextObserver<T> parent = new OnErrorNextObserver<T>(t, this.nextSupplier);
        t.onSubscribe(parent.arbiter);
        this.source.subscribe((Observer<? super T>)parent);
    }
    
    static final class OnErrorNextObserver<T> implements Observer<T>
    {
        final Observer<? super T> downstream;
        final Function<? super Throwable, ? extends ObservableSource<? extends T>> nextSupplier;
        final SequentialDisposable arbiter;
        boolean once;
        boolean done;
        
        OnErrorNextObserver(final Observer<? super T> actual, final Function<? super Throwable, ? extends ObservableSource<? extends T>> nextSupplier) {
            this.downstream = actual;
            this.nextSupplier = nextSupplier;
            this.arbiter = new SequentialDisposable();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.arbiter.replace(d);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.once) {
                if (this.done) {
                    RxJavaPlugins.onError(t);
                    return;
                }
                this.downstream.onError(t);
            }
            else {
                this.once = true;
                ObservableSource<? extends T> p;
                try {
                    p = (ObservableSource)this.nextSupplier.apply(t);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.downstream.onError(new CompositeException(new Throwable[] { t, e }));
                    return;
                }
                if (p == null) {
                    final NullPointerException npe = new NullPointerException("Observable is null");
                    npe.initCause(t);
                    this.downstream.onError(npe);
                    return;
                }
                p.subscribe(this);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.once = true;
            this.downstream.onComplete();
        }
    }
}
