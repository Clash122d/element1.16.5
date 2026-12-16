// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;

public final class FlowableMergeWithCompletable<T> extends AbstractFlowableWithUpstream<T, T>
{
    final CompletableSource other;
    
    public FlowableMergeWithCompletable(final Flowable<T> source, final CompletableSource other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> subscriber) {
        final MergeWithSubscriber<T> parent = new MergeWithSubscriber<T>(subscriber);
        subscriber.onSubscribe(parent);
        this.source.subscribe((FlowableSubscriber<? super T>)parent);
        this.other.subscribe(parent.otherObserver);
    }
    
    static final class MergeWithSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -4592979584110982903L;
        final Subscriber<? super T> downstream;
        final AtomicReference<Subscription> mainSubscription;
        final OtherObserver otherObserver;
        final AtomicThrowable errors;
        final AtomicLong requested;
        volatile boolean mainDone;
        volatile boolean otherDone;
        
        MergeWithSubscriber(final Subscriber<? super T> downstream) {
            this.downstream = downstream;
            this.mainSubscription = new AtomicReference<Subscription>();
            this.otherObserver = new OtherObserver(this);
            this.errors = new AtomicThrowable();
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.mainSubscription, this.requested, s);
        }
        
        @Override
        public void onNext(final T t) {
            HalfSerializer.onNext(this.downstream, t, this, this.errors);
        }
        
        @Override
        public void onError(final Throwable ex) {
            DisposableHelper.dispose(this.otherObserver);
            HalfSerializer.onError(this.downstream, ex, this, this.errors);
        }
        
        @Override
        public void onComplete() {
            this.mainDone = true;
            if (this.otherDone) {
                HalfSerializer.onComplete(this.downstream, this, this.errors);
            }
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this.mainSubscription, this.requested, n);
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.mainSubscription);
            DisposableHelper.dispose(this.otherObserver);
            this.errors.tryTerminateAndReport();
        }
        
        void otherError(final Throwable ex) {
            SubscriptionHelper.cancel(this.mainSubscription);
            HalfSerializer.onError(this.downstream, ex, this, this.errors);
        }
        
        void otherComplete() {
            this.otherDone = true;
            if (this.mainDone) {
                HalfSerializer.onComplete(this.downstream, this, this.errors);
            }
        }
        
        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver
        {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithSubscriber<?> parent;
            
            OtherObserver(final MergeWithSubscriber<?> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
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
    }
}
