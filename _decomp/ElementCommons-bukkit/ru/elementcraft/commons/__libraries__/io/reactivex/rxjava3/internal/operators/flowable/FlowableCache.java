// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;

public final class FlowableCache<T> extends AbstractFlowableWithUpstream<T, T> implements FlowableSubscriber<T>
{
    final AtomicBoolean once;
    final int capacityHint;
    final AtomicReference<CacheSubscription<T>[]> subscribers;
    static final CacheSubscription[] EMPTY;
    static final CacheSubscription[] TERMINATED;
    volatile long size;
    final Node<T> head;
    Node<T> tail;
    int tailOffset;
    Throwable error;
    volatile boolean done;
    
    public FlowableCache(final Flowable<T> source, final int capacityHint) {
        super(source);
        this.capacityHint = capacityHint;
        this.once = new AtomicBoolean();
        final Node<T> n = new Node<T>(capacityHint);
        this.head = n;
        this.tail = n;
        this.subscribers = new AtomicReference<CacheSubscription<T>[]>(FlowableCache.EMPTY);
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> t) {
        final CacheSubscription<T> consumer = new CacheSubscription<T>(t, this);
        t.onSubscribe(consumer);
        this.add(consumer);
        if (!this.once.get() && this.once.compareAndSet(false, true)) {
            this.source.subscribe((FlowableSubscriber<? super T>)this);
        }
        else {
            this.replay(consumer);
        }
    }
    
    boolean isConnected() {
        return this.once.get();
    }
    
    boolean hasSubscribers() {
        return this.subscribers.get().length != 0;
    }
    
    long cachedEventCount() {
        return this.size;
    }
    
    void add(final CacheSubscription<T> consumer) {
        while (true) {
            final CacheSubscription<T>[] current = this.subscribers.get();
            if (current == FlowableCache.TERMINATED) {
                return;
            }
            final int n = current.length;
            final CacheSubscription<T>[] next = new CacheSubscription[n + 1];
            System.arraycopy(current, 0, next, 0, n);
            next[n] = consumer;
            if (this.subscribers.compareAndSet(current, next)) {
                return;
            }
        }
    }
    
    void remove(final CacheSubscription<T> consumer) {
        while (true) {
            final CacheSubscription<T>[] current = this.subscribers.get();
            final int n = current.length;
            if (n == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < n; ++i) {
                if (current[i] == consumer) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            CacheSubscription<T>[] next;
            if (n == 1) {
                next = FlowableCache.EMPTY;
            }
            else {
                next = new CacheSubscription[n - 1];
                System.arraycopy(current, 0, next, 0, j);
                System.arraycopy(current, j + 1, next, j, n - j - 1);
            }
            if (this.subscribers.compareAndSet(current, next)) {
                return;
            }
        }
    }
    
    void replay(final CacheSubscription<T> consumer) {
        if (consumer.getAndIncrement() != 0) {
            return;
        }
        int missed = 1;
        long index = consumer.index;
        int offset = consumer.offset;
        Node<T> node = consumer.node;
        final AtomicLong requested = consumer.requested;
        final Subscriber<? super T> downstream = consumer.downstream;
        final int capacity = this.capacityHint;
        while (true) {
            final boolean sourceDone = this.done;
            final boolean empty = this.size == index;
            if (sourceDone && empty) {
                consumer.node = null;
                final Throwable ex = this.error;
                if (ex != null) {
                    downstream.onError(ex);
                }
                else {
                    downstream.onComplete();
                }
                return;
            }
            if (!empty) {
                final long consumerRequested = requested.get();
                if (consumerRequested == Long.MIN_VALUE) {
                    consumer.node = null;
                    return;
                }
                if (consumerRequested != index) {
                    if (offset == capacity) {
                        node = node.next;
                        offset = 0;
                    }
                    downstream.onNext(node.values[offset]);
                    ++offset;
                    ++index;
                    continue;
                }
            }
            consumer.index = index;
            consumer.offset = offset;
            consumer.node = node;
            missed = consumer.addAndGet(-missed);
            if (missed == 0) {
                return;
            }
        }
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        s.request(Long.MAX_VALUE);
    }
    
    @Override
    public void onNext(final T t) {
        final int tailOffset = this.tailOffset;
        if (tailOffset == this.capacityHint) {
            final Node<T> n = new Node<T>(tailOffset);
            n.values[0] = t;
            this.tailOffset = 1;
            this.tail.next = n;
            this.tail = n;
        }
        else {
            this.tail.values[tailOffset] = t;
            this.tailOffset = tailOffset + 1;
        }
        ++this.size;
        for (final CacheSubscription<T> consumer : this.subscribers.get()) {
            this.replay(consumer);
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.done) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.error = t;
        this.done = true;
        for (final CacheSubscription<T> consumer : this.subscribers.getAndSet(FlowableCache.TERMINATED)) {
            this.replay(consumer);
        }
    }
    
    @Override
    public void onComplete() {
        this.done = true;
        for (final CacheSubscription<T> consumer : this.subscribers.getAndSet(FlowableCache.TERMINATED)) {
            this.replay(consumer);
        }
    }
    
    static {
        EMPTY = new CacheSubscription[0];
        TERMINATED = new CacheSubscription[0];
    }
    
    static final class CacheSubscription<T> extends AtomicInteger implements Subscription
    {
        private static final long serialVersionUID = 6770240836423125754L;
        final Subscriber<? super T> downstream;
        final FlowableCache<T> parent;
        final AtomicLong requested;
        Node<T> node;
        int offset;
        long index;
        
        CacheSubscription(final Subscriber<? super T> downstream, final FlowableCache<T> parent) {
            this.downstream = downstream;
            this.parent = parent;
            this.node = parent.head;
            this.requested = new AtomicLong();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.addCancel(this.requested, n);
                this.parent.replay(this);
            }
        }
        
        @Override
        public void cancel() {
            if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
            }
        }
    }
    
    static final class Node<T>
    {
        final T[] values;
        volatile Node<T> next;
        
        Node(final int capacityHint) {
            this.values = (T[])new Object[capacityHint];
        }
    }
}
