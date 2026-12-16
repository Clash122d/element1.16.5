// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;

public final class FlowableDoFinally<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Action onFinally;
    
    public FlowableDoFinally(final Flowable<T> source, final Action onFinally) {
        super(source);
        this.onFinally = onFinally;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        if (s instanceof ConditionalSubscriber) {
            this.source.subscribe(new DoFinallyConditionalSubscriber<Object>((ConditionalSubscriber)s, this.onFinally));
        }
        else {
            this.source.subscribe(new DoFinallySubscriber<Object>((Subscriber<? super T>)s, this.onFinally));
        }
    }
    
    static final class DoFinallySubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = 4109457741734051389L;
        final Subscriber<? super T> downstream;
        final Action onFinally;
        Subscription upstream;
        QueueSubscription<T> qs;
        boolean syncFused;
        
        DoFinallySubscriber(final Subscriber<? super T> actual, final Action onFinally) {
            this.downstream = actual;
            this.onFinally = onFinally;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                if (s instanceof QueueSubscription) {
                    this.qs = (QueueSubscription)s;
                }
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
            this.runFinally();
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
            this.runFinally();
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
            this.runFinally();
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public int requestFusion(final int mode) {
            final QueueSubscription<T> qs = this.qs;
            if (qs != null && (mode & 0x4) == 0x0) {
                final int m = qs.requestFusion(mode);
                if (m != 0) {
                    this.syncFused = (m == 1);
                }
                return m;
            }
            return 0;
        }
        
        @Override
        public void clear() {
            this.qs.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs.isEmpty();
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final T v = this.qs.poll();
            if (v == null && this.syncFused) {
                this.runFinally();
            }
            return v;
        }
        
        void runFinally() {
            if (this.compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    RxJavaPlugins.onError(ex);
                }
            }
        }
    }
    
    static final class DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements ConditionalSubscriber<T>
    {
        private static final long serialVersionUID = 4109457741734051389L;
        final ConditionalSubscriber<? super T> downstream;
        final Action onFinally;
        Subscription upstream;
        QueueSubscription<T> qs;
        boolean syncFused;
        
        DoFinallyConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Action onFinally) {
            this.downstream = actual;
            this.onFinally = onFinally;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                if (s instanceof QueueSubscription) {
                    this.qs = (QueueSubscription)s;
                }
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            return this.downstream.tryOnNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
            this.runFinally();
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
            this.runFinally();
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
            this.runFinally();
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public int requestFusion(final int mode) {
            final QueueSubscription<T> qs = this.qs;
            if (qs != null && (mode & 0x4) == 0x0) {
                final int m = qs.requestFusion(mode);
                if (m != 0) {
                    this.syncFused = (m == 1);
                }
                return m;
            }
            return 0;
        }
        
        @Override
        public void clear() {
            this.qs.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs.isEmpty();
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final T v = this.qs.poll();
            if (v == null && this.syncFused) {
                this.runFinally();
            }
            return v;
        }
        
        void runFinally() {
            if (this.compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    RxJavaPlugins.onError(ex);
                }
            }
        }
    }
}
