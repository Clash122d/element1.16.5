// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.Semaphore;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.DisposableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class BlockingObservableLatest<T> implements Iterable<T>
{
    final ObservableSource<T> source;
    
    public BlockingObservableLatest(final ObservableSource<T> source) {
        this.source = source;
    }
    
    @Override
    public Iterator<T> iterator() {
        final BlockingObservableLatestIterator<T> lio = new BlockingObservableLatestIterator<T>();
        final Observable<Notification<T>> materialized = Observable.wrap(this.source).materialize();
        materialized.subscribe((Observer<? super Notification<T>>)lio);
        return lio;
    }
    
    static final class BlockingObservableLatestIterator<T> extends DisposableObserver<Notification<T>> implements Iterator<T>
    {
        Notification<T> iteratorNotification;
        final Semaphore notify;
        final AtomicReference<Notification<T>> value;
        
        BlockingObservableLatestIterator() {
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
            if (this.iteratorNotification == null) {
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
            if (this.hasNext()) {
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
