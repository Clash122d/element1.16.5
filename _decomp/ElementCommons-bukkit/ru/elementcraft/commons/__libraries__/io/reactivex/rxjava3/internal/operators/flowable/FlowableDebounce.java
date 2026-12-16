// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.DisposableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SerializedSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableDebounce<T, U> extends AbstractFlowableWithUpstream<T, T>
{
    final Function<? super T, ? extends Publisher<U>> debounceSelector;
    
    public FlowableDebounce(final Flowable<T> source, final Function<? super T, ? extends Publisher<U>> debounceSelector) {
        super(source);
        this.debounceSelector = debounceSelector;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new DebounceSubscriber<Object, Object>(new SerializedSubscriber<Object>(s), this.debounceSelector));
    }
    
    static final class DebounceSubscriber<T, U> extends AtomicLong implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 6725975399620862591L;
        final Subscriber<? super T> downstream;
        final Function<? super T, ? extends Publisher<U>> debounceSelector;
        Subscription upstream;
        final AtomicReference<Disposable> debouncer;
        volatile long index;
        boolean done;
        
        DebounceSubscriber(final Subscriber<? super T> actual, final Function<? super T, ? extends Publisher<U>> debounceSelector) {
            this.debouncer = new AtomicReference<Disposable>();
            this.downstream = actual;
            this.debounceSelector = debounceSelector;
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
            if (this.done) {
                return;
            }
            final long idx = this.index + 1L;
            this.index = idx;
            final Disposable d = this.debouncer.get();
            if (d != null) {
                d.dispose();
            }
            Publisher<U> p;
            try {
                p = Objects.requireNonNull((Publisher<U>)this.debounceSelector.apply(t), "The publisher supplied is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.cancel();
                this.downstream.onError(e);
                return;
            }
            final DebounceInnerSubscriber<T, U> dis = new DebounceInnerSubscriber<T, U>(this, idx, t);
            if (this.debouncer.compareAndSet(d, dis)) {
                p.subscribe((Subscriber<? super U>)dis);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            DisposableHelper.dispose(this.debouncer);
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final Disposable d = this.debouncer.get();
            if (!DisposableHelper.isDisposed(d)) {
                final DebounceInnerSubscriber<T, U> dis = (DebounceInnerSubscriber<T, U>)d;
                if (dis != null) {
                    dis.emit();
                }
                DisposableHelper.dispose(this.debouncer);
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this, n);
            }
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
            DisposableHelper.dispose(this.debouncer);
        }
        
        void emit(final long idx, final T value) {
            if (idx == this.index) {
                final long r = this.get();
                if (r != 0L) {
                    this.downstream.onNext(value);
                    BackpressureHelper.produced(this, 1L);
                }
                else {
                    this.cancel();
                    this.downstream.onError(MissingBackpressureException.createDefault());
                }
            }
        }
        
        static final class DebounceInnerSubscriber<T, U> extends DisposableSubscriber<U>
        {
            final DebounceSubscriber<T, U> parent;
            final long index;
            final T value;
            boolean done;
            final AtomicBoolean once;
            
            DebounceInnerSubscriber(final DebounceSubscriber<T, U> parent, final long index, final T value) {
                this.once = new AtomicBoolean();
                this.parent = parent;
                this.index = index;
                this.value = value;
            }
            
            @Override
            public void onNext(final U t) {
                if (this.done) {
                    return;
                }
                this.done = true;
                this.cancel();
                this.emit();
            }
            
            void emit() {
                if (this.once.compareAndSet(false, true)) {
                    this.parent.emit(this.index, this.value);
                }
            }
            
            @Override
            public void onError(final Throwable t) {
                if (this.done) {
                    RxJavaPlugins.onError(t);
                    return;
                }
                this.done = true;
                this.parent.onError(t);
            }
            
            @Override
            public void onComplete() {
                if (this.done) {
                    return;
                }
                this.done = true;
                this.emit();
            }
        }
    }
}
