// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Predicate;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxWindowPredicate<T> extends InternalFluxOperator<T, Flux<T>> implements Fuseable
{
    final Supplier<? extends Queue<T>> groupQueueSupplier;
    final Supplier<? extends Queue<Flux<T>>> mainQueueSupplier;
    final FluxBufferPredicate.Mode mode;
    final Predicate<? super T> predicate;
    final int prefetch;
    
    FluxWindowPredicate(final Flux<? extends T> source, final Supplier<? extends Queue<Flux<T>>> mainQueueSupplier, final Supplier<? extends Queue<T>> groupQueueSupplier, final int prefetch, final Predicate<? super T> predicate, final FluxBufferPredicate.Mode mode) {
        super(Flux.from((Publisher<? extends I>)source));
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.predicate = Objects.requireNonNull(predicate, "predicate");
        this.mainQueueSupplier = Objects.requireNonNull(mainQueueSupplier, "mainQueueSupplier");
        this.groupQueueSupplier = Objects.requireNonNull(groupQueueSupplier, "groupQueueSupplier");
        this.mode = mode;
        this.prefetch = prefetch;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Flux<T>> actual) {
        return new WindowPredicateMain<Object>((CoreSubscriber<? super Flux<? super T>>)actual, (Queue<Flux<? super T>>)this.mainQueueSupplier.get(), this.groupQueueSupplier, this.prefetch, this.predicate, this.mode);
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class WindowPredicateMain<T> implements QueueSubscription<Flux<T>>, InnerOperator<T, Flux<T>>
    {
        final CoreSubscriber<? super Flux<T>> actual;
        final Context ctx;
        final Supplier<? extends Queue<T>> groupQueueSupplier;
        final FluxBufferPredicate.Mode mode;
        final Predicate<? super T> predicate;
        final int prefetch;
        final Queue<Flux<T>> queue;
        WindowFlux<T> window;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<WindowPredicateMain> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<WindowPredicateMain> REQUESTED;
        volatile boolean done;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<WindowPredicateMain, Throwable> ERROR;
        volatile int cancelled;
        static final AtomicIntegerFieldUpdater<WindowPredicateMain> CANCELLED;
        volatile int windowCount;
        static final AtomicIntegerFieldUpdater<WindowPredicateMain> WINDOW_COUNT;
        Subscription s;
        volatile boolean outputFused;
        
        WindowPredicateMain(final CoreSubscriber<? super Flux<T>> actual, final Queue<Flux<T>> queue, final Supplier<? extends Queue<T>> groupQueueSupplier, final int prefetch, final Predicate<? super T> predicate, final FluxBufferPredicate.Mode mode) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.queue = queue;
            this.groupQueueSupplier = groupQueueSupplier;
            this.prefetch = prefetch;
            this.predicate = predicate;
            this.mode = mode;
            WindowPredicateMain.WINDOW_COUNT.lazySet(this, 2);
            this.initializeWindow();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                if (this.cancelled == 0) {
                    s.request(Operators.unboundedOrPrefetch(this.prefetch));
                }
            }
        }
        
        void initializeWindow() {
            final WindowFlux<T> g = new WindowFlux<T>((Queue<T>)this.groupQueueSupplier.get(), this);
            this.window = g;
        }
        
        @Nullable
        WindowFlux<T> newWindowDeferred() {
            if (this.cancelled == 0) {
                WindowPredicateMain.WINDOW_COUNT.getAndIncrement(this);
                final WindowFlux<T> g = new WindowFlux<T>((Queue<T>)this.groupQueueSupplier.get(), this);
                return this.window = g;
            }
            return null;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return;
            }
            WindowFlux<T> g = this.window;
            boolean match;
            try {
                match = this.predicate.test(t);
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.ctx));
                return;
            }
            if (!this.handleDeferredWindow(g, t)) {
                return;
            }
            this.drain();
            if (this.mode == FluxBufferPredicate.Mode.UNTIL && match) {
                if (g.cancelled) {
                    Operators.onDiscard(t, this.ctx);
                    this.s.request(1L);
                }
                else {
                    g.onNext(t);
                }
                g.onComplete();
                this.newWindowDeferred();
                this.s.request(1L);
            }
            else if (this.mode == FluxBufferPredicate.Mode.UNTIL_CUT_BEFORE && match) {
                g.onComplete();
                g = this.newWindowDeferred();
                if (g != null) {
                    g.onNext(t);
                    this.handleDeferredWindow(g, t);
                    this.drain();
                }
            }
            else if (this.mode == FluxBufferPredicate.Mode.WHILE && !match) {
                g.onComplete();
                this.newWindowDeferred();
                Operators.onDiscard(t, this.ctx);
                this.s.request(1L);
            }
            else if (g.cancelled) {
                Operators.onDiscard(t, this.ctx);
                this.s.request(1L);
            }
            else {
                g.onNext(t);
            }
        }
        
        boolean handleDeferredWindow(@Nullable final WindowFlux<T> window, final T signal) {
            if (window != null && window.deferred) {
                window.deferred = false;
                if (!this.queue.offer(window)) {
                    this.onError(Operators.onOperatorError(this, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), signal, this.ctx));
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (Exceptions.addThrowable(WindowPredicateMain.ERROR, this, t)) {
                this.done = true;
                this.cleanup();
                this.drain();
            }
            else {
                Operators.onErrorDropped(t, this.ctx);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.cleanup();
            final WindowFlux<T> g = this.window;
            if (g != null) {
                g.onComplete();
            }
            this.window = null;
            this.done = true;
            WindowPredicateMain.WINDOW_COUNT.decrementAndGet(this);
            this.drain();
        }
        
        void cleanup() {
            if (this.predicate instanceof Disposable) {
                ((Disposable)this.predicate).dispose();
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled == 1;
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
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return (this.window == null) ? Stream.empty() : Stream.of(this.window);
        }
        
        @Override
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.actual;
        }
        
        void signalAsyncError() {
            final Throwable e = Exceptions.terminate(WindowPredicateMain.ERROR, this);
            this.windowCount = 0;
            final WindowFlux<T> g = this.window;
            if (g != null) {
                g.onError(Exceptions.wrapSource(e));
            }
            this.actual.onError(e);
            this.window = null;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(WindowPredicateMain.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (WindowPredicateMain.CANCELLED.compareAndSet(this, 0, 1)) {
                if (WindowPredicateMain.WINDOW_COUNT.decrementAndGet(this) == 0) {
                    this.s.cancel();
                    this.cleanup();
                }
                else if (!this.outputFused && WindowPredicateMain.WIP.getAndIncrement(this) == 0) {
                    final WindowFlux<T> w = this.window;
                    Flux<T> g;
                    while ((g = this.queue.poll()) != null) {
                        ((WindowFlux)g).cancel();
                    }
                    if (w != null && w.deferred) {
                        w.cancel();
                    }
                    if (WindowPredicateMain.WIP.decrementAndGet(this) == 0) {
                        if (!this.done && WindowPredicateMain.WINDOW_COUNT.get(this) == 0) {
                            this.s.cancel();
                            this.cleanup();
                        }
                        else {
                            WindowPredicateMain.CANCELLED.set(this, 2);
                        }
                        return;
                    }
                    WindowPredicateMain.CANCELLED.set(this, 2);
                    this.drainLoop();
                }
            }
            else if (WindowPredicateMain.CANCELLED.get(this) == 2 && WindowPredicateMain.WINDOW_COUNT.get(this) == 0) {
                this.s.cancel();
                this.cleanup();
            }
        }
        
        void groupTerminated() {
            if (this.windowCount == 0) {
                return;
            }
            this.window = null;
            if (WindowPredicateMain.WINDOW_COUNT.decrementAndGet(this) == 0) {
                this.s.cancel();
                this.cleanup();
            }
        }
        
        void drain() {
            if (WindowPredicateMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            if (this.outputFused) {
                this.drainFused();
            }
            else {
                this.drainLoop();
            }
        }
        
        void drainFused() {
            int missed = 1;
            final Subscriber<? super Flux<T>> a = this.actual;
            final Queue<Flux<T>> q = this.queue;
            while (this.cancelled == 0) {
                final boolean d = this.done;
                a.onNext(null);
                if (d) {
                    final Throwable ex = this.error;
                    if (ex != null) {
                        this.signalAsyncError();
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                missed = WindowPredicateMain.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
            q.clear();
        }
        
        void drainLoop() {
            int missed = 1;
            final Subscriber<? super Flux<T>> a = this.actual;
            final Queue<Flux<T>> q = this.queue;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; e != r; ++e) {
                    final boolean d = this.done;
                    final Flux<T> v = q.poll();
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a, q)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                }
                if (e == r && this.checkTerminated(this.done, q.isEmpty(), a, q)) {
                    return;
                }
                if (e != 0L) {
                    this.s.request(e);
                    if (r != Long.MAX_VALUE) {
                        WindowPredicateMain.REQUESTED.addAndGet(this, -e);
                    }
                }
                missed = WindowPredicateMain.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final Queue<Flux<T>> q) {
            if (this.cancelled != 0) {
                q.clear();
                return true;
            }
            if (d) {
                final Throwable e = this.error;
                if (e != null && e != Exceptions.TERMINATED) {
                    this.queue.clear();
                    this.signalAsyncError();
                    return true;
                }
                if (empty) {
                    a.onComplete();
                    return true;
                }
            }
            return false;
        }
        
        @Nullable
        @Override
        public Flux<T> poll() {
            return this.queue.poll();
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
        
        @Override
        public void clear() {
            this.queue.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(WindowPredicateMain.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(WindowPredicateMain.class, "requested");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(WindowPredicateMain.class, Throwable.class, "error");
            CANCELLED = AtomicIntegerFieldUpdater.newUpdater(WindowPredicateMain.class, "cancelled");
            WINDOW_COUNT = AtomicIntegerFieldUpdater.newUpdater(WindowPredicateMain.class, "windowCount");
        }
    }
    
    static final class WindowFlux<T> extends Flux<T> implements Fuseable, QueueSubscription<T>, InnerOperator<T, T>
    {
        final Queue<T> queue;
        volatile WindowPredicateMain<T> parent;
        static final AtomicReferenceFieldUpdater<WindowFlux, WindowPredicateMain> PARENT;
        volatile boolean done;
        Throwable error;
        volatile CoreSubscriber<? super T> actual;
        static final AtomicReferenceFieldUpdater<WindowFlux, CoreSubscriber> ACTUAL;
        volatile Context ctx;
        volatile boolean cancelled;
        volatile int once;
        static final AtomicIntegerFieldUpdater<WindowFlux> ONCE;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<WindowFlux> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<WindowFlux> REQUESTED;
        volatile boolean enableOperatorFusion;
        int produced;
        boolean deferred;
        
        WindowFlux(final Queue<T> queue, final WindowPredicateMain<T> parent) {
            this.ctx = Context.empty();
            this.queue = queue;
            this.parent = parent;
            this.deferred = true;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        void propagateTerminate() {
            final WindowPredicateMain<T> r = this.parent;
            if (r != null && WindowFlux.PARENT.compareAndSet(this, r, null)) {
                r.groupTerminated();
            }
        }
        
        void drainRegular(final Subscriber<? super T> a) {
            int missed = 1;
            final Queue<T> q = this.queue;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; r != e; ++e) {
                    final boolean d = this.done;
                    final T t = q.poll();
                    final boolean empty = t == null;
                    if (this.checkTerminated(d, empty, a, q)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(t);
                }
                if (r == e && this.checkTerminated(this.done, q.isEmpty(), a, q)) {
                    return;
                }
                if (e != 0L) {
                    final WindowPredicateMain<T> main = this.parent;
                    if (main != null) {
                        main.s.request(e);
                    }
                    if (r != Long.MAX_VALUE) {
                        WindowFlux.REQUESTED.addAndGet(this, -e);
                    }
                }
                missed = WindowFlux.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drainFused(final Subscriber<? super T> a) {
            int missed = 1;
            final Queue<T> q = this.queue;
            while (!this.cancelled) {
                final boolean d = this.done;
                a.onNext(null);
                if (d) {
                    this.ctx = Context.empty();
                    this.actual = null;
                    final Throwable ex = this.error;
                    if (ex != null) {
                        a.onError(ex);
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                missed = WindowFlux.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
            Operators.onDiscardQueueWithClear(q, this.ctx, null);
            this.ctx = Context.empty();
            this.actual = null;
        }
        
        void drain() {
            final Subscriber<? super T> a = this.actual;
            if (a != null) {
                if (WindowFlux.WIP.getAndIncrement(this) != 0) {
                    return;
                }
                if (this.enableOperatorFusion) {
                    this.drainFused(a);
                }
                else {
                    this.drainRegular(a);
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final Queue<?> q) {
            if (this.cancelled) {
                Operators.onDiscardQueueWithClear(q, this.ctx, null);
                this.ctx = Context.empty();
                this.actual = null;
                return true;
            }
            if (d && empty) {
                final Throwable e = this.error;
                this.ctx = Context.empty();
                this.actual = null;
                if (e != null) {
                    a.onError(e);
                }
                else {
                    a.onComplete();
                }
                return true;
            }
            return false;
        }
        
        @Override
        public void onNext(final T t) {
            final Subscriber<? super T> a = this.actual;
            if (!this.queue.offer(t)) {
                this.onError(Operators.onOperatorError(this, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.ctx));
                return;
            }
            if (this.enableOperatorFusion) {
                if (a != null) {
                    a.onNext(null);
                }
            }
            else {
                this.drain();
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.propagateTerminate();
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.propagateTerminate();
            this.drain();
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super T> actual) {
            if (this.once == 0 && WindowFlux.ONCE.compareAndSet(this, 0, 1)) {
                actual.onSubscribe(this);
                WindowFlux.ACTUAL.lazySet(this, actual);
                this.ctx = actual.currentContext();
                this.drain();
            }
            else {
                actual.onError(new IllegalStateException("This processor allows only a single Subscriber"));
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(WindowFlux.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            final WindowPredicateMain<T> r = this.parent;
            if (r != null && WindowFlux.PARENT.compareAndSet(this, r, null)) {
                if (WindowPredicateMain.WINDOW_COUNT.decrementAndGet(r) == 0) {
                    r.cancel();
                }
                else {
                    r.s.request(1L);
                }
            }
            if (!this.enableOperatorFusion && WindowFlux.WIP.getAndIncrement(this) == 0) {
                Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
            }
        }
        
        @Nullable
        @Override
        public T poll() {
            final T v = this.queue.poll();
            if (v != null) {
                ++this.produced;
            }
            else {
                final int p = this.produced;
                if (p != 0) {
                    this.produced = 0;
                    final WindowPredicateMain<T> main = this.parent;
                    if (main != null) {
                        main.s.request(p);
                    }
                }
            }
            return v;
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
        
        @Override
        public void clear() {
            Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.enableOperatorFusion = true;
                return 2;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue == null) ? 0 : this.queue.size();
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            PARENT = AtomicReferenceFieldUpdater.newUpdater(WindowFlux.class, WindowPredicateMain.class, "parent");
            ACTUAL = AtomicReferenceFieldUpdater.newUpdater(WindowFlux.class, CoreSubscriber.class, "actual");
            ONCE = AtomicIntegerFieldUpdater.newUpdater(WindowFlux.class, "once");
            WIP = AtomicIntegerFieldUpdater.newUpdater(WindowFlux.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(WindowFlux.class, "requested");
        }
    }
}
