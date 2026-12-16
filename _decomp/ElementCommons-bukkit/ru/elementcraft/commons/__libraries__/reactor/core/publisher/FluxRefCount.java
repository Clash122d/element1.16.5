// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class FluxRefCount<T> extends Flux<T> implements Scannable, Fuseable
{
    final ConnectableFlux<? extends T> source;
    final int n;
    @Nullable
    RefCountMonitor<T> connection;
    
    FluxRefCount(final ConnectableFlux<? extends T> source, final int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n > 0 required but it was " + n);
        }
        this.source = Objects.requireNonNull(source, "source");
        this.n = n;
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final RefCountInner<T> inner = new RefCountInner<T>(actual);
        this.source.subscribe(inner);
        boolean connect = false;
        RefCountMonitor<T> conn;
        synchronized (this) {
            conn = this.connection;
            if (conn == null || conn.terminated) {
                conn = new RefCountMonitor<T>((FluxRefCount<? extends T>)this);
                this.connection = conn;
            }
            final long c = conn.subscribers++;
            if (!conn.connected && c + 1L == this.n) {
                connect = true;
                conn.connected = true;
            }
        }
        inner.setRefCountMonitor(conn);
        if (connect) {
            this.source.connect(conn);
        }
    }
    
    void cancel(final RefCountMonitor rc) {
        Disposable dispose = null;
        synchronized (this) {
            if (rc.terminated) {
                return;
            }
            final long c = rc.subscribers - 1L;
            rc.subscribers = c;
            if (c != 0L || !rc.connected) {
                return;
            }
            if (rc == this.connection) {
                dispose = RefCountMonitor.DISCONNECT.getAndSet(rc, Disposables.disposed());
                this.connection = null;
            }
        }
        if (dispose != null) {
            dispose.dispose();
        }
    }
    
    void terminated(final RefCountMonitor rc) {
        synchronized (this) {
            if (!rc.terminated) {
                rc.terminated = true;
                this.connection = null;
            }
        }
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
    
    static final class RefCountMonitor<T> implements Consumer<Disposable>
    {
        final FluxRefCount<? extends T> parent;
        long subscribers;
        boolean terminated;
        boolean connected;
        volatile Disposable disconnect;
        static final AtomicReferenceFieldUpdater<RefCountMonitor, Disposable> DISCONNECT;
        
        RefCountMonitor(final FluxRefCount<? extends T> parent) {
            this.parent = parent;
        }
        
        @Override
        public void accept(final Disposable r) {
            OperatorDisposables.replace(RefCountMonitor.DISCONNECT, this, r);
        }
        
        void innerCancelled() {
            this.parent.cancel(this);
        }
        
        void upstreamFinished() {
            this.parent.terminated(this);
        }
        
        static {
            DISCONNECT = AtomicReferenceFieldUpdater.newUpdater(RefCountMonitor.class, Disposable.class, "disconnect");
        }
    }
    
    static final class RefCountInner<T> implements QueueSubscription<T>, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        RefCountMonitor<T> connection;
        Subscription s;
        QueueSubscription<T> qs;
        Throwable error;
        static final int MONITOR_SET_FLAG = 536870912;
        static final int TERMINATED_FLAG = 1073741824;
        static final int CANCELLED_FLAG = Integer.MIN_VALUE;
        volatile int state;
        static final AtomicIntegerFieldUpdater<RefCountInner> STATE;
        
        RefCountInner(final CoreSubscriber<? super T> actual) {
            this.actual = actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.TERMINATED) {
                return isTerminated(this.state);
            }
            if (key == Attr.CANCELLED) {
                return isCancelled(this.state);
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
            }
        }
        
        void setRefCountMonitor(final RefCountMonitor<T> connection) {
            this.connection = connection;
            this.actual.onSubscribe(this);
            while (true) {
                final int previousState = this.state;
                if (isCancelled(previousState)) {
                    return;
                }
                if (isTerminated(previousState)) {
                    connection.upstreamFinished();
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
                        this.connection.upstreamFinished();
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
                        this.connection.upstreamFinished();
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
                this.connection.innerCancelled();
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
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
