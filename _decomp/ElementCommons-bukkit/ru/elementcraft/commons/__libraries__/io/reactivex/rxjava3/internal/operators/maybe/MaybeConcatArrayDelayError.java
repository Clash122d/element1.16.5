// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class MaybeConcatArrayDelayError<T> extends Flowable<T>
{
    final MaybeSource<? extends T>[] sources;
    
    public MaybeConcatArrayDelayError(final MaybeSource<? extends T>[] sources) {
        this.sources = sources;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final ConcatMaybeObserver<T> parent = new ConcatMaybeObserver<T>(s, this.sources);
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
        final MaybeSource<? extends T>[] sources;
        final AtomicThrowable errors;
        int index;
        long produced;
        
        ConcatMaybeObserver(final Subscriber<? super T> actual, final MaybeSource<? extends T>[] sources) {
            this.downstream = actual;
            this.sources = sources;
            this.requested = new AtomicLong();
            this.disposables = new SequentialDisposable();
            this.current = new AtomicReference<Object>(NotificationLite.COMPLETE);
            this.errors = new AtomicThrowable();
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
            this.errors.tryTerminateAndReport();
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
            this.current.lazySet(NotificationLite.COMPLETE);
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.drain();
            }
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
                        final int i = this.index;
                        if (i == this.sources.length) {
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                        this.index = i + 1;
                        this.sources[i].subscribe(this);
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
