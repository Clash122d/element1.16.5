// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class MaybeConcatIterable<T> extends Flowable<T>
{
    final Iterable<? extends MaybeSource<? extends T>> sources;
    
    public MaybeConcatIterable(final Iterable<? extends MaybeSource<? extends T>> sources) {
        this.sources = sources;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        Iterator<? extends MaybeSource<? extends T>> it;
        try {
            it = Objects.requireNonNull(this.sources.iterator(), "The sources Iterable returned a null Iterator");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptySubscription.error(ex, s);
            return;
        }
        final ConcatMaybeObserver<T> parent = new ConcatMaybeObserver<T>(s, it);
        s.onSubscribe(parent);
        parent.drain();
    }
    
    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription
    {
        private static final long serialVersionUID = 3520831347801429610L;
        final Subscriber<? super T> downstream;
        final AtomicLong requested;
        final AtomicReference<Object> current;
        final SequentialDisposable disposables;
        final Iterator<? extends MaybeSource<? extends T>> sources;
        long produced;
        
        ConcatMaybeObserver(final Subscriber<? super T> actual, final Iterator<? extends MaybeSource<? extends T>> sources) {
            this.downstream = actual;
            this.sources = sources;
            this.requested = new AtomicLong();
            this.disposables = new SequentialDisposable();
            this.current = new AtomicReference<Object>(NotificationLite.COMPLETE);
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            this.disposables.dispose();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.disposables.replace(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.current.lazySet(value);
            this.drain();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.current.lazySet(NotificationLite.COMPLETE);
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final AtomicReference<Object> c = this.current;
            final Subscriber<? super T> a = this.downstream;
            final Disposable cancelled = this.disposables;
            while (!cancelled.isDisposed()) {
                final Object o = c.get();
                if (o != null) {
                    boolean goNextSource;
                    if (o != NotificationLite.COMPLETE) {
                        final long p = this.produced;
                        if (p != this.requested.get()) {
                            this.produced = p + 1L;
                            c.lazySet(null);
                            goNextSource = true;
                            a.onNext((Object)o);
                        }
                        else {
                            goNextSource = false;
                        }
                    }
                    else {
                        goNextSource = true;
                        c.lazySet(null);
                    }
                    if (goNextSource && !cancelled.isDisposed()) {
                        boolean b;
                        try {
                            b = this.sources.hasNext();
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            a.onError(ex);
                            return;
                        }
                        if (b) {
                            MaybeSource<? extends T> source;
                            try {
                                source = Objects.requireNonNull((MaybeSource<? extends T>)this.sources.next(), "The source Iterator returned a null MaybeSource");
                            }
                            catch (final Throwable ex2) {
                                Exceptions.throwIfFatal(ex2);
                                a.onError(ex2);
                                return;
                            }
                            source.subscribe(this);
                        }
                        else {
                            a.onComplete();
                        }
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            c.lazySet(null);
        }
    }
}
