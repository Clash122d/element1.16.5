// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleDoOnTerminate<T> extends Single<T>
{
    final SingleSource<T> source;
    final Action onTerminate;
    
    public SingleDoOnTerminate(final SingleSource<T> source, final Action onTerminate) {
        this.source = source;
        this.onTerminate = onTerminate;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new DoOnTerminate(observer));
    }
    
    final class DoOnTerminate implements SingleObserver<T>
    {
        final SingleObserver<? super T> downstream;
        
        DoOnTerminate(final SingleObserver<? super T> observer) {
            this.downstream = observer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.downstream.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            try {
                SingleDoOnTerminate.this.onTerminate.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(Throwable e) {
            try {
                SingleDoOnTerminate.this.onTerminate.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                e = new CompositeException(new Throwable[] { e, ex });
            }
            this.downstream.onError(e);
        }
    }
}
