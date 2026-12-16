// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableFlatMapCompletable<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Function<? super T, ? extends CompletableSource> mapper;
    final int maxConcurrency;
    final boolean delayErrors;
    
    public FlowableFlatMapCompletable(final Flowable<T> source, final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors, final int maxConcurrency) {
        super(source);
        this.mapper = mapper;
        this.delayErrors = delayErrors;
        this.maxConcurrency = maxConcurrency;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> subscriber) {
        this.source.subscribe(new FlatMapCompletableMainSubscriber<Object>((Subscriber<? super T>)subscriber, (Function<? super T, ? extends CompletableSource>)this.mapper, this.delayErrors, this.maxConcurrency));
    }
    
    static final class FlatMapCompletableMainSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = 8443155186132538303L;
        final Subscriber<? super T> downstream;
        final AtomicThrowable errors;
        final Function<? super T, ? extends CompletableSource> mapper;
        final boolean delayErrors;
        final CompositeDisposable set;
        final int maxConcurrency;
        Subscription upstream;
        volatile boolean cancelled;
        
        FlatMapCompletableMainSubscriber(final Subscriber<? super T> subscriber, final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors, final int maxConcurrency) {
            this.downstream = subscriber;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
            this.set = new CompositeDisposable();
            this.maxConcurrency = maxConcurrency;
            this.lazySet(1);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                final int m = this.maxConcurrency;
                if (m == Integer.MAX_VALUE) {
                    s.request(Long.MAX_VALUE);
                }
                else {
                    s.request(m);
                }
            }
        }
        
        @Override
        public void onNext(final T value) {
            CompletableSource cs;
            try {
                cs = Objects.requireNonNull((CompletableSource)this.mapper.apply(value), "The mapper returned a null CompletableSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.onError(ex);
                return;
            }
            this.getAndIncrement();
            final InnerConsumer inner = new InnerConsumer();
            if (!this.cancelled && this.set.add(inner)) {
                cs.subscribe(inner);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                if (this.delayErrors) {
                    if (this.decrementAndGet() == 0) {
                        this.errors.tryTerminateConsumer(this.downstream);
                    }
                    else if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1L);
                    }
                }
                else {
                    this.cancelled = true;
                    this.upstream.cancel();
                    this.set.dispose();
                    this.errors.tryTerminateConsumer(this.downstream);
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.decrementAndGet() == 0) {
                this.errors.tryTerminateConsumer(this.downstream);
            }
            else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1L);
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.set.dispose();
            this.errors.tryTerminateAndReport();
        }
        
        @Override
        public void request(final long n) {
        }
        
        @Nullable
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public void clear() {
        }
        
        @Override
        public int requestFusion(final int mode) {
            return mode & 0x2;
        }
        
        void innerComplete(final InnerConsumer inner) {
            this.set.delete(inner);
            this.onComplete();
        }
        
        void innerError(final InnerConsumer inner, final Throwable e) {
            this.set.delete(inner);
            this.onError(e);
        }
        
        final class InnerConsumer extends AtomicReference<Disposable> implements CompletableObserver, Disposable
        {
            private static final long serialVersionUID = 8606673141535671828L;
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onComplete() {
                FlatMapCompletableMainSubscriber.this.innerComplete(this);
            }
            
            @Override
            public void onError(final Throwable e) {
                FlatMapCompletableMainSubscriber.this.innerError(this, e);
            }
            
            @Override
            public void dispose() {
                DisposableHelper.dispose(this);
            }
            
            @Override
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(this.get());
            }
        }
    }
}
