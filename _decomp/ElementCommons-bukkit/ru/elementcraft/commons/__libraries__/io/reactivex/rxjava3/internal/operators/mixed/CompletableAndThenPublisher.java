// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class CompletableAndThenPublisher<R> extends Flowable<R>
{
    final CompletableSource source;
    final Publisher<? extends R> other;
    
    public CompletableAndThenPublisher(final CompletableSource source, final Publisher<? extends R> other) {
        this.source = source;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe(new AndThenPublisherSubscriber<Object>(s, this.other));
    }
    
    static final class AndThenPublisherSubscriber<R> extends AtomicReference<Subscription> implements FlowableSubscriber<R>, CompletableObserver, Subscription
    {
        private static final long serialVersionUID = -8948264376121066672L;
        final Subscriber<? super R> downstream;
        Publisher<? extends R> other;
        Disposable upstream;
        final AtomicLong requested;
        
        AndThenPublisherSubscriber(final Subscriber<? super R> downstream, final Publisher<? extends R> other) {
            this.downstream = downstream;
            this.other = other;
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onNext(final R t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final Publisher<? extends R> p = this.other;
            if (p == null) {
                this.downstream.onComplete();
            }
            else {
                this.other = null;
                p.subscribe(this);
            }
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this, this.requested, n);
        }
        
        @Override
        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, s);
        }
    }
}
