// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.QueueDrainHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowablePublishMulticast<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final Function<? super Flowable<T>, ? extends Publisher<? extends R>> selector;
    final int prefetch;
    final boolean delayError;
    
    public FlowablePublishMulticast(final Flowable<T> source, final Function<? super Flowable<T>, ? extends Publisher<? extends R>> selector, final int prefetch, final boolean delayError) {
        super(source);
        this.selector = selector;
        this.prefetch = prefetch;
        this.delayError = delayError;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        final MulticastProcessor<T> mp = new MulticastProcessor<T>(this.prefetch, this.delayError);
        Publisher<? extends R> other;
        try {
            other = Objects.requireNonNull((Publisher<? extends R>)this.selector.apply(mp), "selector returned a null Publisher");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptySubscription.error(ex, s);
            return;
        }
        final OutputCanceller<R> out = new OutputCanceller<R>(s, mp);
        other.subscribe(out);
        this.source.subscribe(mp);
    }
    
    static final class OutputCanceller<R> implements FlowableSubscriber<R>, Subscription
    {
        final Subscriber<? super R> downstream;
        final MulticastProcessor<?> processor;
        Subscription upstream;
        
        OutputCanceller(final Subscriber<? super R> actual, final MulticastProcessor<?> processor) {
            this.downstream = actual;
            this.processor = processor;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final R t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
            this.processor.dispose();
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
            this.processor.dispose();
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
            this.processor.dispose();
        }
    }
    
    static final class MulticastProcessor<T> extends Flowable<T> implements FlowableSubscriber<T>
    {
        static final MulticastSubscription[] EMPTY;
        static final MulticastSubscription[] TERMINATED;
        final AtomicInteger wip;
        final AtomicReference<MulticastSubscription<T>[]> subscribers;
        final int prefetch;
        final int limit;
        final boolean delayError;
        final AtomicReference<Subscription> upstream;
        volatile SimpleQueue<T> queue;
        int sourceMode;
        volatile boolean done;
        Throwable error;
        int consumed;
        
        MulticastProcessor(final int prefetch, final boolean delayError) {
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
            this.delayError = delayError;
            this.wip = new AtomicInteger();
            this.upstream = new AtomicReference<Subscription>();
            this.subscribers = new AtomicReference<MulticastSubscription<T>[]>(MulticastProcessor.EMPTY);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this.upstream, s)) {
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                    final int m = qs.requestFusion(3);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qs;
                        QueueDrainHelper.request(s, this.prefetch);
                        return;
                    }
                }
                this.queue = QueueDrainHelper.createQueue(this.prefetch);
                QueueDrainHelper.request(s, this.prefetch);
            }
        }
        
        void dispose() {
            if (!this.done) {
                SubscriptionHelper.cancel(this.upstream);
                if (this.wip.getAndIncrement() == 0) {
                    final SimpleQueue<T> q = this.queue;
                    if (q != null) {
                        q.clear();
                    }
                }
            }
        }
        
        boolean isDisposed() {
            return this.upstream.get() == SubscriptionHelper.CANCELLED;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 0 && !this.queue.offer(t)) {
                this.upstream.get().cancel();
                this.onError(MissingBackpressureException.createDefault());
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.drain();
            }
        }
        
        boolean add(final MulticastSubscription<T> s) {
            while (true) {
                final MulticastSubscription<T>[] current = this.subscribers.get();
                if (current == MulticastProcessor.TERMINATED) {
                    return false;
                }
                final int n = current.length;
                final MulticastSubscription<T>[] next = new MulticastSubscription[n + 1];
                System.arraycopy(current, 0, next, 0, n);
                next[n] = s;
                if (this.subscribers.compareAndSet(current, next)) {
                    return true;
                }
            }
        }
        
        void remove(final MulticastSubscription<T> s) {
            while (true) {
                final MulticastSubscription<T>[] current = this.subscribers.get();
                final int n = current.length;
                if (n == 0) {
                    return;
                }
                int j = -1;
                for (int i = 0; i < n; ++i) {
                    if (current[i] == s) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                MulticastSubscription<T>[] next;
                if (n == 1) {
                    next = MulticastProcessor.EMPTY;
                }
                else {
                    next = new MulticastSubscription[n - 1];
                    System.arraycopy(current, 0, next, 0, j);
                    System.arraycopy(current, j + 1, next, j, n - j - 1);
                }
                if (this.subscribers.compareAndSet(current, next)) {
                    return;
                }
            }
        }
        
        @Override
        protected void subscribeActual(final Subscriber<? super T> s) {
            final MulticastSubscription<T> ms = new MulticastSubscription<T>(s, this);
            s.onSubscribe(ms);
            if (this.add(ms)) {
                if (ms.isCancelled()) {
                    this.remove(ms);
                    return;
                }
                this.drain();
            }
            else {
                final Throwable ex = this.error;
                if (ex != null) {
                    s.onError(ex);
                }
                else {
                    s.onComplete();
                }
            }
        }
        
        void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            SimpleQueue<T> q = this.queue;
            int upstreamConsumed = this.consumed;
            final int localLimit = this.limit;
            final boolean canRequest = this.sourceMode != 1;
            final AtomicReference<MulticastSubscription<T>[]> subs = this.subscribers;
            MulticastSubscription<T>[] array = subs.get();
        Label_0060:
            while (true) {
                int n = array.length;
                if (q != null && n != 0) {
                    long r = Long.MAX_VALUE;
                    for (final MulticastSubscription<T> ms : array) {
                        final long u = ms.get() - ms.emitted;
                        if (u != Long.MIN_VALUE) {
                            if (r > u) {
                                r = u;
                            }
                        }
                        else {
                            --n;
                        }
                    }
                    if (n == 0) {
                        r = 0L;
                    }
                    while (r != 0L) {
                        if (this.isDisposed()) {
                            q.clear();
                            return;
                        }
                        final boolean d = this.done;
                        if (d && !this.delayError) {
                            final Throwable ex = this.error;
                            if (ex != null) {
                                this.errorAll(ex);
                                return;
                            }
                        }
                        T v;
                        try {
                            v = q.poll();
                        }
                        catch (final Throwable ex2) {
                            Exceptions.throwIfFatal(ex2);
                            SubscriptionHelper.cancel(this.upstream);
                            this.errorAll(ex2);
                            return;
                        }
                        final boolean empty = v == null;
                        if (d && empty) {
                            final Throwable ex3 = this.error;
                            if (ex3 != null) {
                                this.errorAll(ex3);
                            }
                            else {
                                this.completeAll();
                            }
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        boolean subscribersChange = false;
                        for (final MulticastSubscription<T> ms2 : array) {
                            final long msr = ms2.get();
                            if (msr != Long.MIN_VALUE) {
                                if (msr != Long.MAX_VALUE) {
                                    final MulticastSubscription<T> multicastSubscription = ms2;
                                    ++multicastSubscription.emitted;
                                }
                                ms2.downstream.onNext(v);
                            }
                            else {
                                subscribersChange = true;
                            }
                        }
                        --r;
                        if (canRequest && ++upstreamConsumed == localLimit) {
                            upstreamConsumed = 0;
                            this.upstream.get().request(localLimit);
                        }
                        final MulticastSubscription<T>[] freshArray = subs.get();
                        if (subscribersChange || freshArray != array) {
                            array = freshArray;
                            continue Label_0060;
                        }
                    }
                    if (r == 0L) {
                        if (this.isDisposed()) {
                            q.clear();
                            return;
                        }
                        final boolean d = this.done;
                        if (d && !this.delayError) {
                            final Throwable ex = this.error;
                            if (ex != null) {
                                this.errorAll(ex);
                                return;
                            }
                        }
                        if (d && q.isEmpty()) {
                            final Throwable ex = this.error;
                            if (ex != null) {
                                this.errorAll(ex);
                            }
                            else {
                                this.completeAll();
                            }
                            return;
                        }
                    }
                }
                this.consumed = upstreamConsumed;
                missed = this.wip.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
                if (q == null) {
                    q = this.queue;
                }
                array = subs.get();
            }
        }
        
        void errorAll(final Throwable ex) {
            for (final MulticastSubscription<T> ms : this.subscribers.getAndSet(MulticastProcessor.TERMINATED)) {
                if (ms.get() != Long.MIN_VALUE) {
                    ms.downstream.onError(ex);
                }
            }
        }
        
        void completeAll() {
            for (final MulticastSubscription<T> ms : this.subscribers.getAndSet(MulticastProcessor.TERMINATED)) {
                if (ms.get() != Long.MIN_VALUE) {
                    ms.downstream.onComplete();
                }
            }
        }
        
        static {
            EMPTY = new MulticastSubscription[0];
            TERMINATED = new MulticastSubscription[0];
        }
    }
    
    static final class MulticastSubscription<T> extends AtomicLong implements Subscription
    {
        private static final long serialVersionUID = 8664815189257569791L;
        final Subscriber<? super T> downstream;
        final MulticastProcessor<T> parent;
        long emitted;
        
        MulticastSubscription(final Subscriber<? super T> actual, final MulticastProcessor<T> parent) {
            this.downstream = actual;
            this.parent = parent;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.addCancel(this, n);
                this.parent.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                this.parent.drain();
            }
        }
        
        public boolean isCancelled() {
            return this.get() == Long.MIN_VALUE;
        }
    }
}
