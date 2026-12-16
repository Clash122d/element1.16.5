// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableConcatArray<T> extends Flowable<T>
{
    final Publisher<? extends T>[] sources;
    final boolean delayError;
    
    public FlowableConcatArray(final Publisher<? extends T>[] sources, final boolean delayError) {
        this.sources = sources;
        this.delayError = delayError;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final ConcatArraySubscriber<T> parent = new ConcatArraySubscriber<T>(this.sources, this.delayError, s);
        s.onSubscribe(parent);
        parent.onComplete();
    }
    
    static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -8158322871608889516L;
        final Subscriber<? super T> downstream;
        final Publisher<? extends T>[] sources;
        final boolean delayError;
        final AtomicInteger wip;
        int index;
        List<Throwable> errors;
        long produced;
        
        ConcatArraySubscriber(final Publisher<? extends T>[] sources, final boolean delayError, final Subscriber<? super T> downstream) {
            super(false);
            this.downstream = downstream;
            this.sources = sources;
            this.delayError = delayError;
            this.wip = new AtomicInteger();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.setSubscription(s);
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.delayError) {
                List<Throwable> list = this.errors;
                if (list == null) {
                    list = new ArrayList<Throwable>(this.sources.length - this.index + 1);
                    this.errors = list;
                }
                list.add(t);
                this.onComplete();
            }
            else {
                this.downstream.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.wip.getAndIncrement() == 0) {
                final Publisher<? extends T>[] sources = this.sources;
                final int n = sources.length;
                int i = this.index;
                while (i != n) {
                    final Publisher<? extends T> p = sources[i];
                    if (p == null) {
                        final Throwable ex = new NullPointerException("A Publisher entry is null");
                        if (!this.delayError) {
                            this.downstream.onError(ex);
                            return;
                        }
                        List<Throwable> list = this.errors;
                        if (list == null) {
                            list = new ArrayList<Throwable>(n - i + 1);
                            this.errors = list;
                        }
                        list.add(ex);
                        ++i;
                    }
                    else {
                        final long r = this.produced;
                        if (r != 0L) {
                            this.produced = 0L;
                            this.produced(r);
                        }
                        p.subscribe(this);
                        this.index = ++i;
                        if (this.wip.decrementAndGet() == 0) {
                            return;
                        }
                        continue;
                    }
                }
                final List<Throwable> list2 = this.errors;
                if (list2 != null) {
                    if (list2.size() == 1) {
                        this.downstream.onError(list2.get(0));
                    }
                    else {
                        this.downstream.onError(new CompositeException(list2));
                    }
                }
                else {
                    this.downstream.onComplete();
                }
            }
        }
    }
}
