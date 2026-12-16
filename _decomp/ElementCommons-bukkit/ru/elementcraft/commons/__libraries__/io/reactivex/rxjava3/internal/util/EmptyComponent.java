// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;

public enum EmptyComponent implements FlowableSubscriber<Object>, Observer<Object>, MaybeObserver<Object>, SingleObserver<Object>, CompletableObserver, Subscription, Disposable
{
    INSTANCE;
    
    public static <T> Subscriber<T> asSubscriber() {
        return (Subscriber<T>)EmptyComponent.INSTANCE;
    }
    
    public static <T> Observer<T> asObserver() {
        return (Observer<T>)EmptyComponent.INSTANCE;
    }
    
    @Override
    public void dispose() {
    }
    
    @Override
    public boolean isDisposed() {
        return true;
    }
    
    @Override
    public void request(final long n) {
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        d.dispose();
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        s.cancel();
    }
    
    @Override
    public void onNext(final Object t) {
    }
    
    @Override
    public void onError(final Throwable t) {
        RxJavaPlugins.onError(t);
    }
    
    @Override
    public void onComplete() {
    }
    
    @Override
    public void onSuccess(final Object value) {
    }
}
