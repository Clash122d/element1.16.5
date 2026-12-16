// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class BlockingObservableIterable<T> implements Iterable<T>
{
    final ObservableSource<? extends T> source;
    final int bufferSize;
    
    public BlockingObservableIterable(final ObservableSource<? extends T> source, final int bufferSize) {
        this.source = source;
        this.bufferSize = bufferSize;
    }
    
    @Override
    public Iterator<T> iterator() {
        final BlockingObservableIterator<T> it = new BlockingObservableIterator<T>(this.bufferSize);
        this.source.subscribe(it);
        return it;
    }
    
    static final class BlockingObservableIterator<T> extends AtomicReference<Disposable> implements Observer<T>, Iterator<T>, Disposable
    {
        private static final long serialVersionUID = 6695226475494099826L;
        final SpscLinkedArrayQueue<T> queue;
        final Lock lock;
        final Condition condition;
        volatile boolean done;
        volatile Throwable error;
        
        BlockingObservableIterator(final int batchSize) {
            this.queue = new SpscLinkedArrayQueue<T>(batchSize);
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
                if (empty) {
                    try {
                        BlockingHelper.verifyNonBlocking();
                        this.lock.lock();
                        try {
                            while (!this.done && this.queue.isEmpty() && !this.isDisposed()) {
                                this.condition.await();
                            }
                        }
                        finally {
                            this.lock.unlock();
                        }
                        continue;
                    }
                    catch (final InterruptedException ex) {
                        DisposableHelper.dispose(this);
                        this.signalConsumer();
                        throw ExceptionHelper.wrapOrThrow(ex);
                    }
                    return true;
                    continue;
                }
                return true;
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
                return this.queue.poll();
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onNext(final T t) {
            this.queue.offer(t);
            this.signalConsumer();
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
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
            this.signalConsumer();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
    }
}
