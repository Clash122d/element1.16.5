// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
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
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableSwitchMapSingle<T, R> extends Flowable<R>
{
    final Flowable<T> source;
    final Function<? super T, ? extends SingleSource<? extends R>> mapper;
    final boolean delayErrors;
    
    public FlowableSwitchMapSingle(final Flowable<T> source, final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean delayErrors) {
        this.source = source;
        this.mapper = mapper;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe(new SwitchMapSingleSubscriber<Object, Object>(s, this.mapper, this.delayErrors));
    }
    
    static final class SwitchMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -5402190102429853762L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends SingleSource<? extends R>> mapper;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final AtomicLong requested;
        final AtomicReference<SwitchMapSingleObserver<R>> inner;
        static final SwitchMapSingleObserver<Object> INNER_DISPOSED;
        Subscription upstream;
        volatile boolean done;
        volatile boolean cancelled;
        long emitted;
        
        SwitchMapSingleSubscriber(final Subscriber<? super R> downstream, final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean delayErrors) {
            this.downstream = downstream;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
            this.requested = new AtomicLong();
            this.inner = new AtomicReference<SwitchMapSingleObserver<R>>();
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
            SwitchMapSingleObserver<R> current = this.inner.get();
            if (current != null) {
                current.dispose();
            }
            SingleSource<? extends R> ss;
            try {
                ss = Objects.requireNonNull((SingleSource<? extends R>)this.mapper.apply(t), "The mapper returned a null SingleSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.inner.getAndSet((SwitchMapSingleObserver<R>)SwitchMapSingleSubscriber.INNER_DISPOSED);
                this.onError(ex);
                return;
            }
            final SwitchMapSingleObserver<R> observer = new SwitchMapSingleObserver<R>(this);
            do {
                current = this.inner.get();
                if (current == SwitchMapSingleSubscriber.INNER_DISPOSED) {
                    return;
                }
            } while (!this.inner.compareAndSet(current, observer));
            ss.subscribe(observer);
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
            final SwitchMapSingleObserver<R> current = this.inner.getAndSet((SwitchMapSingleObserver<R>)SwitchMapSingleSubscriber.INNER_DISPOSED);
            if (current != null && current != SwitchMapSingleSubscriber.INNER_DISPOSED) {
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
        
        void innerError(final SwitchMapSingleObserver<R> sender, final Throwable ex) {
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
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super R> downstream = this.downstream;
            final AtomicThrowable errors = this.errors;
            final AtomicReference<SwitchMapSingleObserver<R>> inner = this.inner;
            final AtomicLong requested = this.requested;
            long emitted = this.emitted;
            while (!this.cancelled) {
                if (errors.get() != null && !this.delayErrors) {
                    errors.tryTerminateConsumer(downstream);
                    return;
                }
                final boolean d = this.done;
                final SwitchMapSingleObserver<R> current = inner.get();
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
            INNER_DISPOSED = new SwitchMapSingleObserver<Object>((SwitchMapSingleSubscriber<?, Object>)null);
        }
        
        static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R>
        {
            private static final long serialVersionUID = 8042919737683345351L;
            final SwitchMapSingleSubscriber<?, R> parent;
            volatile R item;
            
            SwitchMapSingleObserver(final SwitchMapSingleSubscriber<?, R> parent) {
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
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
