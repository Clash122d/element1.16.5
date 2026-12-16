// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableCombineLatest<T, R> extends Flowable<R>
{
    @Nullable
    final Publisher<? extends T>[] array;
    @Nullable
    final Iterable<? extends Publisher<? extends T>> iterable;
    final Function<? super Object[], ? extends R> combiner;
    final int bufferSize;
    final boolean delayErrors;
    
    public FlowableCombineLatest(@NonNull final Publisher<? extends T>[] array, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize, final boolean delayErrors) {
        this.array = array;
        this.iterable = null;
        this.combiner = combiner;
        this.bufferSize = bufferSize;
        this.delayErrors = delayErrors;
    }
    
    public FlowableCombineLatest(@NonNull final Iterable<? extends Publisher<? extends T>> iterable, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize, final boolean delayErrors) {
        this.array = null;
        this.iterable = iterable;
        this.combiner = combiner;
        this.bufferSize = bufferSize;
        this.delayErrors = delayErrors;
    }
    
    public void subscribeActual(final Subscriber<? super R> s) {
        Publisher<? extends T>[] sources = this.array;
        int count = 0;
        Label_0117: {
            if (sources == null) {
                count = 0;
                sources = new Publisher[8];
                try {
                    for (final Publisher<? extends T> p : this.iterable) {
                        if (count == sources.length) {
                            final Publisher<? extends T>[] b = new Publisher[count + (count >> 2)];
                            System.arraycopy(sources, 0, b, 0, count);
                            sources = b;
                        }
                        sources[count++] = Objects.requireNonNull(p, "The Iterator returned a null Publisher");
                    }
                    break Label_0117;
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    EmptySubscription.error(ex, s);
                    return;
                }
            }
            count = sources.length;
        }
        if (count == 0) {
            EmptySubscription.complete(s);
            return;
        }
        if (count == 1) {
            sources[0].subscribe(new FlowableMap.MapSubscriber<Object, Object>(s, new SingletonArrayFunc()));
            return;
        }
        final CombineLatestCoordinator<T, R> coordinator = new CombineLatestCoordinator<T, R>(s, this.combiner, count, this.bufferSize, this.delayErrors);
        s.onSubscribe(coordinator);
        coordinator.subscribe(sources, count);
    }
    
    static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R>
    {
        private static final long serialVersionUID = -5082275438355852221L;
        final Subscriber<? super R> downstream;
        final Function<? super Object[], ? extends R> combiner;
        final CombineLatestInnerSubscriber<T>[] subscribers;
        final SpscLinkedArrayQueue<Object> queue;
        final Object[] latest;
        final boolean delayErrors;
        boolean outputFused;
        int nonEmptySources;
        int completedSources;
        volatile boolean cancelled;
        final AtomicLong requested;
        volatile boolean done;
        final AtomicThrowable error;
        
        CombineLatestCoordinator(final Subscriber<? super R> actual, final Function<? super Object[], ? extends R> combiner, final int n, final int bufferSize, final boolean delayErrors) {
            this.downstream = actual;
            this.combiner = combiner;
            final CombineLatestInnerSubscriber<T>[] a = new CombineLatestInnerSubscriber[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new CombineLatestInnerSubscriber<T>(this, i, bufferSize);
            }
            this.subscribers = a;
            this.latest = new Object[n];
            this.queue = new SpscLinkedArrayQueue<Object>(bufferSize);
            this.requested = new AtomicLong();
            this.error = new AtomicThrowable();
            this.delayErrors = delayErrors;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.cancelAll();
            this.drain();
        }
        
        void subscribe(final Publisher<? extends T>[] sources, final int n) {
            final CombineLatestInnerSubscriber<T>[] a = this.subscribers;
            for (int i = 0; i < n; ++i) {
                if (this.done || this.cancelled) {
                    return;
                }
                sources[i].subscribe(a[i]);
            }
        }
        
        void innerValue(final int index, final T value) {
            boolean replenishInsteadOfDrain;
            synchronized (this) {
                final Object[] os = this.latest;
                int localNonEmptySources = this.nonEmptySources;
                if (os[index] == null) {
                    ++localNonEmptySources;
                    this.nonEmptySources = localNonEmptySources;
                }
                os[index] = value;
                if (os.length == localNonEmptySources) {
                    this.queue.offer(this.subscribers[index], os.clone());
                    replenishInsteadOfDrain = false;
                }
                else {
                    replenishInsteadOfDrain = true;
                }
            }
            if (replenishInsteadOfDrain) {
                this.subscribers[index].requestOne();
            }
            else {
                this.drain();
            }
        }
        
        void innerComplete(final int index) {
            synchronized (this) {
                final Object[] os = this.latest;
                if (os[index] != null) {
                    final int localCompletedSources = this.completedSources + 1;
                    if (localCompletedSources != os.length) {
                        this.completedSources = localCompletedSources;
                        return;
                    }
                    this.done = true;
                }
                else {
                    this.done = true;
                }
            }
            this.drain();
        }
        
        void innerError(final int index, final Throwable e) {
            if (ExceptionHelper.addThrowable(this.error, e)) {
                if (!this.delayErrors) {
                    this.cancelAll();
                    this.done = true;
                    this.drain();
                }
                else {
                    this.innerComplete(index);
                }
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        void drainOutput() {
            final Subscriber<? super R> a = this.downstream;
            final SpscLinkedArrayQueue<Object> q = this.queue;
            int missed = 1;
            while (!this.cancelled) {
                final Throwable ex = this.error.get();
                if (ex != null) {
                    q.clear();
                    a.onError(ex);
                    return;
                }
                final boolean d = this.done;
                final boolean empty = q.isEmpty();
                if (!empty) {
                    a.onNext(null);
                }
                if (d && empty) {
                    a.onComplete();
                    return;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
            q.clear();
        }
        
        void drainAsync() {
            final Subscriber<? super R> a = this.downstream;
            final SpscLinkedArrayQueue<Object> q = this.queue;
            int missed = 1;
            while (true) {
                long r;
                long e;
                for (r = this.requested.get(), e = 0L; e != r; ++e) {
                    final boolean d = this.done;
                    final Object v = q.poll();
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a, q)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    final T[] va = q.poll();
                    R w;
                    try {
                        w = Objects.requireNonNull((R)this.combiner.apply(va), "The combiner returned a null value");
                    }
                    catch (Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.cancelAll();
                        ExceptionHelper.addThrowable(this.error, ex);
                        ex = ExceptionHelper.terminate(this.error);
                        a.onError(ex);
                        return;
                    }
                    a.onNext(w);
                    ((CombineLatestInnerSubscriber)v).requestOne();
                }
                if (e == r && this.checkTerminated(this.done, q.isEmpty(), a, q)) {
                    return;
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    this.requested.addAndGet(-e);
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            if (this.outputFused) {
                this.drainOutput();
            }
            else {
                this.drainAsync();
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final SpscLinkedArrayQueue<?> q) {
            if (this.cancelled) {
                this.cancelAll();
                q.clear();
                this.error.tryTerminateAndReport();
                return true;
            }
            if (d) {
                if (this.delayErrors) {
                    if (empty) {
                        this.cancelAll();
                        this.error.tryTerminateConsumer(a);
                        return true;
                    }
                }
                else {
                    final Throwable e = ExceptionHelper.terminate(this.error);
                    if (e != null && e != ExceptionHelper.TERMINATED) {
                        this.cancelAll();
                        q.clear();
                        a.onError(e);
                        return true;
                    }
                    if (empty) {
                        this.cancelAll();
                        a.onComplete();
                        return true;
                    }
                }
            }
            return false;
        }
        
        void cancelAll() {
            for (final CombineLatestInnerSubscriber<T> inner : this.subscribers) {
                inner.cancel();
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = requestedMode & 0x2;
            this.outputFused = (m != 0);
            return m;
        }
        
        @Nullable
        @Override
        public R poll() throws Throwable {
            final Object e = this.queue.poll();
            if (e == null) {
                return null;
            }
            final T[] a = this.queue.poll();
            final R r = Objects.requireNonNull((R)this.combiner.apply(a), "The combiner returned a null value");
            ((CombineLatestInnerSubscriber)e).requestOne();
            return r;
        }
        
        @Override
        public void clear() {
            this.queue.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
    }
    
    static final class CombineLatestInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -8730235182291002949L;
        final CombineLatestCoordinator<T, ?> parent;
        final int index;
        final int prefetch;
        final int limit;
        int produced;
        
        CombineLatestInnerSubscriber(final CombineLatestCoordinator<T, ?> parent, final int index, final int prefetch) {
            this.parent = parent;
            this.index = index;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, this.prefetch);
        }
        
        @Override
        public void onNext(final T t) {
            this.parent.innerValue(this.index, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(this.index, t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }
        
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
        
        public void requestOne() {
            final int p = this.produced + 1;
            if (p == this.limit) {
                this.produced = 0;
                this.get().request(p);
            }
            else {
                this.produced = p;
            }
        }
    }
    
    final class SingletonArrayFunc implements Function<T, R>
    {
        @Override
        public R apply(final T t) throws Throwable {
            return (R)FlowableCombineLatest.this.combiner.apply(new Object[] { t });
        }
    }
}
