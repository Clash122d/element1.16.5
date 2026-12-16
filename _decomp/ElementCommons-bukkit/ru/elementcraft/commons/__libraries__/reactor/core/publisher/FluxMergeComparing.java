// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.Comparator;

final class FluxMergeComparing<T> extends Flux<T> implements SourceProducer<T>
{
    final int prefetch;
    final Comparator<? super T> valueComparator;
    final Publisher<? extends T>[] sources;
    final boolean delayError;
    final boolean waitForAllSources;
    
    @SafeVarargs
    FluxMergeComparing(final int prefetch, final Comparator<? super T> valueComparator, final boolean delayError, final boolean waitForAllSources, final Publisher<? extends T>... sources) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.sources = Objects.requireNonNull(sources, "sources must be non-null");
        for (int i = 0; i < sources.length; ++i) {
            final Publisher<? extends T> source = sources[i];
            if (source == null) {
                throw new NullPointerException("sources[" + i + "] is null");
            }
        }
        Operators.toFluxOrMono((Publisher<?>[])this.sources);
        this.prefetch = prefetch;
        this.valueComparator = valueComparator;
        this.delayError = delayError;
        this.waitForAllSources = waitForAllSources;
    }
    
    FluxMergeComparing<T> mergeAdditionalSource(final Publisher<? extends T> source, final Comparator<? super T> otherComparator) {
        final int n = this.sources.length;
        final Publisher<? extends T>[] newArray = new Publisher[n + 1];
        System.arraycopy(this.sources, 0, newArray, 0, n);
        newArray[n] = source;
        if (!this.valueComparator.equals(otherComparator)) {
            final Comparator<T> currentComparator = (Comparator<T>)this.valueComparator;
            final Comparator<T> newComparator = currentComparator.thenComparing(otherComparator);
            return new FluxMergeComparing<T>(this.prefetch, newComparator, this.delayError, this.waitForAllSources, newArray);
        }
        return new FluxMergeComparing<T>(this.prefetch, this.valueComparator, this.delayError, this.waitForAllSources, newArray);
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PARENT) {
            return (this.sources.length > 0) ? this.sources[0] : null;
        }
        if (key == Scannable.Attr.PREFETCH) {
            return this.prefetch;
        }
        if (key == Scannable.Attr.DELAY_ERROR) {
            return this.delayError;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final MergeOrderedMainProducer<T> main = new MergeOrderedMainProducer<T>(actual, this.valueComparator, this.prefetch, this.sources.length, this.delayError, this.waitForAllSources);
        actual.onSubscribe(main);
        main.subscribe(this.sources);
    }
    
    static final class MergeOrderedMainProducer<T> implements InnerProducer<T>
    {
        static final Object DONE;
        final CoreSubscriber<? super T> actual;
        final MergeOrderedInnerSubscriber<T>[] subscribers;
        final Comparator<? super T> comparator;
        final Object[] values;
        final boolean delayError;
        final boolean waitForAllSources;
        boolean done;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<MergeOrderedMainProducer, Throwable> ERROR;
        volatile int cancelled;
        static final AtomicIntegerFieldUpdater<MergeOrderedMainProducer> CANCELLED;
        volatile long requested;
        static final AtomicLongFieldUpdater<MergeOrderedMainProducer> REQUESTED;
        volatile long emitted;
        static final AtomicLongFieldUpdater<MergeOrderedMainProducer> EMITTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<MergeOrderedMainProducer> WIP;
        
        MergeOrderedMainProducer(final CoreSubscriber<? super T> actual, final Comparator<? super T> comparator, final int prefetch, final int n, final boolean delayError, final boolean waitForAllSources) {
            this.actual = actual;
            this.comparator = comparator;
            this.delayError = delayError;
            this.waitForAllSources = waitForAllSources;
            final MergeOrderedInnerSubscriber<T>[] mergeOrderedInnerSub = new MergeOrderedInnerSubscriber[n];
            this.subscribers = mergeOrderedInnerSub;
            for (int i = 0; i < n; ++i) {
                this.subscribers[i] = new MergeOrderedInnerSubscriber<T>(this, prefetch);
            }
            this.values = new Object[n];
        }
        
        void subscribe(final Publisher<? extends T>[] sources) {
            if (sources.length != this.subscribers.length) {
                throw new IllegalArgumentException("must subscribe with " + this.subscribers.length + " sources");
            }
            for (int i = 0; i < sources.length; ++i) {
                Objects.requireNonNull(sources[i], "subscribed with a null source: sources[" + i + "]");
                sources[i].subscribe(this.subscribers[i]);
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            Operators.addCap(MergeOrderedMainProducer.REQUESTED, this, n);
            this.drain();
        }
        
        @Override
        public void cancel() {
            if (MergeOrderedMainProducer.CANCELLED.compareAndSet(this, 0, 1)) {
                for (final MergeOrderedInnerSubscriber<T> subscriber : this.subscribers) {
                    subscriber.cancel();
                }
                if (MergeOrderedMainProducer.WIP.getAndIncrement(this) == 0) {
                    this.discardData();
                }
            }
        }
        
        void onInnerError(final MergeOrderedInnerSubscriber<T> inner, final Throwable ex) {
            final Throwable e = Operators.onNextInnerError(ex, this.actual().currentContext(), this);
            if (e != null) {
                if (Exceptions.addThrowable(MergeOrderedMainProducer.ERROR, this, e)) {
                    if (!this.delayError) {
                        this.done = true;
                    }
                    inner.done = true;
                    this.drain();
                }
                else {
                    inner.done = true;
                    Operators.onErrorDropped(e, this.actual.currentContext());
                }
            }
            else {
                inner.done = true;
                this.drain();
            }
        }
        
        void drain() {
            if (MergeOrderedMainProducer.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            final CoreSubscriber<? super T> actual = this.actual;
            final Comparator<? super T> comparator = this.comparator;
            final MergeOrderedInnerSubscriber<T>[] subscribers = this.subscribers;
            final int n = subscribers.length;
            final Object[] values = this.values;
            long e = this.emitted;
            while (true) {
                final long r = this.requested;
                while (true) {
                    final boolean d = this.done;
                    if (this.cancelled != 0) {
                        Arrays.fill(values, null);
                        for (final MergeOrderedInnerSubscriber<T> inner : subscribers) {
                            inner.queue.clear();
                        }
                        return;
                    }
                    int innerDoneCount = 0;
                    int nonEmpty = 0;
                    for (int i = 0; i < n; ++i) {
                        Object o = values[i];
                        if (o == MergeOrderedMainProducer.DONE) {
                            ++innerDoneCount;
                            ++nonEmpty;
                        }
                        else if (o == null) {
                            final boolean innerDone = subscribers[i].done;
                            o = subscribers[i].queue.poll();
                            if (o != null) {
                                values[i] = o;
                                ++nonEmpty;
                            }
                            else if (innerDone) {
                                values[i] = MergeOrderedMainProducer.DONE;
                                ++innerDoneCount;
                                ++nonEmpty;
                            }
                        }
                        else {
                            ++nonEmpty;
                        }
                    }
                    if (this.checkTerminated(d || innerDoneCount == n, actual)) {
                        return;
                    }
                    if ((!this.waitForAllSources || nonEmpty == n) && (this.waitForAllSources || (nonEmpty != 0 && nonEmpty != innerDoneCount)) && e < r) {
                        T min = null;
                        int minIndex = -1;
                        int j = 0;
                        for (final Object o2 : values) {
                            if (o2 != MergeOrderedMainProducer.DONE && o2 != null) {
                                boolean smaller;
                                try {
                                    final T t = (T)o2;
                                    smaller = (min == null || comparator.compare((Object)min, (Object)t) > 0);
                                }
                                catch (final Throwable ex) {
                                    Exceptions.addThrowable(MergeOrderedMainProducer.ERROR, this, ex);
                                    this.cancel();
                                    actual.onError(Exceptions.terminate(MergeOrderedMainProducer.ERROR, this));
                                    return;
                                }
                                if (smaller) {
                                    final T t = min = (T)o2;
                                    minIndex = j;
                                }
                            }
                            ++j;
                        }
                        if (minIndex < 0) {
                            continue;
                        }
                        values[minIndex] = null;
                        actual.onNext(min);
                        ++e;
                        subscribers[minIndex].request(1L);
                    }
                    else {
                        this.emitted = e;
                        missed = MergeOrderedMainProducer.WIP.addAndGet(this, -missed);
                        if (missed == 0) {
                            return;
                        }
                        break;
                    }
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final Subscriber<?> a) {
            if (this.cancelled != 0) {
                this.discardData();
                return true;
            }
            if (!d) {
                return false;
            }
            if (this.delayError) {
                Throwable e = this.error;
                if (e != null && e != Exceptions.TERMINATED) {
                    e = Exceptions.terminate(MergeOrderedMainProducer.ERROR, this);
                    a.onError(e);
                }
                else {
                    a.onComplete();
                }
            }
            else {
                Throwable e = this.error;
                if (e != null && e != Exceptions.TERMINATED) {
                    e = Exceptions.terminate(MergeOrderedMainProducer.ERROR, this);
                    this.cancel();
                    this.discardData();
                    a.onError(e);
                }
                else {
                    a.onComplete();
                }
            }
            return true;
        }
        
        private void discardData() {
            final Context ctx = this.actual().currentContext();
            for (final Object v : this.values) {
                if (v != MergeOrderedMainProducer.DONE) {
                    Operators.onDiscard(v, ctx);
                }
            }
            Arrays.fill(this.values, null);
            for (final MergeOrderedInnerSubscriber<T> subscriber : this.subscribers) {
                Operators.onDiscardQueueWithClear(subscriber.queue, ctx, null);
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ACTUAL) {
                return this.actual;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled > 0;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return this.delayError;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested - this.emitted;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            DONE = new Object();
            ERROR = AtomicReferenceFieldUpdater.newUpdater(MergeOrderedMainProducer.class, Throwable.class, "error");
            CANCELLED = AtomicIntegerFieldUpdater.newUpdater(MergeOrderedMainProducer.class, "cancelled");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(MergeOrderedMainProducer.class, "requested");
            EMITTED = AtomicLongFieldUpdater.newUpdater(MergeOrderedMainProducer.class, "emitted");
            WIP = AtomicIntegerFieldUpdater.newUpdater(MergeOrderedMainProducer.class, "wip");
        }
    }
    
    static final class MergeOrderedInnerSubscriber<T> implements InnerOperator<T, T>
    {
        final MergeOrderedMainProducer<T> parent;
        final int prefetch;
        final int limit;
        final Queue<T> queue;
        int consumed;
        volatile boolean done;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<MergeOrderedInnerSubscriber, Subscription> S;
        
        MergeOrderedInnerSubscriber(final MergeOrderedMainProducer<T> parent, final int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
            this.queue = (Queue)Queues.get(prefetch).get();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(MergeOrderedInnerSubscriber.S, this, s)) {
                s.request(this.prefetch);
            }
        }
        
        @Override
        public void onNext(final T item) {
            if (this.parent.done || this.done) {
                Operators.onNextDropped(item, this.actual().currentContext());
                return;
            }
            this.queue.offer(item);
            this.parent.drain();
        }
        
        @Override
        public void onError(final Throwable throwable) {
            this.parent.onInnerError(this, throwable);
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }
        
        @Override
        public void request(final long n) {
            final int c = this.consumed + 1;
            if (c == this.limit) {
                this.consumed = 0;
                final Subscription sub = this.s;
                if (sub != this) {
                    sub.request(c);
                }
            }
            else {
                this.consumed = c;
            }
        }
        
        @Override
        public void cancel() {
            final Subscription sub = MergeOrderedInnerSubscriber.S.getAndSet(this, this);
            if (sub != null && sub != this) {
                sub.cancel();
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.parent.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(MergeOrderedInnerSubscriber.class, Subscription.class, "s");
        }
    }
}
