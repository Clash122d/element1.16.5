// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxFlattenIterable<T, R> extends InternalFluxOperator<T, R> implements Fuseable
{
    final Function<? super T, ? extends Iterable<? extends R>> mapper;
    final int prefetch;
    final Supplier<Queue<T>> queueSupplier;
    
    FluxFlattenIterable(final Flux<? extends T> source, final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
        super(source);
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.mapper = Objects.requireNonNull(mapper, "mapper");
        this.prefetch = prefetch;
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) throws Exception {
        if (!(this.source instanceof Callable)) {
            return new FlattenIterableSubscriber<Object, Object>(actual, this.mapper, this.prefetch, (Supplier<Queue<? super T>>)this.queueSupplier);
        }
        final T v = ((Callable)this.source).call();
        if (v == null) {
            Operators.complete(actual);
            return null;
        }
        Spliterator<? extends R> sp;
        boolean knownToBeFinite;
        try {
            final Iterable<? extends R> iter = (Iterable<? extends R>)this.mapper.apply(v);
            sp = iter.spliterator();
            knownToBeFinite = FluxIterable.checkFinite((Spliterator<?>)sp);
        }
        catch (final Throwable ex) {
            final Context ctx = actual.currentContext();
            final Throwable e_ = Operators.onNextError(v, ex, ctx);
            Operators.onDiscard(v, ctx);
            if (e_ != null) {
                Operators.error(actual, e_);
            }
            else {
                Operators.complete(actual);
            }
            return null;
        }
        FluxIterable.subscribe((CoreSubscriber<? super Object>)actual, (Spliterator<?>)sp, knownToBeFinite);
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class FlattenIterableSubscriber<T, R> implements InnerOperator<T, R>, QueueSubscription<R>, Consumer<R>
    {
        final CoreSubscriber<? super R> actual;
        final Function<? super T, ? extends Iterable<? extends R>> mapper;
        final int prefetch;
        final int limit;
        final Supplier<Queue<T>> queueSupplier;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<FlattenIterableSubscriber> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<FlattenIterableSubscriber> REQUESTED;
        Subscription s;
        Queue<T> queue;
        volatile boolean done;
        volatile boolean cancelled;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<FlattenIterableSubscriber, Throwable> ERROR;
        @Nullable
        Spliterator<? extends R> current;
        boolean currentKnownToBeFinite;
        boolean valueReady;
        R nextElement;
        int consumed;
        int fusionMode;
        
        FlattenIterableSubscriber(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
            this.valueReady = false;
            this.actual = actual;
            this.mapper = mapper;
            this.prefetch = prefetch;
            this.queueSupplier = queueSupplier;
            this.limit = Operators.unboundedOrLimit(prefetch);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                    final int m = qs.requestFusion(3);
                    if (m == 1) {
                        this.fusionMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        return;
                    }
                    if (m == 2) {
                        this.fusionMode = m;
                        this.queue = qs;
                        this.actual.onSubscribe(this);
                        s.request(Operators.unboundedOrPrefetch(this.prefetch));
                        return;
                    }
                }
                this.queue = this.queueSupplier.get();
                this.actual.onSubscribe(this);
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.fusionMode != 2 && !this.queue.offer(t)) {
                final Context ctx = this.actual.currentContext();
                this.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), ctx));
                Operators.onDiscard(t, ctx);
                return;
            }
            this.drain(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (Exceptions.addThrowable(FlattenIterableSubscriber.ERROR, this, t)) {
                this.done = true;
                this.drain(null);
            }
            else {
                Operators.onErrorDropped(t, this.actual.currentContext());
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain(null);
        }
        
        @Override
        public void accept(final R t) {
            this.valueReady = true;
            this.nextElement = t;
        }
        
        boolean hasNext(final Spliterator<? extends R> spliterator) {
            if (!this.valueReady) {
                spliterator.tryAdvance(this);
            }
            return this.valueReady;
        }
        
        R next(final Spliterator<? extends R> spliterator) {
            if (!this.valueReady && !this.hasNext(spliterator)) {
                throw new NoSuchElementException();
            }
            this.valueReady = false;
            final R t = this.nextElement;
            this.nextElement = null;
            return t;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(FlattenIterableSubscriber.REQUESTED, this, n);
                this.drain(null);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.s.cancel();
                if (FlattenIterableSubscriber.WIP.getAndIncrement(this) == 0) {
                    final Context context = this.actual.currentContext();
                    Operators.onDiscardQueueWithClear(this.queue, context, null);
                    Operators.onDiscard(this.nextElement, context);
                    Operators.onDiscardMultiple(this.current, this.currentKnownToBeFinite, context);
                }
            }
        }
        
        final void resetCurrent() {
            this.current = null;
            this.currentKnownToBeFinite = false;
        }
        
        void drainAsync() {
            final Subscriber<? super R> a = this.actual;
            final Queue<T> q = this.queue;
            int missed = 1;
            Spliterator<? extends R> sp = this.current;
            boolean itFinite = this.currentKnownToBeFinite;
            while (true) {
                if (sp == null) {
                    if (this.cancelled) {
                        Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), null);
                        return;
                    }
                    Throwable ex = this.error;
                    if (ex != null) {
                        ex = Exceptions.terminate(FlattenIterableSubscriber.ERROR, this);
                        this.resetCurrent();
                        Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), null);
                        a.onError(ex);
                        return;
                    }
                    final boolean d = this.done;
                    T t;
                    try {
                        t = q.poll();
                    }
                    catch (final Throwable pollEx) {
                        this.resetCurrent();
                        Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), null);
                        a.onError(pollEx);
                        return;
                    }
                    final boolean empty = t == null;
                    if (d && empty) {
                        a.onComplete();
                        return;
                    }
                    if (!empty) {
                        boolean isEmpty;
                        try {
                            final Iterable<? extends R> iterable = (Iterable<? extends R>)this.mapper.apply(t);
                            sp = iterable.spliterator();
                            itFinite = FluxIterable.checkFinite((Spliterator<?>)sp);
                            isEmpty = (itFinite ? (sp.estimateSize() == 0L) : (!this.hasNext(sp)));
                        }
                        catch (final Throwable exc) {
                            sp = null;
                            itFinite = false;
                            final Context ctx = this.actual.currentContext();
                            final Throwable e_ = Operators.onNextError(t, exc, ctx, this.s);
                            Operators.onDiscard(t, ctx);
                            if (e_ == null) {
                                continue;
                            }
                            this.onError(e_);
                            continue;
                        }
                        if (isEmpty) {
                            sp = null;
                            itFinite = false;
                            final int c = this.consumed + 1;
                            if (c == this.limit) {
                                this.consumed = 0;
                                this.s.request(c);
                                continue;
                            }
                            this.consumed = c;
                            continue;
                        }
                    }
                }
                if (sp != null) {
                    final long r = this.requested;
                    long e = 0L;
                    while (e != r) {
                        if (this.cancelled) {
                            this.resetCurrent();
                            final Context context = this.actual.currentContext();
                            Operators.onDiscardQueueWithClear(q, context, null);
                            Operators.onDiscard(this.nextElement, context);
                            Operators.onDiscardMultiple(sp, itFinite, context);
                            return;
                        }
                        Throwable ex2 = this.error;
                        if (ex2 != null) {
                            ex2 = Exceptions.terminate(FlattenIterableSubscriber.ERROR, this);
                            this.resetCurrent();
                            final Context context2 = this.actual.currentContext();
                            Operators.onDiscardQueueWithClear(q, context2, null);
                            Operators.onDiscard(this.nextElement, context2);
                            Operators.onDiscardMultiple(sp, itFinite, context2);
                            a.onError(ex2);
                            return;
                        }
                        R v;
                        try {
                            v = Objects.requireNonNull(this.next(sp), "iterator returned null");
                        }
                        catch (final Throwable exc) {
                            this.onError(Operators.onOperatorError(this.s, exc, this.actual.currentContext()));
                            continue;
                        }
                        a.onNext(v);
                        if (this.cancelled) {
                            this.resetCurrent();
                            final Context context3 = this.actual.currentContext();
                            Operators.onDiscardQueueWithClear(q, context3, null);
                            Operators.onDiscard(this.nextElement, context3);
                            Operators.onDiscardMultiple(sp, itFinite, context3);
                            return;
                        }
                        ++e;
                        boolean b;
                        try {
                            b = this.hasNext(sp);
                        }
                        catch (final Throwable exc2) {
                            this.onError(Operators.onOperatorError(this.s, exc2, this.actual.currentContext()));
                            continue;
                        }
                        if (!b) {
                            final int c2 = this.consumed + 1;
                            if (c2 == this.limit) {
                                this.consumed = 0;
                                this.s.request(c2);
                            }
                            else {
                                this.consumed = c2;
                            }
                            sp = null;
                            itFinite = false;
                            this.resetCurrent();
                            break;
                        }
                    }
                    if (e == r) {
                        if (this.cancelled) {
                            this.resetCurrent();
                            final Context context = this.actual.currentContext();
                            Operators.onDiscardQueueWithClear(q, context, null);
                            Operators.onDiscard(this.nextElement, context);
                            Operators.onDiscardMultiple(sp, itFinite, context);
                            return;
                        }
                        Throwable ex2 = this.error;
                        if (ex2 != null) {
                            ex2 = Exceptions.terminate(FlattenIterableSubscriber.ERROR, this);
                            this.resetCurrent();
                            final Context context2 = this.actual.currentContext();
                            Operators.onDiscardQueueWithClear(q, context2, null);
                            Operators.onDiscard(this.nextElement, context2);
                            Operators.onDiscardMultiple(sp, itFinite, context2);
                            a.onError(ex2);
                            return;
                        }
                        final boolean d2 = this.done;
                        final boolean empty2 = q.isEmpty() && sp == null;
                        if (d2 && empty2) {
                            this.resetCurrent();
                            a.onComplete();
                            return;
                        }
                    }
                    if (e != 0L && r != Long.MAX_VALUE) {
                        FlattenIterableSubscriber.REQUESTED.addAndGet(this, -e);
                    }
                    if (sp == null) {
                        continue;
                    }
                }
                this.current = sp;
                this.currentKnownToBeFinite = itFinite;
                missed = FlattenIterableSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drainSync() {
            final Subscriber<? super R> a = this.actual;
            int missed = 1;
            Spliterator<? extends R> sp = this.current;
            boolean itFinite = this.currentKnownToBeFinite;
            while (true) {
                if (sp == null) {
                    if (this.cancelled) {
                        Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
                        return;
                    }
                    final boolean d = this.done;
                    final Queue<T> q = this.queue;
                    T t;
                    try {
                        t = q.poll();
                    }
                    catch (final Throwable pollEx) {
                        this.resetCurrent();
                        Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), null);
                        a.onError(pollEx);
                        return;
                    }
                    final boolean empty = t == null;
                    if (d && empty) {
                        a.onComplete();
                        return;
                    }
                    if (!empty) {
                        boolean isEmpty;
                        try {
                            final Iterable<? extends R> iterable = (Iterable<? extends R>)this.mapper.apply(t);
                            sp = iterable.spliterator();
                            itFinite = FluxIterable.checkFinite((Spliterator<?>)sp);
                            isEmpty = (itFinite ? (sp.estimateSize() == 0L) : (!this.hasNext(sp)));
                        }
                        catch (final Throwable exc) {
                            this.resetCurrent();
                            final Context ctx = this.actual.currentContext();
                            final Throwable e_ = Operators.onNextError(t, exc, ctx, this.s);
                            Operators.onDiscard(t, ctx);
                            if (e_ != null) {
                                a.onError(e_);
                                return;
                            }
                            continue;
                        }
                        if (isEmpty) {
                            sp = null;
                            itFinite = false;
                            continue;
                        }
                    }
                }
                if (sp != null) {
                    final long r = this.requested;
                    long e = 0L;
                    while (e != r) {
                        if (this.cancelled) {
                            this.resetCurrent();
                            final Context context = this.actual.currentContext();
                            Operators.onDiscardQueueWithClear(this.queue, context, null);
                            Operators.onDiscard(this.nextElement, context);
                            Operators.onDiscardMultiple(sp, itFinite, context);
                            return;
                        }
                        R v;
                        try {
                            v = Objects.requireNonNull(this.next(sp), "iterator returned null");
                        }
                        catch (final Throwable exc2) {
                            this.resetCurrent();
                            a.onError(Operators.onOperatorError(this.s, exc2, this.actual.currentContext()));
                            return;
                        }
                        a.onNext(v);
                        if (this.cancelled) {
                            this.resetCurrent();
                            final Context context2 = this.actual.currentContext();
                            Operators.onDiscardQueueWithClear(this.queue, context2, null);
                            Operators.onDiscard(this.nextElement, context2);
                            Operators.onDiscardMultiple(sp, itFinite, context2);
                            return;
                        }
                        ++e;
                        boolean b;
                        try {
                            b = this.hasNext(sp);
                        }
                        catch (final Throwable exc) {
                            this.resetCurrent();
                            a.onError(Operators.onOperatorError(this.s, exc, this.actual.currentContext()));
                            return;
                        }
                        if (!b) {
                            sp = null;
                            itFinite = false;
                            this.resetCurrent();
                            break;
                        }
                    }
                    if (e == r) {
                        if (this.cancelled) {
                            this.resetCurrent();
                            final Context context = this.actual.currentContext();
                            Operators.onDiscardQueueWithClear(this.queue, context, null);
                            Operators.onDiscard(this.nextElement, context);
                            Operators.onDiscardMultiple(sp, itFinite, context);
                            return;
                        }
                        final boolean d2 = this.done;
                        final boolean empty2 = this.queue.isEmpty() && sp == null;
                        if (d2 && empty2) {
                            this.resetCurrent();
                            a.onComplete();
                            return;
                        }
                    }
                    if (e != 0L && r != Long.MAX_VALUE) {
                        FlattenIterableSubscriber.REQUESTED.addAndGet(this, -e);
                    }
                    if (sp == null) {
                        continue;
                    }
                }
                this.current = sp;
                this.currentKnownToBeFinite = itFinite;
                missed = FlattenIterableSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drain(@Nullable final T dataSignal) {
            if (FlattenIterableSubscriber.WIP.getAndIncrement(this) != 0) {
                if (dataSignal != null && this.cancelled) {
                    Operators.onDiscard(dataSignal, this.actual.currentContext());
                }
                return;
            }
            if (this.fusionMode == 1) {
                this.drainSync();
            }
            else {
                this.drainAsync();
            }
        }
        
        @Override
        public void clear() {
            final Context context = this.actual.currentContext();
            Operators.onDiscard(this.nextElement, context);
            Operators.onDiscardMultiple(this.current, this.currentKnownToBeFinite, context);
            this.resetCurrent();
            Operators.onDiscardQueueWithClear(this.queue, context, null);
        }
        
        @Override
        public boolean isEmpty() {
            final Spliterator<? extends R> sp = this.current;
            if (sp != null) {
                return !this.hasNext(sp);
            }
            return this.queue.isEmpty();
        }
        
        @Nullable
        @Override
        public R poll() {
            Spliterator<? extends R> sp = this.current;
            while (true) {
                if (sp == null) {
                    final T v = this.queue.poll();
                    if (v == null) {
                        return null;
                    }
                    boolean itFinite;
                    try {
                        final Iterable<? extends R> iterable = (Iterable<? extends R>)this.mapper.apply(v);
                        sp = iterable.spliterator();
                        itFinite = FluxIterable.checkFinite((Spliterator<?>)sp);
                    }
                    catch (final Throwable error) {
                        Operators.onDiscard(v, this.actual.currentContext());
                        throw error;
                    }
                    if (!this.hasNext(sp)) {
                        continue;
                    }
                    this.current = sp;
                    this.currentKnownToBeFinite = itFinite;
                    break;
                }
                else {
                    if (this.hasNext(sp)) {
                        break;
                    }
                    sp = null;
                }
            }
            final R r = Objects.requireNonNull(this.next(sp), "iterator returned null");
            if (!this.hasNext(sp)) {
                this.resetCurrent();
            }
            return r;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x1) != 0x0 && this.fusionMode == 1) {
                return 1;
            }
            return 0;
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(FlattenIterableSubscriber.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(FlattenIterableSubscriber.class, "requested");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(FlattenIterableSubscriber.class, Throwable.class, "error");
        }
    }
}
