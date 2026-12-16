// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class FlowableOnBackpressureDrop<T> extends AbstractFlowableWithUpstream<T, T> implements Consumer<T>
{
    final Consumer<? super T> onDrop;
    
    public FlowableOnBackpressureDrop(final Flowable<T> source) {
        super(source);
        this.onDrop = this;
    }
    
    public FlowableOnBackpressureDrop(final Flowable<T> source, final Consumer<? super T> onDrop) {
        super(source);
        this.onDrop = onDrop;
    }
    
    @Override
    public void accept(final T t) {
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new BackpressureDropSubscriber<Object>((Subscriber<? super T>)s, (Consumer<? super T>)this.onDrop));
    }
    
    static final class BackpressureDropSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -6246093802440953054L;
        final Subscriber<? super T> downstream;
        final Consumer<? super T> onDrop;
        Subscription upstream;
        boolean done;
        
        BackpressureDropSubscriber(final Subscriber<? super T> actual, final Consumer<? super T> onDrop) {
            this.downstream = actual;
            this.onDrop = onDrop;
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
            final long r = this.get();
            if (r != 0L) {
                this.downstream.onNext(t);
                BackpressureHelper.produced(this, 1L);
            }
            else {
                try {
                    this.onDrop.accept(t);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.cancel();
                    this.onError(e);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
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
        }
    }
}
