// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleDoOnSubscribe<T> extends Single<T>
{
    final SingleSource<T> source;
    final Consumer<? super Disposable> onSubscribe;
    
    public SingleDoOnSubscribe(final SingleSource<T> source, final Consumer<? super Disposable> onSubscribe) {
        this.source = source;
        this.onSubscribe = onSubscribe;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new DoOnSubscribeSingleObserver<Object>(observer, this.onSubscribe));
    }
    
    static final class DoOnSubscribeSingleObserver<T> implements SingleObserver<T>
    {
        final SingleObserver<? super T> downstream;
        final Consumer<? super Disposable> onSubscribe;
        boolean done;
        
        DoOnSubscribeSingleObserver(final SingleObserver<? super T> actual, final Consumer<? super Disposable> onSubscribe) {
            this.downstream = actual;
            this.onSubscribe = onSubscribe;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            try {
                this.onSubscribe.accept(d);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.done = true;
                d.dispose();
                EmptyDisposable.error(ex, this.downstream);
                return;
            }
            this.downstream.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            if (this.done) {
                return;
            }
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.done) {
                RxJavaPlugins.onError(e);
                return;
            }
            this.downstream.onError(e);
        }
    }
}
