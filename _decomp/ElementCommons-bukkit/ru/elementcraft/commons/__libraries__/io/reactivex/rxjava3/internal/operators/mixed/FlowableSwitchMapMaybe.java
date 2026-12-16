// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableSwitchMapMaybe<T, R> extends Flowable<R>
{
    final Flowable<T> source;
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final boolean delayErrors;
    
    public FlowableSwitchMapMaybe(final Flowable<T> source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayErrors) {
        this.source = source;
        this.mapper = mapper;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe(new SwitchMapMaybeSubscriber<Object, Object>(s, this.mapper, this.delayErrors));
    }
    
    static final class SwitchMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -5402190102429853762L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final AtomicLong requested;
        final AtomicReference<SwitchMapMaybeObserver<R>> inner;
        static final SwitchMapMaybeObserver<Object> INNER_DISPOSED;
        Subscription upstream;
        volatile boolean done;
        volatile boolean cancelled;
        long emitted;
        
        SwitchMapMaybeSubscriber(final Subscriber<? super R> downstream, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayErrors) {
            this.downstream = downstream;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
            this.requested = new AtomicLong();
            this.inner = new AtomicReference<SwitchMapMaybeObserver<R>>();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            SwitchMapMaybeObserver<R> current = this.inner.get();
            if (current != null) {
                current.dispose();
            }
            MaybeSource<? extends R> ms;
            try {
                ms = Objects.requireNonNull((MaybeSource<? extends R>)this.mapper.apply(t), "The mapper returned a null MaybeSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.inner.getAndSet((SwitchMapMaybeObserver<R>)SwitchMapMaybeSubscriber.INNER_DISPOSED);
                this.onError(ex);
                return;
            }
            final SwitchMapMaybeObserver<R> observer = new SwitchMapMaybeObserver<R>(this);
            do {
                current = this.inner.get();
                if (current == SwitchMapMaybeSubscriber.INNER_DISPOSED) {
                    return;
                }
            } while (!this.inner.compareAndSet(current, observer));
            ms.subscribe(observer);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                if (!this.delayErrors) {
                    this.disposeInner();
                }
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        void disposeInner() {
            final SwitchMapMaybeObserver<R> current = this.inner.getAndSet((SwitchMapMaybeObserver<R>)SwitchMapMaybeSubscriber.INNER_DISPOSED);
            if (current != null && current != SwitchMapMaybeSubscriber.INNER_DISPOSED) {
                current.dispose();
            }
        }
        
        @Override
        public void request(final long n) {
            BackpressureHelper.add(this.requested, n);
            this.drain();
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.disposeInner();
            this.errors.tryTerminateAndReport();
        }
        
        void innerError(final SwitchMapMaybeObserver<R> sender, final Throwable ex) {
            if (this.inner.compareAndSet(sender, null)) {
                if (this.errors.tryAddThrowableOrReport(ex)) {
                    if (!this.delayErrors) {
                        this.upstream.cancel();
                        this.disposeInner();
                    }
                    this.drain();
                }
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        void innerComplete(final SwitchMapMaybeObserver<R> sender) {
            if (this.inner.compareAndSet(sender, null)) {
                this.drain();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super R> downstream = this.downstream;
            final AtomicThrowable errors = this.errors;
            final AtomicReference<SwitchMapMaybeObserver<R>> inner = this.inner;
            final AtomicLong requested = this.requested;
            long emitted = this.emitted;
            while (!this.cancelled) {
                if (errors.get() != null && !this.delayErrors) {
                    errors.tryTerminateConsumer(downstream);
                    return;
                }
                final boolean d = this.done;
                final SwitchMapMaybeObserver<R> current = inner.get();
                final boolean empty = current == null;
                if (d && empty) {
                    errors.tryTerminateConsumer(downstream);
                    return;
                }
                if (!empty && current.item != null && emitted != requested.get()) {
                    inner.compareAndSet(current, null);
                    downstream.onNext(current.item);
                    ++emitted;
                }
                else {
                    this.emitted = emitted;
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
            }
        }
        
        static {
            INNER_DISPOSED = new SwitchMapMaybeObserver<Object>((SwitchMapMaybeSubscriber<?, Object>)null);
        }
        
        static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R>
        {
            private static final long serialVersionUID = 8042919737683345351L;
            final SwitchMapMaybeSubscriber<?, R> parent;
            volatile R item;
            
            SwitchMapMaybeObserver(final SwitchMapMaybeSubscriber<?, R> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onSuccess(final R t) {
                this.item = t;
                this.parent.drain();
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.innerError(this, e);
            }
            
            @Override
            public void onComplete() {
                this.parent.innerComplete(this);
            }
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
