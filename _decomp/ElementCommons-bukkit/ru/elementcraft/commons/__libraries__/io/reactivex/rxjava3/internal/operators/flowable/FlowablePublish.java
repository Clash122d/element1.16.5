// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables.ConnectableFlowable;

public final class FlowablePublish<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>
{
    final Publisher<T> source;
    final int bufferSize;
    final AtomicReference<PublishConnection<T>> current;
    
    public FlowablePublish(final Publisher<T> source, final int bufferSize) {
        this.source = source;
        this.bufferSize = bufferSize;
        this.current = new AtomicReference<PublishConnection<T>>();
    }
    
    @Override
    public Publisher<T> source() {
        return this.source;
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> connection) {
        boolean doConnect = false;
        PublishConnection<T> conn;
        while (true) {
            conn = this.current.get();
            if (conn != null && !conn.isDisposed()) {
                break;
            }
            final PublishConnection<T> fresh = new PublishConnection<T>(this.current, this.bufferSize);
            if (!this.current.compareAndSet(conn, fresh)) {
                continue;
            }
            conn = fresh;
            break;
        }
        doConnect = (!conn.connect.get() && conn.connect.compareAndSet(false, true));
        try {
            connection.accept(conn);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            throw ExceptionHelper.wrapOrThrow(ex);
        }
        if (doConnect) {
            this.source.subscribe(conn);
        }
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        PublishConnection<T> conn;
        while (true) {
            conn = this.current.get();
            if (conn != null) {
                break;
            }
            final PublishConnection<T> fresh = new PublishConnection<T>(this.current, this.bufferSize);
            if (!this.current.compareAndSet(conn, fresh)) {
                continue;
            }
            conn = fresh;
            break;
        }
        final InnerSubscription<T> inner = new InnerSubscription<T>(s, conn);
        s.onSubscribe(inner);
        if (conn.add(inner)) {
            if (inner.isCancelled()) {
                conn.remove(inner);
            }
            else {
                conn.drain();
            }
            return;
        }
        final Throwable ex = conn.error;
        if (ex != null) {
            inner.downstream.onError(ex);
        }
        else {
            inner.downstream.onComplete();
        }
    }
    
    @Override
    public void reset() {
        final PublishConnection<T> conn = this.current.get();
        if (conn != null && conn.isDisposed()) {
            this.current.compareAndSet(conn, null);
        }
    }
    
    static final class PublishConnection<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable
    {
        private static final long serialVersionUID = -1672047311619175801L;
        final AtomicReference<PublishConnection<T>> current;
        final AtomicReference<Subscription> upstream;
        final AtomicBoolean connect;
        final AtomicReference<InnerSubscription<T>[]> subscribers;
        final int bufferSize;
        volatile SimpleQueue<T> queue;
        int sourceMode;
        volatile boolean done;
        Throwable error;
        int consumed;
        static final InnerSubscription[] EMPTY;
        static final InnerSubscription[] TERMINATED;
        
        PublishConnection(final AtomicReference<PublishConnection<T>> current, final int bufferSize) {
            this.current = current;
            this.upstream = new AtomicReference<Subscription>();
            this.connect = new AtomicBoolean();
            this.bufferSize = bufferSize;
            this.subscribers = new AtomicReference<InnerSubscription<T>[]>(PublishConnection.EMPTY);
        }
        
        @Override
        public void dispose() {
            this.subscribers.getAndSet(PublishConnection.TERMINATED);
            this.current.compareAndSet(this, null);
            SubscriptionHelper.cancel(this.upstream);
        }
        
