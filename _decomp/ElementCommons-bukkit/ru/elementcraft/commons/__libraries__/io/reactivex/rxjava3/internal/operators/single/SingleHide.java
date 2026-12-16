// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleHide<T> extends Single<T>
{
    final SingleSource<? extends T> source;
    
    public SingleHide(final SingleSource<? extends T> source) {
        this.source = source;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new HideSingleObserver<Object>(observer));
    }
    
    static final class HideSingleObserver<T> implements SingleObserver<T>, Disposable
    {
        final SingleObserver<? super T> downstream;
        Disposable upstream;
        
        HideSingleObserver(final SingleObserver<? super T> downstream) {
            this.downstream = downstream;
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
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
    }
}
