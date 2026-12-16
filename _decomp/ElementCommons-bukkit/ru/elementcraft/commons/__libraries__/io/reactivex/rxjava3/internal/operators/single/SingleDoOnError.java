// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleDoOnError<T> extends Single<T>
{
    final SingleSource<T> source;
    final Consumer<? super Throwable> onError;
    
    public SingleDoOnError(final SingleSource<T> source, final Consumer<? super Throwable> onError) {
        this.source = source;
        this.onError = onError;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new DoOnError(observer));
    }
    
    final class DoOnError implements SingleObserver<T>
    {
        private final SingleObserver<? super T> downstream;
        
        DoOnError(final SingleObserver<? super T> observer) {
            this.downstream = observer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.downstream.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(Throwable e) {
            try {
                SingleDoOnError.this.onError.accept(e);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                e = new CompositeException(new Throwable[] { e, ex });
            }
            this.downstream.onError(e);
        }
    }
}
