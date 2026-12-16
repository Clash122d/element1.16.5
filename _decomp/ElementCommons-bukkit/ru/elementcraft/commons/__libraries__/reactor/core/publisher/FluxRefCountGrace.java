// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class FluxRefCountGrace<T> extends Flux<T> implements Scannable, Fuseable
{
    final ConnectableFlux<T> source;
    final int n;
    final Duration gracePeriod;
    final Scheduler scheduler;
    RefConnection connection;
    
    FluxRefCountGrace(final ConnectableFlux<T> source, final int n, final Duration gracePeriod, final Scheduler scheduler) {
        this.source = source;
        this.n = n;
        this.gracePeriod = gracePeriod;
        this.scheduler = scheduler;
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        return null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final RefCountInner<T> inner = new RefCountInner<T>(actual, this);
        this.source.subscribe(inner);
        boolean connect = false;
        RefConnection conn;
        synchronized (this) {
            conn = this.connection;
            if (conn == null || conn.isTerminated()) {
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
        inner.setRefConnection(conn);
        if (connect) {
            this.source.connect(conn);
        }
    }
    
    void cancel(final RefConnection rc) {
        boolean replaceTimer = false;
        Disposable dispose = null;
        Disposable.Swap sd = null;
        synchronized (this) {
            if (rc.terminated) {
                return;
            }
            final long c = rc.subscriberCount - 1L;
            rc.subscriberCount = c;
            if (c != 0L || !rc.connected) {
                return;
            }
            if (!this.gracePeriod.isZero()) {
                sd = Disposables.swap();
                rc.timer = sd;
                replaceTimer = true;
            }
            else if (rc == this.connection) {
                this.connection = null;
                dispose = RefConnection.SOURCE_DISCONNECTOR.getAndSet(rc, Disposables.disposed());
            }
        }
        if (replaceTimer) {
            sd.replace(this.scheduler.schedule(rc, this.gracePeriod.toNanos(), TimeUnit.NANOSECONDS));
        }
        else if (dispose != null) {
            dispose.dispose();
        }
    }
    
    void terminated(final RefConnection rc) {
        synchronized (this) {
            if (!rc.terminated) {
                rc.terminated = true;
                this.connection = null;
            }
        }
    }
    
    void timeout(final RefConnection rc) {
        Disposable dispose = null;
        synchronized (this) {
            if (rc.subscriberCount == 0L && rc == this.connection) {
                this.connection = null;
                dispose = RefConnection.SOURCE_DISCONNECTOR.getAndSet(rc, Disposables.disposed());
            }
        }
        if (dispose != null) {
            dispose.dispose();
        }
    }
    
    static final class RefConnection implements Runnable, Consumer<Disposable>
    {
        final FluxRefCountGrace<?> parent;
        Disposable timer;
        long subscriberCount;
        boolean connected;
        boolean terminated;
        volatile Disposable sourceDisconnector;
        static final AtomicReferenceFieldUpdater<RefConnection, Disposable> SOURCE_DISCONNECTOR;
        
        RefConnection(final FluxRefCountGrace<?> parent) {
            this.parent = parent;
        }
        
        boolean isTerminated() {
            final Disposable sd = this.sourceDisconnector;
            return this.terminated || (sd != null && sd.isDisposed());
        }
        
        @Override
        public void run() {
            this.parent.timeout(this);
        }
        
        @Override
        public void accept(final Disposable t) {
            OperatorDisposables.replace(RefConnection.SOURCE_DISCONNECTOR, this, t);
        }
        
        static {
            SOURCE_DISCONNECTOR = AtomicReferenceFieldUpdater.newUpdater(RefConnection.class, Disposable.class, "sourceDisconnector");
        }
    }
    
    static final class RefCountInner<T> implements QueueSubscription<T>, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final FluxRefCountGrace<T> parent;
        RefConnection connection;
        Subscription s;
        QueueSubscription<T> qs;
        Throwable error;
        static final int MONITOR_SET_FLAG = 536870912;
        static final int TERMINATED_FLAG = 1073741824;
        static final int CANCELLED_FLAG = Integer.MIN_VALUE;
        volatile int state;
        static final AtomicIntegerFieldUpdater<RefCountInner> STATE;
        
        RefCountInner(final CoreSubscriber<? super T> actual, final FluxRefCountGrace<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        void setRefConnection(final RefConnection connection) {
            this.connection = connection;
            this.actual.onSubscribe(this);
            while (true) {
                final int previousState = this.state;
                if (isCancelled(previousState)) {
                    return;
                }
                if (isTerminated(previousState)) {
                    this.parent.terminated(connection);
                    final Throwable e = this.error;
                    if (e != null) {
                        this.actual.onError(e);
                    }
                    else {
                        this.actual.onComplete();
                    }
                    return;
                }
                if (RefCountInner.STATE.compareAndSet(this, previousState, previousState | 0x20000000)) {
                    return;
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            while (true) {
                final int previousState = this.state;
                if (isTerminated(previousState) || isCancelled(previousState)) {
                    Operators.onErrorDropped(t, this.actual.currentContext());
                    return;
                }
                if (RefCountInner.STATE.compareAndSet(this, previousState, previousState | 0x40000000)) {
                    if (isMonitorSet(previousState)) {
                        this.parent.terminated(this.connection);
                        this.actual.onError(t);
                    }
                }
            }
        }
        
        @Override
        public void onComplete() {
            while (true) {
                final int previousState = this.state;
                if (isTerminated(previousState) || isCancelled(previousState)) {
                    return;
                }
                if (RefCountInner.STATE.compareAndSet(this, previousState, previousState | 0x40000000)) {
                    if (isMonitorSet(previousState)) {
                        this.parent.terminated(this.connection);
                        this.actual.onComplete();
                    }
                }
            }
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            final int previousState = this.state;
            if (isTerminated(previousState) || isCancelled(previousState)) {
                return;
            }
            if (RefCountInner.STATE.compareAndSet(this, previousState, previousState | Integer.MIN_VALUE)) {
                this.parent.cancel(this.connection);
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if (this.s instanceof QueueSubscription) {
                this.qs = (QueueSubscription)this.s;
                return this.qs.requestFusion(requestedMode);
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            return this.qs.poll();
        }
        
        @Override
        public int size() {
            return this.qs.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs.isEmpty();
        }
        
        @Override
        public void clear() {
            this.qs.clear();
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.TERMINATED) {
                return isTerminated(this.state);
            }
            if (key == Attr.CANCELLED) {
                return isCancelled(this.state);
            }
            return super.scanUnsafe(key);
        }
        
        static boolean isTerminated(final int state) {
            return (state & 0x40000000) == 0x40000000;
        }
        
        static boolean isCancelled(final int state) {
            return (state & Integer.MIN_VALUE) == Integer.MIN_VALUE;
        }
        
        static boolean isMonitorSet(final int state) {
            return (state & 0x20000000) == 0x20000000;
        }
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(RefCountInner.class, "state");
        }
    }
}
