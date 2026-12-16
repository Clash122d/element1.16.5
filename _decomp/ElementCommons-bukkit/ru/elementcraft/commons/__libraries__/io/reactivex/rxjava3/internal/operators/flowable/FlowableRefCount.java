// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables.ConnectableFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableRefCount<T> extends Flowable<T>
{
    final ConnectableFlowable<T> source;
    final int n;
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    RefConnection connection;
    
    public FlowableRefCount(final ConnectableFlowable<T> source) {
        this(source, 1, 0L, TimeUnit.NANOSECONDS, null);
    }
    
    public FlowableRefCount(final ConnectableFlowable<T> source, final int n, final long timeout, final TimeUnit unit, final Scheduler scheduler) {
        this.source = source;
        this.n = n;
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        boolean connect = false;
        RefConnection conn;
        synchronized (this) {
            conn = this.connection;
            if (conn == null) {
                conn = new RefConnection(this);
                this.connection = conn;
            }
            final long c = conn.subscriberCount;
            if (c == 0L && conn.timer != null) {
                conn.timer.dispose();
            }
            conn.subscriberCount = c + 1L;
            if (!conn.connected && c + 1L == this.n) {
                connect = true;
                conn.connected = true;
            }
        }
        this.source.subscribe(new RefCountSubscriber<Object>((Subscriber<? super Object>)s, (FlowableRefCount<? super Object>)this, conn));
        if (connect) {
            this.source.connect(conn);
        }
    }
    
    void cancel(final RefConnection rc) {
        final SequentialDisposable sd;
        synchronized (this) {
            if (this.connection == null || this.connection != rc) {
                return;
            }
            final long c = rc.subscriberCount - 1L;
            rc.subscriberCount = c;
            if (c != 0L || !rc.connected) {
                return;
            }
            if (this.timeout == 0L) {
                this.timeout(rc);
                return;
            }
            sd = new SequentialDisposable();
            rc.timer = sd;
        }
        sd.replace(this.scheduler.scheduleDirect(rc, this.timeout, this.unit));
    }
    
    void terminated(final RefConnection rc) {
        synchronized (this) {
            if (this.connection == rc) {
                if (rc.timer != null) {
                    rc.timer.dispose();
                    rc.timer = null;
                }
                final long subscriberCount = rc.subscriberCount - 1L;
                rc.subscriberCount = subscriberCount;
                if (subscriberCount == 0L) {
                    this.connection = null;
                    this.source.reset();
                }
            }
        }
    }
    
    void timeout(final RefConnection rc) {
        synchronized (this) {
            if (rc.subscriberCount == 0L && rc == this.connection) {
                this.connection = null;
                final Disposable connectionObject = rc.get();
                DisposableHelper.dispose(rc);
                if (connectionObject == null) {
                    rc.disconnectedEarly = true;
                }
                else {
                    this.source.reset();
                }
            }
        }
    }
    
    static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable>
    {
        private static final long serialVersionUID = -4552101107598366241L;
        final FlowableRefCount<?> parent;
        Disposable timer;
        long subscriberCount;
        boolean connected;
        boolean disconnectedEarly;
        
        RefConnection(final FlowableRefCount<?> parent) {
            this.parent = parent;
        }
        
        @Override
        public void run() {
            this.parent.timeout(this);
        }
        
        @Override
        public void accept(final Disposable t) {
            DisposableHelper.replace(this, t);
            synchronized (this.parent) {
                if (this.disconnectedEarly) {
                    this.parent.source.reset();
                }
            }
        }
    }
    
    static final class RefCountSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -7419642935409022375L;
        final Subscriber<? super T> downstream;
        final FlowableRefCount<T> parent;
        final RefConnection connection;
        Subscription upstream;
        
        RefCountSubscriber(final Subscriber<? super T> actual, final FlowableRefCount<T> parent, final RefConnection connection) {
            this.downstream = actual;
            this.parent = parent;
            this.connection = connection;
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.compareAndSet(false, true)) {
                this.parent.terminated(this.connection);
                this.downstream.onError(t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.compareAndSet(false, true)) {
                this.parent.terminated(this.connection);
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
            if (this.compareAndSet(false, true)) {
                this.parent.cancel(this.connection);
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
    }
}
