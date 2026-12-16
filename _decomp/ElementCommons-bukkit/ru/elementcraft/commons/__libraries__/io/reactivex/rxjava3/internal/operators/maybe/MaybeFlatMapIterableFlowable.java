// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class MaybeFlatMapIterableFlowable<T, R> extends Flowable<R>
{
    final MaybeSource<T> source;
    final Function<? super T, ? extends Iterable<? extends R>> mapper;
    
    public MaybeFlatMapIterableFlowable(final MaybeSource<T> source, final Function<? super T, ? extends Iterable<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe(new FlatMapIterableObserver<Object, Object>(s, this.mapper));
    }
    
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements MaybeObserver<T>
    {
        private static final long serialVersionUID = -8938804753851907758L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends Iterable<? extends R>> mapper;
        final AtomicLong requested;
        Disposable upstream;
        volatile Iterator<? extends R> it;
        volatile boolean cancelled;
        boolean outputFused;
        
        FlatMapIterableObserver(final Subscriber<? super R> actual, final Function<? super T, ? extends Iterable<? extends R>> mapper) {
            this.downstream = actual;
            this.mapper = mapper;
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            Iterator<? extends R> iterator;
            boolean has;
            try {
                iterator = ((Iterable)this.mapper.apply(value)).iterator();
                has = iterator.hasNext();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            if (!has) {
                this.downstream.onComplete();
                return;
            }
            this.it = iterator;
            this.drain();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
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
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
        
        void fastPath(final Subscriber<? super R> a, final Iterator<? extends R> iterator) {
            while (!this.cancelled) {
                R v;
                try {
                    v = (R)iterator.next();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    a.onError(ex);
                    return;
                }
                a.onNext(v);
                if (this.cancelled) {
                    return;
                }
                boolean b;
                try {
                    b = iterator.hasNext();
                }
                catch (final Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    a.onError(ex2);
                    return;
                }
                if (!b) {
                    a.onComplete();
                }
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final Subscriber<? super R> a = this.downstream;
            Iterator<? extends R> iterator = this.it;
            if (this.outputFused && iterator != null) {
                a.onNext(null);
                a.onComplete();
                return;
            }
            int missed = 1;
            while (true) {
                if (iterator != null) {
                    final long r = this.requested.get();
                    if (r == Long.MAX_VALUE) {
                        this.fastPath(a, iterator);
                        return;
                    }
                    long e = 0L;
                    while (e != r) {
                        if (this.cancelled) {
                            return;
                        }
                        R v;
                        try {
                            v = Objects.requireNonNull((R)iterator.next(), "The iterator returned a null value");
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            a.onError(ex);
                            return;
                        }
                        a.onNext(v);
                        if (this.cancelled) {
                            return;
                        }
                        ++e;
                        boolean b;
                        try {
                            b = iterator.hasNext();
                        }
                        catch (final Throwable ex2) {
                            Exceptions.throwIfFatal(ex2);
                            a.onError(ex2);
                            return;
                        }
                        if (!b) {
                            a.onComplete();
                            return;
                        }
                    }
                    if (e != 0L) {
                        BackpressureHelper.produced(this.requested, e);
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
                if (iterator != null) {
                    continue;
                }
                iterator = this.it;
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Override
        public void clear() {
            this.it = null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.it == null;
        }
        
        @Nullable
        @Override
        public R poll() {
            final Iterator<? extends R> iterator = this.it;
            if (iterator != null) {
                final R v = Objects.requireNonNull((R)iterator.next(), "The iterator returned a null value");
                if (!iterator.hasNext()) {
                    this.it = null;
                }
                return v;
            }
            return null;
        }
    }
}
