// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class FlowableSubscribeOn<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Scheduler scheduler;
    final boolean nonScheduledRequests;
    
    public FlowableSubscribeOn(final Flowable<T> source, final Scheduler scheduler, final boolean nonScheduledRequests) {
        super(source);
        this.scheduler = scheduler;
        this.nonScheduledRequests = nonScheduledRequests;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        final Scheduler.Worker w = this.scheduler.createWorker();
        final SubscribeOnSubscriber<T> sos = new SubscribeOnSubscriber<T>(s, w, (Publisher<T>)this.source, this.nonScheduledRequests);
        s.onSubscribe(sos);
        w.schedule(sos);
    }
    
    static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = 8094547886072529208L;
        final Subscriber<? super T> downstream;
        final Scheduler.Worker worker;
        final AtomicReference<Subscription> upstream;
        final AtomicLong requested;
        final boolean nonScheduledRequests;
        Publisher<T> source;
        
        SubscribeOnSubscriber(final Subscriber<? super T> actual, final Scheduler.Worker worker, final Publisher<T> source, final boolean requestOn) {
            this.downstream = actual;
            this.worker = worker;
            this.source = source;
            this.upstream = new AtomicReference<Subscription>();
            this.requested = new AtomicLong();
            this.nonScheduledRequests = !requestOn;
        }
        
        @Override
        public void run() {
            this.lazySet(Thread.currentThread());
            final Publisher<T> src = this.source;
            this.source = null;
            src.subscribe(this);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this.upstream, s)) {
                final long r = this.requested.getAndSet(0L);
                if (r != 0L) {
                    this.requestUpstream(r, s);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
            this.worker.dispose();
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                Subscription s = this.upstream.get();
                if (s != null) {
                    this.requestUpstream(n, s);
                }
                else {
                    BackpressureHelper.add(this.requested, n);
                    s = this.upstream.get();
                    if (s != null) {
                        final long r = this.requested.getAndSet(0L);
                        if (r != 0L) {
                            this.requestUpstream(r, s);
                        }
                    }
                }
            }
        }
        
        void requestUpstream(final long n, final Subscription s) {
            if (this.nonScheduledRequests || Thread.currentThread() == this.get()) {
                s.request(n);
            }
            else {
                this.worker.schedule(new Request(s, n));
            }
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }
        
        static final class Request implements Runnable
        {
            final Subscription upstream;
            final long n;
            
            Request(final Subscription s, final long n) {
                this.upstream = s;
                this.n = n;
            }
            
            @Override
            public void run() {
                this.upstream.request(this.n);
            }
        }
    }
}
