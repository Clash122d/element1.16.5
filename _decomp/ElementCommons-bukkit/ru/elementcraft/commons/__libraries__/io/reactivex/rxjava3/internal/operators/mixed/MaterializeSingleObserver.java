// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;

public final class MaterializeSingleObserver<T> implements SingleObserver<T>, MaybeObserver<T>, CompletableObserver, Disposable
{
    final SingleObserver<? super Notification<T>> downstream;
    Disposable upstream;
    
    public MaterializeSingleObserver(final SingleObserver<? super Notification<T>> downstream) {
        this.downstream = downstream;
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (DisposableHelper.validate(this.upstream, d)) {
            this.upstream = d;
            this.downstream.onSubscribe(this);
        }
    }
    
    @Override
    public void onComplete() {
        this.downstream.onSuccess((Object)Notification.createOnComplete());
    }
    
    @Override
    public void onSuccess(final T t) {
        this.downstream.onSuccess(Notification.createOnNext(t));
    }
    
    @Override
    public void onError(final Throwable e) {
        this.downstream.onSuccess((Object)Notification.createOnError(e));
    }
    
    @Override
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }
    
    @Override
    public void dispose() {
        this.upstream.dispose();
    }
}
