// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class MaybeTimeoutPublisher<T, U> extends AbstractMaybeWithUpstream<T, T>
{
    final Publisher<U> other;
    final MaybeSource<? extends T> fallback;
    
    public MaybeTimeoutPublisher(final MaybeSource<T> source, final Publisher<U> other, final MaybeSource<? extends T> fallback) {
        super(source);
        this.other = other;
        this.fallback = fallback;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        final TimeoutMainMaybeObserver<T, U> parent = new TimeoutMainMaybeObserver<T, U>(observer, this.fallback);
        observer.onSubscribe(parent);
        this.other.subscribe(parent.other);
        this.source.subscribe(parent);
    }
    
    static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = -5955289211445418871L;
        final MaybeObserver<? super T> downstream;
        final TimeoutOtherMaybeObserver<T, U> other;
        final MaybeSource<? extends T> fallback;
        final TimeoutFallbackMaybeObserver<T> otherObserver;
        
        TimeoutMainMaybeObserver(final MaybeObserver<? super T> actual, final MaybeSource<? extends T> fallback) {
            this.downstream = actual;
            this.other = new TimeoutOtherMaybeObserver<T, U>(this);
            this.fallback = fallback;
            this.otherObserver = ((fallback != null) ? new TimeoutFallbackMaybeObserver<T>(actual) : null);
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
            SubscriptionHelper.cancel(this.other);
            final TimeoutFallbackMaybeObserver<T> oo = this.otherObserver;
            if (oo != null) {
                DisposableHelper.dispose(oo);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onSuccess(final T value) {
            SubscriptionHelper.cancel(this.other);
            if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onSuccess(value);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            SubscriptionHelper.cancel(this.other);
            if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onComplete();
            }
        }
        
        public void otherError(final Throwable e) {
            if (DisposableHelper.dispose(this)) {
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        public void otherComplete() {
            if (DisposableHelper.dispose(this)) {
                if (this.fallback == null) {
                    this.downstream.onError(new TimeoutException());
                }
                else {
                    this.fallback.subscribe(this.otherObserver);
                }
            }
        }
    }
    
    static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<Object>
    {
        private static final long serialVersionUID = 8663801314800248617L;
        final TimeoutMainMaybeObserver<T, U> parent;
        
        TimeoutOtherMaybeObserver(final TimeoutMainMaybeObserver<T, U> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object value) {
            this.get().cancel();
            this.parent.otherComplete();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.parent.otherError(e);
        }
        
        @Override
        public void onComplete() {
            this.parent.otherComplete();
        }
    }
    
    static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>
    {
        private static final long serialVersionUID = 8663801314800248617L;
        final MaybeObserver<? super T> downstream;
        
        TimeoutFallbackMaybeObserver(final MaybeObserver<? super T> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}
