// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Arrays;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Comparator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelMergeSort<T> extends Flux<T> implements Scannable
{
    final ParallelFlux<List<T>> source;
    final Comparator<? super T> comparator;
    
    ParallelMergeSort(final ParallelFlux<List<T>> source, final Comparator<? super T> comparator) {
        this.source = ParallelFlux.from(source);
        this.comparator = comparator;
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final MergeSortMain<T> parent = new MergeSortMain<T>(actual, this.source.parallelism(), this.comparator);
        actual.onSubscribe(parent);
        this.source.subscribe(parent.subscribers);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    static final class MergeSortMain<T> implements InnerProducer<T>
    {
        final MergeSortInner<T>[] subscribers;
        final List<T>[] lists;
        final int[] indexes;
        final Comparator<? super T> comparator;
        final CoreSubscriber<? super T> actual;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<MergeSortMain> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<MergeSortMain> REQUESTED;
        volatile boolean cancelled;
        volatile int remaining;
        static final AtomicIntegerFieldUpdater<MergeSortMain> REMAINING;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<MergeSortMain, Throwable> ERROR;
        
        MergeSortMain(final CoreSubscriber<? super T> actual, final int n, final Comparator<? super T> comparator) {
            this.comparator = comparator;
            this.actual = actual;
            final MergeSortInner<T>[] s = new MergeSortInner[n];
            for (int i = 0; i < n; ++i) {
                s[i] = new MergeSortInner<T>(this, i);
            }
            this.subscribers = s;
            this.lists = new List[n];
            this.indexes = new int[n];
            MergeSortMain.REMAINING.lazySet(this, n);
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.ERROR) {
                return this.error;
            }
            if (key == Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Attr.BUFFERED) {
                return this.subscribers.length - this.remaining;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(MergeSortMain.REQUESTED, this, n);
                if (this.remaining == 0) {
                    this.drain();
                }
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.cancelAll();
                if (MergeSortMain.WIP.getAndIncrement(this) == 0) {
                    Arrays.fill(this.lists, null);
                }
            }
        }
        
        void cancelAll() {
            for (final MergeSortInner<T> s : this.subscribers) {
                s.cancel();
            }
        }
        
        void innerNext(final List<T> value, final int index) {
            this.lists[index] = value;
            if (MergeSortMain.REMAINING.decrementAndGet(this) == 0) {
                this.drain();
            }
        }
        
        void innerError(final Throwable ex) {
            if (MergeSortMain.ERROR.compareAndSet(this, null, ex)) {
                this.cancelAll();
                this.drain();
            }
            else if (this.error != ex) {
                Operators.onErrorDropped(ex, this.actual.currentContext());
            }
        }
        
        void drain() {
            if (MergeSortMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super T> a = this.actual;
            final List<T>[] lists = this.lists;
            final int[] indexes = this.indexes;
            final int n = indexes.length;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; e != r; ++e) {
                    if (this.cancelled) {
                        Arrays.fill(lists, null);
                        return;
                    }
                    final Throwable ex = this.error;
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
                                if (this.comparator.compare((Object)min, (Object)b) > 0) {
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
                if (e == r) {
                    if (this.cancelled) {
                        Arrays.fill(lists, null);
                        return;
                    }
                    final Throwable ex = this.error;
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
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    MergeSortMain.REQUESTED.addAndGet(this, -e);
                }
                final int w = this.wip;
                if (w == missed) {
                    missed = MergeSortMain.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(MergeSortMain.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(MergeSortMain.class, "requested");
            REMAINING = AtomicIntegerFieldUpdater.newUpdater(MergeSortMain.class, "remaining");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(MergeSortMain.class, Throwable.class, "error");
        }
    }
    
    static final class MergeSortInner<T> implements InnerConsumer<List<T>>
    {
        final MergeSortMain<T> parent;
        final int index;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<MergeSortInner, Subscription> S;
        
        MergeSortInner(final MergeSortMain<T> parent, final int index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(MergeSortInner.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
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
            Operators.terminate(MergeSortInner.S, this);
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(MergeSortInner.class, Subscription.class, "s");
        }
    }
}