        @Override
        public boolean isDisposed() {
            return this.subscribers.get() == PublishConnection.TERMINATED;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this.upstream, s)) {
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                    final int m = qs.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qs;
                        s.request(this.bufferSize);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue<T>(this.bufferSize);
                s.request(this.bufferSize);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 0 && !this.queue.offer(t)) {
                this.onError(new QueueOverflowException());
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
            }
            else {
                this.error = t;
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            SimpleQueue<T> queue = this.queue;
            int consumed = this.consumed;
            final int limit = this.bufferSize - (this.bufferSize >> 2);
            final boolean async = this.sourceMode != 1;
        Label_0048:
            while (true) {
                if (queue != null) {
                    long minDemand = Long.MAX_VALUE;
                    boolean hasDemand = false;
                    final InnerSubscription[] array;
                    final InnerSubscription<T>[] consumers = array = this.subscribers.get();
                    for (final InnerSubscription<T> inner : array) {
                        final long request = inner.get();
                        if (request != Long.MIN_VALUE) {
                            hasDemand = true;
                            minDemand = Math.min(request - inner.emitted, minDemand);
                        }
                    }
                    if (!hasDemand) {
                        minDemand = 0L;
                    }
                    while (minDemand != 0L) {
                        final boolean d = this.done;
                        T v;
                        try {
                            v = queue.poll();
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            this.upstream.get().cancel();
                            queue.clear();
                            this.done = true;
                            this.signalError(ex);
                            return;
                        }
                        final boolean empty = v == null;
                        if (this.checkTerminated(d, empty)) {
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        for (final InnerSubscription<T> inner2 : consumers) {
                            if (!inner2.isCancelled()) {
                                inner2.downstream.onNext(v);
                                final InnerSubscription<T> innerSubscription = inner2;
                                ++innerSubscription.emitted;
                            }
                        }
                        if (async && ++consumed == limit) {
                            consumed = 0;
                            this.upstream.get().request(limit);
                        }
                        --minDemand;
                        if (consumers != this.subscribers.get()) {
                            continue Label_0048;
                        }
                    }
                    if (this.checkTerminated(this.done, queue.isEmpty())) {
                        return;
                    }
                }
                this.consumed = consumed;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
                if (queue != null) {
                    continue;
                }
                queue = this.queue;
            }
        }
        
        boolean checkTerminated(final boolean isDone, final boolean isEmpty) {
            if (isDone && isEmpty) {
                final Throwable ex = this.error;
                if (ex != null) {
                    this.signalError(ex);
                }
                else {
                    for (final InnerSubscription<T> inner : this.subscribers.getAndSet(PublishConnection.TERMINATED)) {
                        if (!inner.isCancelled()) {
                            inner.downstream.onComplete();
                        }
                    }
                }
                return true;
            }
            return false;
        }
        
        void signalError(final Throwable ex) {
            for (final InnerSubscription<T> inner : this.subscribers.getAndSet(PublishConnection.TERMINATED)) {
                if (!inner.isCancelled()) {
                    inner.downstream.onError(ex);
                }
            }
        }
        
        boolean add(final InnerSubscription<T> inner) {
            while (true) {
                final InnerSubscription<T>[] c = this.subscribers.get();
                if (c == PublishConnection.TERMINATED) {
                    return false;
                }
                final int len = c.length;
                final InnerSubscription<T>[] u = new InnerSubscription[len + 1];
                System.arraycopy(c, 0, u, 0, len);
                u[len] = inner;
                if (this.subscribers.compareAndSet(c, u)) {
                    return true;
                }
            }
        }
        
        void remove(final InnerSubscription<T> inner) {
            InnerSubscription<T>[] c;
            InnerSubscription<T>[] u;
            do {
                c = this.subscribers.get();
                final int len = c.length;
                if (len == 0) {
                    break;
                }
                int j = -1;
                for (int i = 0; i < len; ++i) {
                    if (c[i] == inner) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                if (len == 1) {
                    u = PublishConnection.EMPTY;
                }
                else {
                    u = new InnerSubscription[len - 1];
                    System.arraycopy(c, 0, u, 0, j);
                    System.arraycopy(c, j + 1, u, j, len - j - 1);
                }
            } while (!this.subscribers.compareAndSet(c, u));
        }
        
        static {
            EMPTY = new InnerSubscription[0];
            TERMINATED = new InnerSubscription[0];
        }
    }
    
    static final class InnerSubscription<T> extends AtomicLong implements Subscription
    {
        private static final long serialVersionUID = 2845000326761540265L;
        final Subscriber<? super T> downstream;
        final PublishConnection<T> parent;
        long emitted;
        
        InnerSubscription(final Subscriber<? super T> downstream, final PublishConnection<T> parent) {
            this.downstream = downstream;
            this.parent = parent;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.addCancel(this, n);
                this.parent.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                this.parent.drain();
            }
        }
        
        public boolean isCancelled() {
            return this.get() == Long.MIN_VALUE;
        }
    }
}
