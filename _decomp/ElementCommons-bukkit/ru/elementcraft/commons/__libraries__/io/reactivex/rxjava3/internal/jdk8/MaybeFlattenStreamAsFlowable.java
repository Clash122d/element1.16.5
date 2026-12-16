// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class MaybeFlattenStreamAsFlowable<T, R> extends Flowable<R>
{
    final Maybe<T> source;
    final Function<? super T, ? extends Stream<? extends R>> mapper;
    
    public MaybeFlattenStreamAsFlowable(final Maybe<T> source, final Function<? super T, ? extends Stream<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(@NonNull final Subscriber<? super R> s) {
        this.source.subscribe(new FlattenStreamMultiObserver<Object, Object>(s, this.mapper));
    }
    
    static final class FlattenStreamMultiObserver<T, R> extends BasicIntQueueSubscription<R> implements MaybeObserver<T>, SingleObserver<T>
    {
        private static final long serialVersionUID = 7363336003027148283L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends Stream<? extends R>> mapper;
        final AtomicLong requested;
        Disposable upstream;
        volatile Iterator<? extends R> iterator;
        AutoCloseable close;
        boolean once;
        volatile boolean cancelled;
        boolean outputFused;
        long emitted;
        
        FlattenStreamMultiObserver(final Subscriber<? super R> downstream, final Function<? super T, ? extends Stream<? extends R>> mapper) {
            this.downstream = downstream;
            this.mapper = mapper;
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(@NonNull final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(@NonNull final T t) {
            try {
                final Stream<? extends R> stream = Objects.requireNonNull((Stream<? extends R>)this.mapper.apply(t), "The mapper returned a null Stream");
                final Iterator<? extends R> iterator = stream.iterator();
                final AutoCloseable c = stream;
                if (!iterator.hasNext()) {
                    this.downstream.onComplete();
                    this.close(c);
                    return;
                }
                this.iterator = iterator;
                this.close = stream;
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(@NonNull final Throwable e) {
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
            if (!this.outputFused) {
                this.drain();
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
        
        @Nullable
        @Override
        public R poll() throws Throwable {
            final Iterator<? extends R> it = this.iterator;
            if (it != null) {
                if (this.once) {
                    if (!it.hasNext()) {
                        this.clear();
                        return null;
                    }
                }
                else {
                    this.once = true;
                }
                return (R)it.next();
            }
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            final Iterator<? extends R> it = this.iterator;
            if (it != null) {
                if (!this.once) {
                    return false;
                }
                if (it.hasNext()) {
                    return false;
                }
                this.clear();
            }
            return true;
        }
        
        @Override
        public void clear() {
            this.iterator = null;
            final AutoCloseable close = this.close;
            this.close = null;
            this.close(close);
        }
        
        void close(final AutoCloseable c) {
            try {
                if (c != null) {
                    c.close();
                }
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super R> downstream = this.downstream;
            long emitted = this.emitted;
            long requested = this.requested.get();
            Iterator<? extends R> it = this.iterator;
            while (true) {
                if (this.cancelled) {
                    this.clear();
                }
                else if (this.outputFused) {
                    if (it != null) {
                        downstream.onNext(null);
                        downstream.onComplete();
                    }
                }
                else if (it != null && emitted != requested) {
                    R item;
                    try {
                        item = (R)it.next();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        downstream.onError(ex);
                        this.cancelled = true;
                        continue;
                    }
                    if (this.cancelled) {
                        continue;
                    }
                    downstream.onNext(item);
                    ++emitted;
                    if (this.cancelled) {
                        continue;
                    }
                    boolean has;
                    try {
                        has = it.hasNext();
                    }
                    catch (final Throwable ex2) {
                        Exceptions.throwIfFatal(ex2);
                        downstream.onError(ex2);
                        this.cancelled = true;
                        continue;
                    }
                    if (this.cancelled) {
                        continue;
                    }
                    if (!has) {
                        downstream.onComplete();
                        this.cancelled = true;
                        continue;
                    }
                    continue;
                }
                this.emitted = emitted;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
                requested = this.requested.get();
                if (it != null) {
                    continue;
                }
                it = this.iterator;
            }
        }
    }
}
