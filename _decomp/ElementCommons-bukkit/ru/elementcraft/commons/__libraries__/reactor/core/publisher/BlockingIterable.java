// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.stream.StreamSupport;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class BlockingIterable<T> implements Iterable<T>, Scannable
{
    final CorePublisher<? extends T> source;
    final int batchSize;
    final Supplier<Queue<T>> queueSupplier;
    final Supplier<Context> contextSupplier;
    
    BlockingIterable(final CorePublisher<? extends T> source, final int batchSize, final Supplier<Queue<T>> queueSupplier, final Supplier<Context> contextSupplier) {
        this.contextSupplier = contextSupplier;
        if (batchSize <= 0) {
            throw new IllegalArgumentException("batchSize > 0 required but it was " + batchSize);
        }
        this.source = Objects.requireNonNull(source, "source");
        this.batchSize = batchSize;
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PREFETCH) {
            return Math.min(Integer.MAX_VALUE, this.batchSize);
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
    public Iterator<T> iterator() {
        final SubscriberIterator<T> it = this.createIterator();
        this.source.subscribe(it);
        return it;
    }
    
    @Override
    public Spliterator<T> spliterator() {
        return this.stream().spliterator();
    }
    
    public Stream<T> stream() {
        final SubscriberIterator<T> it = this.createIterator();
        this.source.subscribe(it);
        final Spliterator<T> sp = Spliterators.spliteratorUnknownSize((Iterator<? extends T>)it, 0);
        return StreamSupport.stream(sp, false).onClose(it);
    }
    
    SubscriberIterator<T> createIterator() {
        Queue<T> q;
        try {
            q = Objects.requireNonNull(this.queueSupplier.get(), "The queueSupplier returned a null queue");
        }
        catch (final Throwable e) {
            throw Exceptions.propagate(e);
        }
        return new SubscriberIterator<T>(q, this.contextSupplier.get(), this.batchSize);
    }
    
    static final class SubscriberIterator<T> implements InnerConsumer<T>, Iterator<T>, Runnable
    {
        final Queue<T> queue;
        final int batchSize;
        final int limit;
        final Lock lock;
        final Condition condition;
        final Context context;
        long produced;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<SubscriberIterator, Subscription> S;
        volatile boolean done;
        Throwable error;
        
        SubscriberIterator(final Queue<T> queue, final Context context, final int batchSize) {
            this.queue = queue;
            this.batchSize = batchSize;
            this.limit = Operators.unboundedOrLimit(batchSize);
            this.lock = new ReentrantLock();
            this.condition = this.lock.newCondition();
            this.context = context;
        }
        
        @Override
        public Context currentContext() {
            return this.context;
        }
        
        @Override
        public boolean hasNext() {
            if (Schedulers.isInNonBlockingThread()) {
                throw new IllegalStateException("Iterating over a toIterable() / toStream() is blocking, which is not supported in thread " + Thread.currentThread().getName());
            }
            while (true) {
                final boolean d = this.done;
                final boolean empty = this.queue.isEmpty();
                if (d) {
                    final Throwable e = this.error;
                    if (e != null) {
                        throw Exceptions.propagate(e);
                    }
                    if (empty) {
                        return false;
                    }
                }
                if (!empty) {
                    return true;
                }
                this.lock.lock();
                try {
                    while (!this.done && this.queue.isEmpty()) {
                        this.condition.await();
                    }
                }
                catch (final InterruptedException ex) {
                    this.run();
                    Thread.currentThread().interrupt();
                    throw Exceptions.propagate(ex);
                }
                finally {
                    this.lock.unlock();
                }
            }
        }
        
        @Override
        public T next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            final T v = this.queue.poll();
            if (v == null) {
                this.run();
                throw new IllegalStateException("Queue is empty: Expected one element to be available from the Reactive Streams source.");
            }
            final long p = this.produced + 1L;
            if (p == this.limit) {
                this.produced = 0L;
                this.s.request(p);
            }
            else {
                this.produced = p;
            }
            return v;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(SubscriberIterator.S, this, s)) {
                s.request(Operators.unboundedOrPrefetch(this.batchSize));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.queue.offer(t)) {
                Operators.terminate(SubscriberIterator.S, this);
                this.onError(Operators.onOperatorError(null, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.currentContext()));
            }
            else {
                this.signalConsumer();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.signalConsumer();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.signalConsumer();
        }
        
        void signalConsumer() {
            this.lock.lock();
            try {
                this.condition.signalAll();
            }
            finally {
                this.lock.unlock();
            }
        }
        
        @Override
        public void run() {
            Operators.terminate(SubscriberIterator.S, this);
            this.signalConsumer();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.TERMINATED) {
                return this.done;
            }
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Attr.PREFETCH) {
                return this.batchSize;
            }
            if (key == Attr.ERROR) {
                return this.error;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(SubscriberIterator.class, Subscription.class, "s");
        }
    }
}
