// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleDoOnEvent<T> extends Single<T>
{
    final SingleSource<T> source;
    final BiConsumer<? super T, ? super Throwable> onEvent;
    
    public SingleDoOnEvent(final SingleSource<T> source, final BiConsumer<? super T, ? super Throwable> onEvent) {
        this.source = source;
        this.onEvent = onEvent;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new DoOnEvent(observer));
    }
    
    final class DoOnEvent implements SingleObserver<T>
    {
        private final SingleObserver<? super T> downstream;
        
        DoOnEvent(final SingleObserver<? super T> observer) {
            this.downstream = observer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.downstream.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            try {
                SingleDoOnEvent.this.onEvent.accept((Object)value, (Object)null);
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
                SingleDoOnEvent.this.onEvent.accept(null, e);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                e = new CompositeException(new Throwable[] { e, ex });
            }
            this.downstream.onError(e);
        }
    }
}
