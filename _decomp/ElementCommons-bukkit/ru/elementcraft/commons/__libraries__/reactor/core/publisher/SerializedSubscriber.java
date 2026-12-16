// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class SerializedSubscriber<T> implements InnerOperator<T, T>
{
    final CoreSubscriber<? super T> actual;
    boolean drainLoopInProgress;
    boolean concurrentlyAddedContent;
    volatile boolean done;
    volatile boolean cancelled;
    LinkedArrayNode<T> head;
    LinkedArrayNode<T> tail;
    Throwable error;
    Subscription s;
    
    SerializedSubscriber(final CoreSubscriber<? super T> actual) {
        this.actual = actual;
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (Operators.validate(this.s, s)) {
            this.s = s;
            this.actual.onSubscribe(this);
        }
    }
    
    @Override
    public void onNext(final T t) {
        if (this.cancelled) {
            Operators.onDiscard(t, this.actual.currentContext());
            return;
        }
        if (this.done) {
            Operators.onNextDropped(t, this.actual.currentContext());
            return;
        }
        synchronized (this) {
            if (this.cancelled) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            if (this.drainLoopInProgress) {
                this.serAdd(t);
                this.concurrentlyAddedContent = true;
                return;
            }
            this.drainLoopInProgress = true;
        }
        this.actual.onNext(t);
        this.serDrainLoop(this.actual);
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.cancelled || this.done) {
            return;
        }
        synchronized (this) {
            if (this.cancelled || this.done) {
                return;
            }
            this.done = true;
            this.error = t;
            if (this.drainLoopInProgress) {
                this.concurrentlyAddedContent = true;
                return;
            }
        }
        this.actual.onError(t);
    }
    
    @Override
    public void onComplete() {
        if (this.cancelled || this.done) {
            return;
        }
        synchronized (this) {
            if (this.cancelled || this.done) {
                return;
            }
            this.done = true;
            if (this.drainLoopInProgress) {
                this.concurrentlyAddedContent = true;
                return;
            }
        }
        this.actual.onComplete();
    }
    
    @Override
    public void request(final long n) {
        this.s.request(n);
    }
    
    @Override
    public void cancel() {
        this.cancelled = true;
        this.s.cancel();
    }
    
    void serAdd(final T value) {
        if (this.cancelled) {
            Operators.onDiscard(value, this.actual.currentContext());
            return;
        }
        LinkedArrayNode<T> t = this.tail;
        if (t == null) {
            t = new LinkedArrayNode<T>(value);
            this.head = t;
            this.tail = t;
        }
        else if (t.count == 16) {
            final LinkedArrayNode<T> n = new LinkedArrayNode<T>(value);
            t.next = n;
            this.tail = n;
        }
        else {
            t.array[t.count++] = value;
        }
        if (this.cancelled) {
            Operators.onDiscard(value, this.actual.currentContext());
        }
    }
    
    void serDrainLoop(final CoreSubscriber<? super T> actual) {
        while (!this.cancelled) {
            final boolean d;
            final Throwable e;
            LinkedArrayNode<T> n;
            synchronized (this) {
                if (this.cancelled) {
                    this.discardMultiple(this.head);
                    return;
                }
                if (!this.concurrentlyAddedContent) {
                    this.drainLoopInProgress = false;
                    return;
                }
                this.concurrentlyAddedContent = false;
                d = this.done;
                e = this.error;
                n = this.head;
                this.head = null;
                this.tail = null;
            }
            while (n != null) {
                final T[] arr = n.array;
                for (int c = n.count, i = 0; i < c; ++i) {
                    if (this.cancelled) {
                        synchronized (this) {
                            this.discardMultiple(n);
                        }
                        return;
                    }
                    actual.onNext(arr[i]);
                }
                n = n.next;
            }
            if (this.cancelled) {
                synchronized (this) {
                    this.discardMultiple(this.head);
                }
                return;
            }
            if (e != null) {
                actual.onError(e);
                return;
            }
            if (d) {
                actual.onComplete();
                return;
            }
        }
        synchronized (this) {
            this.discardMultiple(this.head);
        }
    }
    
    private void discardMultiple(final LinkedArrayNode<T> head) {
        LinkedArrayNode<T> originalHead = head;
        for (LinkedArrayNode<T> h = head; h != null; originalHead = (h = this.head)) {
            for (int i = 0; i < h.count; ++i) {
                Operators.onDiscard((T)h.array[i], this.actual.currentContext());
            }
            h = h.next;
            if (h == null && this.head != originalHead) {}
        }
    }
    
    @Override
    public CoreSubscriber<? super T> actual() {
        return this.actual;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PARENT) {
            return this.s;
        }
        if (key == Scannable.Attr.ERROR) {
            return this.error;
        }
        if (key == Scannable.Attr.BUFFERED) {
            return this.producerCapacity();
        }
        if (key == Scannable.Attr.CAPACITY) {
            return 16;
        }
        if (key == Scannable.Attr.CANCELLED) {
            return this.cancelled;
        }
        if (key == Scannable.Attr.TERMINATED) {
            return this.done;
        }
        return super.scanUnsafe(key);
    }
    
    int producerCapacity() {
        final LinkedArrayNode<T> node = this.tail;
        if (node != null) {
            return node.count;
        }
        return 0;
    }
    
    static final class LinkedArrayNode<T>
    {
        static final int DEFAULT_CAPACITY = 16;
        final T[] array;
        int count;
        LinkedArrayNode<T> next;
        
        LinkedArrayNode(final T value) {
            (this.array = (T[])new Object[16])[0] = value;
            this.count = 1;
        }
    }
}
