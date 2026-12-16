// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableConcat extends Completable
{
    final Publisher<? extends CompletableSource> sources;
    final int prefetch;
    
    public CompletableConcat(final Publisher<? extends CompletableSource> sources, final int prefetch) {
        this.sources = sources;
        this.prefetch = prefetch;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        this.sources.subscribe(new CompletableConcatSubscriber(observer, this.prefetch));
    }
    
    static final class CompletableConcatSubscriber extends AtomicInteger implements FlowableSubscriber<CompletableSource>, Disposable
    {
        private static final long serialVersionUID = 9032184911934499404L;
        final CompletableObserver downstream;
        final int prefetch;
        final int limit;
        final ConcatInnerObserver inner;
        final AtomicBoolean once;
        int sourceFused;
        int consumed;
        SimpleQueue<CompletableSource> queue;
        Subscription upstream;
        volatile boolean done;
        volatile boolean active;
        
        CompletableConcatSubscriber(final CompletableObserver actual, final int prefetch) {
            this.downstream = actual;
            this.prefetch = prefetch;
            this.inner = new ConcatInnerObserver(this);
            this.once = new AtomicBoolean();
            this.limit = prefetch - (prefetch >> 2);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                final long r = (this.prefetch == Integer.MAX_VALUE) ? Long.MAX_VALUE : this.prefetch;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<CompletableSource> qs = (QueueSubscription<CompletableSource>)s;
                    final int m = qs.requestFusion(3);
                    if (m == 1) {
                        this.sourceFused = m;
                        this.queue = qs;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceFused = m;
                        this.queue = qs;
                        this.downstream.onSubscribe(this);
                        s.request(r);
                        return;
                    }
                }
                if (this.prefetch == Integer.MAX_VALUE) {
                    this.queue = new SpscLinkedArrayQueue<CompletableSource>(Flowable.bufferSize());
                }
                else {
                    this.queue = new SpscArrayQueue<CompletableSource>(this.prefetch);
                }
                this.downstream.onSubscribe(this);
                s.request(r);
            }
        }
        
        @Override
        public void onNext(final CompletableSource t) {
            if (this.sourceFused == 0 && !this.queue.offer(t)) {
                this.onError(new QueueOverflowException());
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.inner);
                this.downstream.onError(t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void dispose() {
            this.upstream.cancel();
            DisposableHelper.dispose(this.inner);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.inner.get());
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            while (!this.isDisposed()) {
                if (!this.active) {
                    final boolean d = this.done;
                    CompletableSource cs;
                    try {
                        cs = this.queue.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.innerError(ex);
                        return;
                    }
                    final boolean empty = cs == null;
                    if (d && empty) {
                        this.downstream.onComplete();
                        return;
                    }
                    if (!empty) {
                        this.active = true;
                        cs.subscribe(this.inner);
                        this.request();
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
        }
        
        void request() {
            if (this.sourceFused != 1) {
                final int p = this.consumed + 1;
                if (p == this.limit) {
                    this.consumed = 0;
                    this.upstream.request(p);
                }
                else {
                    this.consumed = p;
                }
            }
        }
        
        void innerError(final Throwable e) {
            if (this.once.compareAndSet(false, true)) {
                this.upstream.cancel();
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        void innerComplete() {
            this.active = false;
            this.drain();
        }
        
        static final class ConcatInnerObserver extends AtomicReference<Disposable> implements CompletableObserver
        {
            private static final long serialVersionUID = -5454794857847146511L;
            final CompletableConcatSubscriber parent;
            
            ConcatInnerObserver(final CompletableConcatSubscriber parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.replace(this, d);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.innerError(e);
            }
            
            @Override
            public void onComplete() {
                this.parent.innerComplete();
            }
        }
    }
}
