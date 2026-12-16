// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class SingleFlatMapCompletable<T> extends Completable
{
    final SingleSource<T> source;
    final Function<? super T, ? extends CompletableSource> mapper;
    
    public SingleFlatMapCompletable(final SingleSource<T> source, final Function<? super T, ? extends CompletableSource> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        final FlatMapCompletableObserver<T> parent = new FlatMapCompletableObserver<T>(observer, this.mapper);
        observer.onSubscribe(parent);
        this.source.subscribe(parent);
    }
    
    static final class FlatMapCompletableObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, CompletableObserver, Disposable
    {
        private static final long serialVersionUID = -2177128922851101253L;
        final CompletableObserver downstream;
        final Function<? super T, ? extends CompletableSource> mapper;
        
        FlatMapCompletableObserver(final CompletableObserver actual, final Function<? super T, ? extends CompletableSource> mapper) {
            this.downstream = actual;
            this.mapper = mapper;
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.replace(this, d);
        }
        
        @Override
        public void onSuccess(final T value) {
            CompletableSource cs;
            try {
                cs = Objects.requireNonNull((CompletableSource)this.mapper.apply(value), "The mapper returned a null CompletableSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.onError(ex);
                return;
            }
            if (!this.isDisposed()) {
                cs.subscribe(this);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}
