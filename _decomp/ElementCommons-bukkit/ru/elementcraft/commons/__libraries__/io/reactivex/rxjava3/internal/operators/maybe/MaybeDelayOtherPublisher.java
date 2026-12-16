// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class MaybeDelayOtherPublisher<T, U> extends AbstractMaybeWithUpstream<T, T>
{
    final Publisher<U> other;
    
    public MaybeDelayOtherPublisher(final MaybeSource<T> source, final Publisher<U> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new DelayMaybeObserver<Object, Object>(observer, this.other));
    }
    
    static final class DelayMaybeObserver<T, U> implements MaybeObserver<T>, Disposable
    {
        final OtherSubscriber<T> other;
        final Publisher<U> otherSource;
        Disposable upstream;
        
        DelayMaybeObserver(final MaybeObserver<? super T> actual, final Publisher<U> otherSource) {
            this.other = new OtherSubscriber<T>(actual);
            this.otherSource = otherSource;
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
            SubscriptionHelper.cancel(this.other);
        }
        
        @Override
        public boolean isDisposed() {
            return this.other.get() == SubscriptionHelper.CANCELLED;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.other.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            this.upstream = DisposableHelper.DISPOSED;
            this.other.value = value;
            this.subscribeNext();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.upstream = DisposableHelper.DISPOSED;
            this.other.error = e;
            this.subscribeNext();
        }
        
        @Override
        public void onComplete() {
            this.upstream = DisposableHelper.DISPOSED;
            this.subscribeNext();
        }
        
        void subscribeNext() {
            this.otherSource.subscribe(this.other);
        }
    }
    
    static final class OtherSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<Object>
    {
        private static final long serialVersionUID = -1215060610805418006L;
        final MaybeObserver<? super T> downstream;
        T value;
        Throwable error;
        
        OtherSubscriber(final MaybeObserver<? super T> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object t) {
            final Subscription s = this.get();
            if (s != SubscriptionHelper.CANCELLED) {
                this.lazySet(SubscriptionHelper.CANCELLED);
                s.cancel();
                this.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final Throwable e = this.error;
            if (e == null) {
                this.downstream.onError(t);
            }
            else {
                this.downstream.onError(new CompositeException(new Throwable[] { e, t }));
            }
        }
        
        @Override
        public void onComplete() {
            final Throwable e = this.error;
            if (e != null) {
                this.downstream.onError(e);
            }
            else {
                final T v = this.value;
                if (v != null) {
                    this.downstream.onSuccess(v);
                }
                else {
                    this.downstream.onComplete();
                }
            }
        }
    }
}
