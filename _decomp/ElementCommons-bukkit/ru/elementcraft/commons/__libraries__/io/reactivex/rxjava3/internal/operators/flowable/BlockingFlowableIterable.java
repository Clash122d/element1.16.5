// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class BlockingFlowableIterable<T> implements Iterable<T>
{
    final Flowable<T> source;
    final int bufferSize;
    
    public BlockingFlowableIterable(final Flowable<T> source, final int bufferSize) {
        this.source = source;
        this.bufferSize = bufferSize;
    }
    
    @Override
    public Iterator<T> iterator() {
        final BlockingFlowableIterator<T> it = new BlockingFlowableIterator<T>(this.bufferSize);
        this.source.subscribe(it);
        return it;
    }
    
    static final class BlockingFlowableIterator<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Iterator<T>, Runnable, Disposable
    {
        private static final long serialVersionUID = 6695226475494099826L;
        final SpscArrayQueue<T> queue;
        final long batchSize;
        final long limit;
        final Lock lock;
        final Condition condition;
        long produced;
        volatile boolean done;
        volatile Throwable error;
        
        BlockingFlowableIterator(final int batchSize) {
            this.queue = new SpscArrayQueue<T>(batchSize);
            this.batchSize = batchSize;
            this.limit = batchSize - (batchSize >> 2);
            this.lock = new ReentrantLock();
            this.condition = this.lock.newCondition();
        }
        
        @Override
        public boolean hasNext() {
            while (!this.isDisposed()) {
                final boolean d = this.done;
                final boolean empty = this.queue.isEmpty();
                if (d) {
                    final Throwable e = this.error;
                    if (e != null) {
                        throw ExceptionHelper.wrapOrThrow(e);
                    }
                    if (empty) {
                        return false;
                    }
                }
                if (!empty) {
                    return true;
                }
                BlockingHelper.verifyNonBlocking();
                this.lock.lock();
                try {
                    while (!this.done && this.queue.isEmpty() && !this.isDisposed()) {
                        this.condition.await();
                    }
                }
                catch (final InterruptedException ex) {
                    this.run();
                    throw ExceptionHelper.wrapOrThrow(ex);
                }
                finally {
                    this.lock.unlock();
                }
            }
            final Throwable e2 = this.error;
            if (e2 != null) {
                throw ExceptionHelper.wrapOrThrow(e2);
            }
            return false;
        }
        
        @Override
        public T next() {
            if (this.hasNext()) {
                final T v = this.queue.poll();
                final long p = this.produced + 1L;
                if (p == this.limit) {
                    this.produced = 0L;
                    this.get().request(p);
                }
                else {
                    this.produced = p;
                }
                return v;
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, this.batchSize);
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.queue.offer(t)) {
                SubscriptionHelper.cancel(this);
                this.onError(new QueueOverflowException());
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
            SubscriptionHelper.cancel(this);
            this.signalConsumer();
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
        
        @Override
        public void dispose() {
            SubscriptionHelper.cancel(this);
            this.signalConsumer();
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }
    }
}
