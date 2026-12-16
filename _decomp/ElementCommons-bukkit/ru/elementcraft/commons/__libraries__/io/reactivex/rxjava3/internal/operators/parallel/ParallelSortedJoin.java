// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Comparator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class ParallelSortedJoin<T> extends Flowable<T>
{
    final ParallelFlowable<List<T>> source;
    final Comparator<? super T> comparator;
    
    public ParallelSortedJoin(final ParallelFlowable<List<T>> source, final Comparator<? super T> comparator) {
        this.source = source;
        this.comparator = comparator;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final SortedJoinSubscription<T> parent = new SortedJoinSubscription<T>(s, this.source.parallelism(), this.comparator);
        s.onSubscribe(parent);
        this.source.subscribe(parent.subscribers);
    }
    
    static final class SortedJoinSubscription<T> extends AtomicInteger implements Subscription
    {
        private static final long serialVersionUID = 3481980673745556697L;
        final Subscriber<? super T> downstream;
        final SortedJoinInnerSubscriber<T>[] subscribers;
        final List<T>[] lists;
        final int[] indexes;
        final Comparator<? super T> comparator;
        final AtomicLong requested;
        volatile boolean cancelled;
        final AtomicInteger remaining;
        final AtomicReference<Throwable> error;
        
        SortedJoinSubscription(final Subscriber<? super T> actual, final int n, final Comparator<? super T> comparator) {
            this.requested = new AtomicLong();
            this.remaining = new AtomicInteger();
            this.error = new AtomicReference<Throwable>();
            this.downstream = actual;
            this.comparator = comparator;
            final SortedJoinInnerSubscriber<T>[] s = new SortedJoinInnerSubscriber[n];
            for (int i = 0; i < n; ++i) {
                s[i] = new SortedJoinInnerSubscriber<T>(this, i);
            }
            this.subscribers = s;
            this.lists = new List[n];
            this.indexes = new int[n];
            this.remaining.lazySet(n);
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                if (this.remaining.get() == 0) {
                    this.drain();
                }
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.cancelAll();
                if (this.getAndIncrement() == 0) {
                    Arrays.fill(this.lists, null);
                }
            }
        }
        
        void cancelAll() {
            for (final SortedJoinInnerSubscriber<T> s : this.subscribers) {
                s.cancel();
            }
        }
        
        void innerNext(final List<T> value, final int index) {
            this.lists[index] = value;
            if (this.remaining.decrementAndGet() == 0) {
                this.drain();
            }
        }
        
        void innerError(final Throwable e) {
            if (this.error.compareAndSet(null, e)) {
                this.drain();
            }
            else if (e != this.error.get()) {
                RxJavaPlugins.onError(e);
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super T> a = this.downstream;
            final List<T>[] lists = this.lists;
            final int[] indexes = this.indexes;
            final int n = indexes.length;
            while (true) {
                long r;
                long e;
                for (r = this.requested.get(), e = 0L; e != r; ++e) {
                    if (this.cancelled) {
                        Arrays.fill(lists, null);
                        return;
                    }
                    final Throwable ex = this.error.get();
                    if (ex != null) {
                        this.cancelAll();
                        Arrays.fill(lists, null);
                        a.onError(ex);
                        return;
                    }
                    T min = null;
                    int minIndex = -1;
                    for (int i = 0; i < n; ++i) {
                        final List<T> list = lists[i];
                        final int index = indexes[i];
                        if (list.size() != index) {
                            if (min == null) {
                                min = list.get(index);
                                minIndex = i;
                            }
                            else {
                                final T b = list.get(index);
                                boolean smaller;
                                try {
                                    smaller = (this.comparator.compare((Object)min, (Object)b) > 0);
                                }
                                catch (final Throwable exc) {
                                    Exceptions.throwIfFatal(exc);
                                    this.cancelAll();
                                    Arrays.fill(lists, null);
                                    if (!this.error.compareAndSet(null, exc)) {
                                        RxJavaPlugins.onError(exc);
                                    }
                                    a.onError(this.error.get());
                                    return;
                                }
                                if (smaller) {
                                    min = b;
                                    minIndex = i;
                                }
                            }
                        }
                    }
                    if (min == null) {
                        Arrays.fill(lists, null);
                        a.onComplete();
                        return;
                    }
                    a.onNext(min);
                    final int[] array = indexes;
                    final int n2 = minIndex;
                    ++array[n2];
                }
                if (this.cancelled) {
                    Arrays.fill(lists, null);
                    return;
                }
                final Throwable ex = this.error.get();
                if (ex != null) {
                    this.cancelAll();
                    Arrays.fill(lists, null);
                    a.onError(ex);
                    return;
                }
                boolean empty = true;
                for (int j = 0; j < n; ++j) {
                    if (indexes[j] != lists[j].size()) {
                        empty = false;
                        break;
                    }
                }
                if (empty) {
                    Arrays.fill(lists, null);
                    a.onComplete();
                    return;
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this.requested, e);
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
    
    static final class SortedJoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<List<T>>
    {
        private static final long serialVersionUID = 6751017204873808094L;
        final SortedJoinSubscription<T> parent;
        final int index;
        
        SortedJoinInnerSubscriber(final SortedJoinSubscription<T> parent, final int index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final List<T> t) {
            this.parent.innerNext(t, this.index);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
        }
        
        void cancel() {
            SubscriptionHelper.cancel(this);
        }
    }
}
