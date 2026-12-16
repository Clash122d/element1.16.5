// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleDoOnSuccess<T> extends Single<T>
{
    final SingleSource<T> source;
    final Consumer<? super T> onSuccess;
    
    public SingleDoOnSuccess(final SingleSource<T> source, final Consumer<? super T> onSuccess) {
        this.source = source;
        this.onSuccess = onSuccess;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new DoOnSuccess(observer));
    }
    
    final class DoOnSuccess implements SingleObserver<T>
    {
        final SingleObserver<? super T> downstream;
        
        DoOnSuccess(final SingleObserver<? super T> observer) {
            this.downstream = observer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.downstream.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            try {
                SingleDoOnSuccess.this.onSuccess.accept(value);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
    }
}
