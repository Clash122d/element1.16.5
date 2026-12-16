// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableConcatMapMaybe<T, R> extends Flowable<R>
{
    final Flowable<T> source;
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final ErrorMode errorMode;
    final int prefetch;
    
    public FlowableConcatMapMaybe(final Flowable<T> source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final ErrorMode errorMode, final int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.errorMode = errorMode;
        this.prefetch = prefetch;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe((FlowableSubscriber<? super T>)new ConcatMapMaybeSubscriber((Subscriber<? super Object>)s, (Function<? super Object, ? extends MaybeSource<?>>)this.mapper, this.prefetch, this.errorMode));
    }
    
    static final class ConcatMapMaybeSubscriber<T, R> extends ConcatMapXMainSubscriber<T> implements Subscription
    {
        private static final long serialVersionUID = -9140123220065488293L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        final AtomicLong requested;
        final ConcatMapMaybeObserver<R> inner;
        long emitted;
        int consumed;
        R item;
        volatile int state;
        static final int STATE_INACTIVE = 0;
        static final int STATE_ACTIVE = 1;
        static final int STATE_RESULT_VALUE = 2;
        
        ConcatMapMaybeSubscriber(final Subscriber<? super R> downstream, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final int prefetch, final ErrorMode errorMode) {
            super(prefetch, errorMode);
            this.downstream = downstream;
            this.mapper = mapper;
            this.requested = new AtomicLong();
            this.inner = new ConcatMapMaybeObserver<R>(this);
        }
        
        @Override
        void onSubscribeDownstream() {
            this.downstream.onSubscribe(this);
        }
        
        @Override
        public void request(final long n) {
            BackpressureHelper.add(this.requested, n);
            this.drain();
        }
        
        @Override
        public void cancel() {
            this.stop();
        }
        
        void innerSuccess(final R item) {
            this.item = item;
            this.state = 2;
            this.drain();
        }
        
        void innerComplete() {
            this.state = 0;
            this.drain();
        }
        
        void innerError(final Throwable ex) {
            if (this.errors.tryAddThrowableOrReport(ex)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                this.state = 0;
                this.drain();
            }
        }
        
        @Override
        void clearValue() {
            this.item = null;
        }
        
        @Override
        void disposeInner() {
            this.inner.dispose();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super R> downstream = this.downstream;
            final ErrorMode errorMode = this.errorMode;
            final SimpleQueue<T> queue = (SimpleQueue<T>)this.queue;
            final AtomicThrowable errors = this.errors;
            final AtomicLong requested = this.requested;
            final int limit = this.prefetch - (this.prefetch >> 1);
            final boolean syncFused = this.syncFused;
            while (true) {
                if (this.cancelled) {
                    queue.clear();
                    this.item = null;
                }
                else {
                    final int s = this.state;
                    if (errors.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && s == 0))) {
                        queue.clear();
                        this.item = null;
                        errors.tryTerminateConsumer(downstream);
                        return;
                    }
                    if (s == 0) {
                        final boolean d = this.done;
                        T v;
                        try {
                            v = queue.poll();
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            this.upstream.cancel();
                            errors.tryAddThrowableOrReport(ex);
                            errors.tryTerminateConsumer(downstream);
                            return;
                        }
                        final boolean empty = v == null;
                        if (d && empty) {
                            errors.tryTerminateConsumer(downstream);
                            return;
                        }
                        if (!empty) {
                            if (!syncFused) {
                                final int c = this.consumed + 1;
                                if (c == limit) {
                                    this.consumed = 0;
                                    this.upstream.request(limit);
                                }
                                else {
                                    this.consumed = c;
                                }
                            }
                            MaybeSource<? extends R> ms;
                            try {
                                ms = Objects.requireNonNull((MaybeSource<? extends R>)this.mapper.apply(v), "The mapper returned a null MaybeSource");
                            }
                            catch (final Throwable ex2) {
                                Exceptions.throwIfFatal(ex2);
                                this.upstream.cancel();
                                queue.clear();
                                errors.tryAddThrowableOrReport(ex2);
                                errors.tryTerminateConsumer(downstream);
                                return;
                            }
                            this.state = 1;
                            ms.subscribe(this.inner);
                        }
                    }
                    else if (s == 2) {
                        final long e = this.emitted;
                        if (e != requested.get()) {
                            final R w = this.item;
                            this.item = null;
                            downstream.onNext(w);
                            this.emitted = e + 1L;
                            this.state = 0;
                            continue;
                        }
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R>
        {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeSubscriber<?, R> parent;
            
            ConcatMapMaybeObserver(final ConcatMapMaybeSubscriber<?, R> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.replace(this, d);
            }
            
            @Override
            public void onSuccess(final R t) {
                this.parent.innerSuccess(t);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.innerError(e);
            }
            
            @Override
            public void onComplete() {
                this.parent.innerComplete();
            }
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
