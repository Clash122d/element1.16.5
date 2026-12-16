// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableFlattenIterable<T, R> extends AbstractObservableWithUpstream<T, R>
{
    final Function<? super T, ? extends Iterable<? extends R>> mapper;
    
    public ObservableFlattenIterable(final ObservableSource<T> source, final Function<? super T, ? extends Iterable<? extends R>> mapper) {
        super(source);
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        this.source.subscribe(new FlattenIterableObserver<Object, Object>(observer, this.mapper));
    }
    
    static final class FlattenIterableObserver<T, R> implements Observer<T>, Disposable
    {
        final Observer<? super R> downstream;
        final Function<? super T, ? extends Iterable<? extends R>> mapper;
        Disposable upstream;
        
        FlattenIterableObserver(final Observer<? super R> actual, final Function<? super T, ? extends Iterable<? extends R>> mapper) {
            this.downstream = actual;
            this.mapper = mapper;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T value) {
            if (this.upstream == DisposableHelper.DISPOSED) {
                return;
            }
            Iterator<? extends R> it;
            try {
                it = ((Iterable)this.mapper.apply(value)).iterator();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.dispose();
                this.onError(ex);
                return;
            }
            final Observer<? super R> a = this.downstream;
            while (true) {
                boolean b;
                try {
                    b = it.hasNext();
                }
                catch (final Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    this.upstream.dispose();
                    this.onError(ex2);
                    return;
                }
                if (!b) {
                    break;
                }
                R v;
                try {
                    v = Objects.requireNonNull((R)it.next(), "The iterator returned a null value");
                }
                catch (final Throwable ex3) {
                    Exceptions.throwIfFatal(ex3);
                    this.upstream.dispose();
                    this.onError(ex3);
                    return;
                }
                a.onNext(v);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.upstream == DisposableHelper.DISPOSED) {
                RxJavaPlugins.onError(e);
                return;
            }
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            if (this.upstream == DisposableHelper.DISPOSED) {
                return;
            }
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onComplete();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
    }
}
