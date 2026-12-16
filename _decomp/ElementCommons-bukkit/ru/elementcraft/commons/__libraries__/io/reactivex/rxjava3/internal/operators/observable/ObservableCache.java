// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public final class ObservableCache<T> extends AbstractObservableWithUpstream<T, T> implements Observer<T>
{
    final AtomicBoolean once;
    final int capacityHint;
    final AtomicReference<CacheDisposable<T>[]> observers;
    static final CacheDisposable[] EMPTY;
    static final CacheDisposable[] TERMINATED;
    volatile long size;
    final Node<T> head;
    Node<T> tail;
    int tailOffset;
    Throwable error;
    volatile boolean done;
    
    public ObservableCache(final Observable<T> source, final int capacityHint) {
        super(source);
        this.capacityHint = capacityHint;
        this.once = new AtomicBoolean();
        final Node<T> n = new Node<T>(capacityHint);
        this.head = n;
        this.tail = n;
        this.observers = new AtomicReference<CacheDisposable<T>[]>(ObservableCache.EMPTY);
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> t) {
        final CacheDisposable<T> consumer = new CacheDisposable<T>(t, this);
        t.onSubscribe(consumer);
        this.add(consumer);
        if (!this.once.get() && this.once.compareAndSet(false, true)) {
            this.source.subscribe((Observer<? super T>)this);
        }
        else {
            this.replay(consumer);
        }
    }
    
    boolean isConnected() {
        return this.once.get();
    }
    
    boolean hasObservers() {
        return this.observers.get().length != 0;
    }
    
    long cachedEventCount() {
        return this.size;
    }
    
    void add(final CacheDisposable<T> consumer) {
        while (true) {
            final CacheDisposable<T>[] current = this.observers.get();
            if (current == ObservableCache.TERMINATED) {
                return;
            }
            final int n = current.length;
            final CacheDisposable<T>[] next = new CacheDisposable[n + 1];
            System.arraycopy(current, 0, next, 0, n);
            next[n] = consumer;
            if (this.observers.compareAndSet(current, next)) {
                return;
            }
        }
    }
    
    void remove(final CacheDisposable<T> consumer) {
        while (true) {
            final CacheDisposable<T>[] current = this.observers.get();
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
            CacheDisposable<T>[] next;
            if (n == 1) {
                next = ObservableCache.EMPTY;
            }
            else {
                next = new CacheDisposable[n - 1];
                System.arraycopy(current, 0, next, 0, j);
                System.arraycopy(current, j + 1, next, j, n - j - 1);
            }
            if (this.observers.compareAndSet(current, next)) {
                return;
            }
        }
    }
    
    void replay(final CacheDisposable<T> consumer) {
        if (consumer.getAndIncrement() != 0) {
            return;
        }
        int missed = 1;
        long index = consumer.index;
        int offset = consumer.offset;
        Node<T> node = consumer.node;
        final Observer<? super T> downstream = consumer.downstream;
        final int capacity = this.capacityHint;
        while (!consumer.disposed) {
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
                if (offset == capacity) {
                    node = node.next;
                    offset = 0;
                }
                downstream.onNext(node.values[offset]);
                ++offset;
                ++index;
            }
            else {
                consumer.index = index;
                consumer.offset = offset;
                consumer.node = node;
                missed = consumer.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
                continue;
            }
        }
        consumer.node = null;
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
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
        for (final CacheDisposable<T> consumer : this.observers.get()) {
            this.replay(consumer);
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        this.error = t;
        this.done = true;
        for (final CacheDisposable<T> consumer : this.observers.getAndSet(ObservableCache.TERMINATED)) {
            this.replay(consumer);
        }
    }
    
    @Override
    public void onComplete() {
        this.done = true;
        for (final CacheDisposable<T> consumer : this.observers.getAndSet(ObservableCache.TERMINATED)) {
            this.replay(consumer);
        }
    }
    
    static {
        EMPTY = new CacheDisposable[0];
        TERMINATED = new CacheDisposable[0];
    }
    
    static final class CacheDisposable<T> extends AtomicInteger implements Disposable
    {
        private static final long serialVersionUID = 6770240836423125754L;
        final Observer<? super T> downstream;
        final ObservableCache<T> parent;
        Node<T> node;
        int offset;
        long index;
        volatile boolean disposed;
        
        CacheDisposable(final Observer<? super T> downstream, final ObservableCache<T> parent) {
            this.downstream = downstream;
            this.parent = parent;
            this.node = parent.head;
        }
        
        @Override
        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.parent.remove(this);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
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
