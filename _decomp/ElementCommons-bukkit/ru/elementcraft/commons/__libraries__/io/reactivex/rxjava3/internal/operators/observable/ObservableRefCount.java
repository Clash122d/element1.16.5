// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables.ConnectableObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableRefCount<T> extends Observable<T>
{
    final ConnectableObservable<T> source;
    final int n;
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    RefConnection connection;
    
    public ObservableRefCount(final ConnectableObservable<T> source) {
        this(source, 1, 0L, TimeUnit.NANOSECONDS, null);
    }
    
    public ObservableRefCount(final ConnectableObservable<T> source, final int n, final long timeout, final TimeUnit unit, final Scheduler scheduler) {
        this.source = source;
        this.n = n;
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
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
        this.source.subscribe(new RefCountObserver<Object>((Observer<? super Object>)observer, (ObservableRefCount<? super Object>)this, conn));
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
        final ObservableRefCount<?> parent;
        Disposable timer;
        long subscriberCount;
        boolean connected;
        boolean disconnectedEarly;
        
        RefConnection(final ObservableRefCount<?> parent) {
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
    
    static final class RefCountObserver<T> extends AtomicBoolean implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -7419642935409022375L;
        final Observer<? super T> downstream;
        final ObservableRefCount<T> parent;
        final RefConnection connection;
        Disposable upstream;
        
        RefCountObserver(final Observer<? super T> downstream, final ObservableRefCount<T> parent, final RefConnection connection) {
            this.downstream = downstream;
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
        public void dispose() {
            this.upstream.dispose();
            if (this.compareAndSet(false, true)) {
                this.parent.cancel(this.connection);
            }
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
    }
}
