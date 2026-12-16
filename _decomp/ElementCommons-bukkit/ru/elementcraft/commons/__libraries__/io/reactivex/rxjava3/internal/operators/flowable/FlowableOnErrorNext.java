// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableOnErrorNext<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Function<? super Throwable, ? extends Publisher<? extends T>> nextSupplier;
    
    public FlowableOnErrorNext(final Flowable<T> source, final Function<? super Throwable, ? extends Publisher<? extends T>> nextSupplier) {
        super(source);
        this.nextSupplier = nextSupplier;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final OnErrorNextSubscriber<T> parent = new OnErrorNextSubscriber<T>(s, this.nextSupplier);
        s.onSubscribe(parent);
        this.source.subscribe((FlowableSubscriber<? super T>)parent);
    }
    
    static final class OnErrorNextSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = 4063763155303814625L;
        final Subscriber<? super T> downstream;
        final Function<? super Throwable, ? extends Publisher<? extends T>> nextSupplier;
        boolean once;
        boolean done;
        long produced;
        
        OnErrorNextSubscriber(final Subscriber<? super T> actual, final Function<? super Throwable, ? extends Publisher<? extends T>> nextSupplier) {
            super(false);
            this.downstream = actual;
            this.nextSupplier = nextSupplier;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.setSubscription(s);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (!this.once) {
                ++this.produced;
            }
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.once) {
                this.once = true;
                Publisher<? extends T> p;
                try {
                    p = Objects.requireNonNull((Publisher<? extends T>)this.nextSupplier.apply(t), "The nextSupplier returned a null Publisher");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.downstream.onError(new CompositeException(new Throwable[] { t, e }));
                    return;
                }
                final long mainProduced = this.produced;
                if (mainProduced != 0L) {
                    this.produced(mainProduced);
                }
                p.subscribe(this);
                return;
            }
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.once = true;
            this.downstream.onComplete();
        }
    }
}
