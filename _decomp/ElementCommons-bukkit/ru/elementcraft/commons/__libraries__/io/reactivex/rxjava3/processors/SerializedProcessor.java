// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AppendOnlyLinkedArrayList;

final class SerializedProcessor<T> extends FlowableProcessor<T>
{
    final FlowableProcessor<T> actual;
    boolean emitting;
    AppendOnlyLinkedArrayList<Object> queue;
    volatile boolean done;
    
    SerializedProcessor(final FlowableProcessor<T> actual) {
        this.actual = actual;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.actual.subscribe(s);
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        boolean cancel;
        if (!this.done) {
            synchronized (this) {
                if (this.done) {
                    cancel = true;
                }
                else {
                    if (this.emitting) {
                        AppendOnlyLinkedArrayList<Object> q = this.queue;
                        if (q == null) {
                            q = new AppendOnlyLinkedArrayList<Object>(4);
                            this.queue = q;
                        }
                        q.add(NotificationLite.subscription(s));
                        return;
                    }
                    this.emitting = true;
                    cancel = false;
                }
            }
        }
        else {
            cancel = true;
        }
        if (cancel) {
            s.cancel();
        }
        else {
            this.actual.onSubscribe(s);
            this.emitLoop();
        }
    }
    
    @Override
    public void onNext(final T t) {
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
                q.add(NotificationLite.next(t));
                return;
            }
            this.emitting = true;
        }
        this.actual.onNext(t);
        this.emitLoop();
    }
    
    @Override
    public void onError(final Throwable t) {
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
                this.done = true;
                if (this.emitting) {
                    AppendOnlyLinkedArrayList<Object> q = this.queue;
                    if (q == null) {
                        q = new AppendOnlyLinkedArrayList<Object>(4);
                        this.queue = q;
                    }
                    q.setFirst(NotificationLite.error(t));
                    return;
                }
                reportError = false;
                this.emitting = true;
            }
        }
        if (reportError) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.actual.onError(t);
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
            this.done = true;
            if (this.emitting) {
                AppendOnlyLinkedArrayList<Object> q = this.queue;
                if (q == null) {
                    q = new AppendOnlyLinkedArrayList<Object>(4);
                    this.queue = q;
                }
                q.add(NotificationLite.complete());
                return;
            }
            this.emitting = true;
        }
        this.actual.onComplete();
    }
    
    void emitLoop() {
        while (true) {
            final AppendOnlyLinkedArrayList<Object> q;
            synchronized (this) {
                q = this.queue;
                if (q == null) {
                    this.emitting = false;
                    return;
                }
                this.queue = null;
            }
            q.accept((Subscriber<? super Object>)this.actual);
        }
    }
    
    @Override
    public boolean hasSubscribers() {
        return this.actual.hasSubscribers();
    }
    
    @Override
    public boolean hasThrowable() {
        return this.actual.hasThrowable();
    }
    
    @Nullable
    @Override
    public Throwable getThrowable() {
        return this.actual.getThrowable();
    }
    
    @Override
    public boolean hasComplete() {
        return this.actual.hasComplete();
    }
}
