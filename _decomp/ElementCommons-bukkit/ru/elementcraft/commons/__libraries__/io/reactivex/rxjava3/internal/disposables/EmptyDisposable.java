// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;

public enum EmptyDisposable implements QueueDisposable<Object>
{
    INSTANCE, 
    NEVER;
    
    @Override
    public void dispose() {
    }
    
    @Override
    public boolean isDisposed() {
        return this == EmptyDisposable.INSTANCE;
    }
    
    public static void complete(final Observer<?> observer) {
        observer.onSubscribe(EmptyDisposable.INSTANCE);
        observer.onComplete();
    }
    
    public static void complete(final MaybeObserver<?> observer) {
        observer.onSubscribe(EmptyDisposable.INSTANCE);
        observer.onComplete();
    }
    
    public static void error(final Throwable e, final Observer<?> observer) {
        observer.onSubscribe(EmptyDisposable.INSTANCE);
        observer.onError(e);
    }
    
    public static void complete(final CompletableObserver observer) {
        observer.onSubscribe(EmptyDisposable.INSTANCE);
        observer.onComplete();
    }
    
    public static void error(final Throwable e, final CompletableObserver observer) {
        observer.onSubscribe(EmptyDisposable.INSTANCE);
        observer.onError(e);
    }
    
    public static void error(final Throwable e, final SingleObserver<?> observer) {
        observer.onSubscribe(EmptyDisposable.INSTANCE);
        observer.onError(e);
    }
    
    public static void error(final Throwable e, final MaybeObserver<?> observer) {
        observer.onSubscribe(EmptyDisposable.INSTANCE);
        observer.onError(e);
    }
    
    @Override
    public boolean offer(final Object value) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Override
    public boolean offer(final Object v1, final Object v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Nullable
    @Override
    public Object poll() {
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public void clear() {
    }
    
    @Override
    public int requestFusion(final int mode) {
        return mode & 0x2;
    }
}
