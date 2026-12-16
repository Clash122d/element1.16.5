// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.BlockingQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.DisposableSubscriber;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class BlockingFlowableNext<T> implements Iterable<T>
{
    final Publisher<? extends T> source;
    
    public BlockingFlowableNext(final Publisher<? extends T> source) {
        this.source = source;
    }
    
    @Override
    public Iterator<T> iterator() {
        final NextSubscriber<T> nextSubscriber = new NextSubscriber<T>();
        return new NextIterator<T>(this.source, nextSubscriber);
    }
    
    static final class NextIterator<T> implements Iterator<T>
    {
        private final NextSubscriber<T> subscriber;
        private final Publisher<? extends T> items;
        private T next;
        private boolean hasNext;
        private boolean isNextConsumed;
        private Throwable error;
        private boolean started;
        
        NextIterator(final Publisher<? extends T> items, final NextSubscriber<T> subscriber) {
            this.hasNext = true;
            this.isNextConsumed = true;
            this.items = items;
            this.subscriber = subscriber;
        }
        
        @Override
        public boolean hasNext() {
            if (this.error != null) {
                throw ExceptionHelper.wrapOrThrow(this.error);
            }
            return this.hasNext && (!this.isNextConsumed || this.moveToNext());
        }
        
        private boolean moveToNext() {
            try {
                if (!this.started) {
                    this.started = true;
                    this.subscriber.setWaiting();
                    Flowable.fromPublisher((Publisher<?>)this.items).materialize().subscribe((FlowableSubscriber<? super Notification<Object>>)this.subscriber);
                }
                final Notification<T> nextNotification = this.subscriber.takeNext();
                if (nextNotification.isOnNext()) {
                    this.isNextConsumed = false;
                    this.next = nextNotification.getValue();
                    return true;
                }
                this.hasNext = false;
                if (nextNotification.isOnComplete()) {
                    return false;
                }
                this.error = nextNotification.getError();
                throw ExceptionHelper.wrapOrThrow(this.error);
            }
            catch (final InterruptedException e) {
                this.subscriber.dispose();
                this.error = e;
                throw ExceptionHelper.wrapOrThrow(e);
            }
        }
        
        @Override
        public T next() {
            if (this.error != null) {
                throw ExceptionHelper.wrapOrThrow(this.error);
            }
            if (this.hasNext()) {
                this.isNextConsumed = true;
                return this.next;
            }
            throw new NoSuchElementException("No more elements");
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }
    
    static final class NextSubscriber<T> extends DisposableSubscriber<Notification<T>>
    {
        private final BlockingQueue<Notification<T>> buf;
        final AtomicInteger waiting;
        
        NextSubscriber() {
            this.buf = new ArrayBlockingQueue<Notification<T>>(1);
            this.waiting = new AtomicInteger();
        }
        
        @Override
        public void onComplete() {
        }
        
        @Override
        public void onError(final Throwable e) {
            RxJavaPlugins.onError(e);
        }
        
        @Override
        public void onNext(final Notification<T> args) {
            if (this.waiting.getAndSet(0) == 1 || !args.isOnNext()) {
                Notification<T> concurrentItem;
                for (Notification<T> toOffer = args; !this.buf.offer(toOffer); toOffer = concurrentItem) {
                    concurrentItem = this.buf.poll();
                    if (concurrentItem != null && !concurrentItem.isOnNext()) {}
                }
            }
        }
        
        public Notification<T> takeNext() throws InterruptedException {
            this.setWaiting();
            BlockingHelper.verifyNonBlocking();
            return this.buf.take();
        }
        
        void setWaiting() {
            this.waiting.set(1);
        }
    }
}
