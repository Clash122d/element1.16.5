// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.Semaphore;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.DisposableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class BlockingFlowableLatest<T> implements Iterable<T>
{
    final Publisher<? extends T> source;
    
    public BlockingFlowableLatest(final Publisher<? extends T> source) {
        this.source = source;
    }
    
    @Override
    public Iterator<T> iterator() {
        final LatestSubscriberIterator<T> lio = new LatestSubscriberIterator<T>();
        Flowable.fromPublisher((Publisher<?>)this.source).materialize().subscribe((FlowableSubscriber<? super Notification<Object>>)lio);
        return lio;
    }
    
    static final class LatestSubscriberIterator<T> extends DisposableSubscriber<Notification<T>> implements Iterator<T>
    {
        final Semaphore notify;
        final AtomicReference<Notification<T>> value;
        Notification<T> iteratorNotification;
        
        LatestSubscriberIterator() {
            this.notify = new Semaphore(0);
            this.value = new AtomicReference<Notification<T>>();
        }
        
        @Override
        public void onNext(final Notification<T> args) {
            final boolean wasNotAvailable = this.value.getAndSet(args) == null;
            if (wasNotAvailable) {
                this.notify.release();
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            RxJavaPlugins.onError(e);
        }
        
        @Override
        public void onComplete() {
        }
        
        @Override
        public boolean hasNext() {
            if (this.iteratorNotification != null && this.iteratorNotification.isOnError()) {
                throw ExceptionHelper.wrapOrThrow(this.iteratorNotification.getError());
            }
            if ((this.iteratorNotification == null || this.iteratorNotification.isOnNext()) && this.iteratorNotification == null) {
                try {
                    BlockingHelper.verifyNonBlocking();
                    this.notify.acquire();
                }
                catch (final InterruptedException ex) {
                    this.dispose();
                    this.iteratorNotification = Notification.createOnError(ex);
                    throw ExceptionHelper.wrapOrThrow(ex);
                }
                final Notification<T> n = this.value.getAndSet(null);
                this.iteratorNotification = n;
                if (n.isOnError()) {
                    throw ExceptionHelper.wrapOrThrow(n.getError());
                }
            }
            return this.iteratorNotification.isOnNext();
        }
        
        @Override
        public T next() {
            if (this.hasNext() && this.iteratorNotification.isOnNext()) {
                final T v = this.iteratorNotification.getValue();
                this.iteratorNotification = null;
                return v;
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }
    }
}
