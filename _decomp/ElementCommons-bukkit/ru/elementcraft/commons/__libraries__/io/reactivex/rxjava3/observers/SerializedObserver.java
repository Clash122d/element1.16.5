// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AppendOnlyLinkedArrayList;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public final class SerializedObserver<T> implements Observer<T>, Disposable
{
    final Observer<? super T> downstream;
    final boolean delayError;
    static final int QUEUE_LINK_SIZE = 4;
    Disposable upstream;
    boolean emitting;
    AppendOnlyLinkedArrayList<Object> queue;
    volatile boolean done;
    
    public SerializedObserver(@NonNull final Observer<? super T> downstream) {
        this(downstream, false);
    }
    
    public SerializedObserver(@NonNull final Observer<? super T> actual, final boolean delayError) {
        this.downstream = actual;
        this.delayError = delayError;
    }
    
    @Override
    public void onSubscribe(@NonNull final Disposable d) {
        if (DisposableHelper.validate(this.upstream, d)) {
            this.upstream = d;
            this.downstream.onSubscribe(this);
        }
    }
    
    @Override
    public void dispose() {
        this.done = true;
        this.upstream.dispose();
    }
    
    @Override
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }
    
    @Override
    public void onNext(@NonNull final T t) {
        if (this.done) {
            return;
        }
        if (t == null) {
            this.upstream.dispose();
            this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            if (this.done) {
                return;
            }
            if (this.emitting) {
                AppendOnlyLinkedArrayList<Object> q = this.queue;
                if (q == null) {
                    q = new AppendOnlyLinkedArrayList<Object>(4);
                    this.queue = q;
                }
                q.add(NotificationLite.next(t));
                return;
            }
            this.emitting = true;
        }
        this.downstream.onNext(t);
        this.emitLoop();
    }
    
    @Override
    public void onError(@NonNull final Throwable t) {
        if (this.done) {
            RxJavaPlugins.onError(t);
            return;
        }
        boolean reportError;
        synchronized (this) {
            if (this.done) {
                reportError = true;
            }
            else {
                if (this.emitting) {
                    this.done = true;
                    AppendOnlyLinkedArrayList<Object> q = this.queue;
                    if (q == null) {
                        q = new AppendOnlyLinkedArrayList<Object>(4);
                        this.queue = q;
                    }
                    final Object err = NotificationLite.error(t);
                    if (this.delayError) {
                        q.add(err);
                    }
                    else {
                        q.setFirst(err);
                    }
                    return;
                }
                this.done = true;
                this.emitting = true;
                reportError = false;
            }
        }
        if (reportError) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.downstream.onError(t);
    }
    
    @Override
    public void onComplete() {
        if (this.done) {
            return;
        }
        synchronized (this) {
            if (this.done) {
                return;
            }
            if (this.emitting) {
                AppendOnlyLinkedArrayList<Object> q = this.queue;
                if (q == null) {
                    q = new AppendOnlyLinkedArrayList<Object>(4);
                    this.queue = q;
                }
                q.add(NotificationLite.complete());
                return;
            }
            this.done = true;
            this.emitting = true;
        }
        this.downstream.onComplete();
    }
    
    void emitLoop() {
        AppendOnlyLinkedArrayList<Object> q;
        do {
            synchronized (this) {
                q = this.queue;
                if (q == null) {
                    this.emitting = false;
                    return;
                }
                this.queue = null;
            }
        } while (!q.accept((Observer<? super Object>)this.downstream));
    }
}
