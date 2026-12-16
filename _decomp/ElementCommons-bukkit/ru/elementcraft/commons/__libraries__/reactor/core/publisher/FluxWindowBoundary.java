// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxWindowBoundary<T, U> extends InternalFluxOperator<T, Flux<T>>
{
    final Publisher<U> other;
    final Supplier<? extends Queue<T>> processorQueueSupplier;
    
    FluxWindowBoundary(final Flux<? extends T> source, final Publisher<U> other, final Supplier<? extends Queue<T>> processorQueueSupplier) {
        super(source);
        this.other = (Publisher<U>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)other, "other"));
        this.processorQueueSupplier = Objects.requireNonNull(processorQueueSupplier, "processorQueueSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Nullable
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Flux<T>> actual) {
        final WindowBoundaryMain<T, U> main = new WindowBoundaryMain<T, U>(actual, this.processorQueueSupplier, (Queue<T>)this.processorQueueSupplier.get());
        actual.onSubscribe(main);
        if (main.emit(main.window)) {
            this.other.subscribe(main.boundary);
            return main;
        }
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class WindowBoundaryMain<T, U> implements InnerOperator<T, Flux<T>>, Disposable
    {
        final Supplier<? extends Queue<T>> processorQueueSupplier;
        final WindowBoundaryOther<U> boundary;
        final Queue<Object> queue;
        final CoreSubscriber<? super Flux<T>> actual;
        Sinks.Many<T> window;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<WindowBoundaryMain, Subscription> S;
        volatile long requested;
        static final AtomicLongFieldUpdater<WindowBoundaryMain> REQUESTED;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<WindowBoundaryMain, Throwable> ERROR;
        volatile int cancelled;
        static final AtomicIntegerFieldUpdater<WindowBoundaryMain> CANCELLED;
        volatile int windowCount;
        static final AtomicIntegerFieldUpdater<WindowBoundaryMain> WINDOW_COUNT;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<WindowBoundaryMain> WIP;
        boolean done;
        static final Object BOUNDARY_MARKER;
        static final Object DONE;
        
        WindowBoundaryMain(final CoreSubscriber<? super Flux<T>> actual, final Supplier<? extends Queue<T>> processorQueueSupplier, final Queue<T> processorQueue) {
            this.actual = actual;
            this.processorQueueSupplier = processorQueueSupplier;
            this.window = Sinks.unsafe().many().unicast().onBackpressureBuffer(processorQueue, this);
            WindowBoundaryMain.WINDOW_COUNT.lazySet(this, 2);
            this.boundary = new WindowBoundaryOther<U>(this);
            this.queue = Queues.unboundedMultiproducer().get();
        }
        
        @Override
        public final CoreSubscriber<? super Flux<T>> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled == 1;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])new Scannable[] { this.boundary, Scannable.from(this.window) });
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(WindowBoundaryMain.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            synchronized (this) {
                this.queue.offer(t);
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.boundary.cancel();
            if (Exceptions.addThrowable(WindowBoundaryMain.ERROR, this, t)) {
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.boundary.cancel();
            synchronized (this) {
                this.queue.offer(WindowBoundaryMain.DONE);
            }
            this.drain();
        }
        
        @Override
        public void dispose() {
            if (WindowBoundaryMain.WINDOW_COUNT.decrementAndGet(this) == 0) {
                this.cancelMain();
                this.boundary.cancel();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled == 1 || this.done;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(WindowBoundaryMain.REQUESTED, this, n);
            }
        }
        
        void cancelMain() {
            Operators.terminate(WindowBoundaryMain.S, this);
        }
        
        @Override
        public void cancel() {
            if (WindowBoundaryMain.CANCELLED.compareAndSet(this, 0, 1)) {
                this.dispose();
            }
        }
        
        void boundaryNext() {
            synchronized (this) {
                this.queue.offer(WindowBoundaryMain.BOUNDARY_MARKER);
            }
            if (this.cancelled != 0) {
                this.boundary.cancel();
            }
            this.drain();
        }
        
        void boundaryError(final Throwable e) {
            this.cancelMain();
            if (Exceptions.addThrowable(WindowBoundaryMain.ERROR, this, e)) {
                this.drain();
            }
            else {
                Operators.onErrorDropped(e, this.actual.currentContext());
            }
        }
        
        void boundaryComplete() {
            this.cancelMain();
            synchronized (this) {
                this.queue.offer(WindowBoundaryMain.DONE);
            }
            this.drain();
        }
        
        void drain() {
            if (WindowBoundaryMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            final Subscriber<? super Flux<T>> a = this.actual;
            final Queue<Object> q = this.queue;
            Sinks.Many<T> w = this.window;
            int missed = 1;
            while (this.error == null) {
                final Object o = q.poll();
                if (o == null) {
                    missed = WindowBoundaryMain.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    if (o == WindowBoundaryMain.DONE) {
                        q.clear();
                        w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                        a.onComplete();
                        return;
                    }
                    if (o != WindowBoundaryMain.BOUNDARY_MARKER) {
                        final T v = (T)o;
                        w.emitNext(v, Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                    if (o != WindowBoundaryMain.BOUNDARY_MARKER) {
                        continue;
                    }
                    w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    if (this.cancelled != 0) {
                        continue;
                    }
                    if (this.requested == 0L) {
                        q.clear();
                        this.cancelMain();
                        this.boundary.cancel();
                        a.onError(Exceptions.failWithOverflow("Could not create new window due to lack of requests"));
                        return;
                    }
                    final Queue<T> pq = (Queue<T>)this.processorQueueSupplier.get();
                    WindowBoundaryMain.WINDOW_COUNT.getAndIncrement(this);
                    w = Sinks.unsafe().many().unicast().onBackpressureBuffer(pq, this);
                    this.window = w;
                    a.onNext(w.asFlux());
                    if (this.requested == Long.MAX_VALUE) {
                        continue;
                    }
                    WindowBoundaryMain.REQUESTED.decrementAndGet(this);
                }
            }
            q.clear();
            final Throwable e = Exceptions.terminate(WindowBoundaryMain.ERROR, this);
            if (e != Exceptions.TERMINATED) {
                w.emitError(Exceptions.wrapSource(e), Sinks.EmitFailureHandler.FAIL_FAST);
                a.onError(e);
            }
        }
        
        boolean emit(final Sinks.Many<T> w) {
            final long r = this.requested;
            if (r != 0L) {
                this.actual.onNext(w.asFlux());
                if (r != Long.MAX_VALUE) {
                    WindowBoundaryMain.REQUESTED.decrementAndGet(this);
                }
                return true;
            }
            this.cancel();
            this.actual.onError(Exceptions.failWithOverflow("Could not emit buffer due to lack of requests"));
            return false;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(WindowBoundaryMain.class, Subscription.class, "s");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(WindowBoundaryMain.class, "requested");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(WindowBoundaryMain.class, Throwable.class, "error");
            CANCELLED = AtomicIntegerFieldUpdater.newUpdater(WindowBoundaryMain.class, "cancelled");
            WINDOW_COUNT = AtomicIntegerFieldUpdater.newUpdater(WindowBoundaryMain.class, "windowCount");
            WIP = AtomicIntegerFieldUpdater.newUpdater(WindowBoundaryMain.class, "wip");
            BOUNDARY_MARKER = new Object();
            DONE = new Object();
        }
    }
    
    static final class WindowBoundaryOther<U> extends Operators.DeferredSubscription implements InnerConsumer<U>
    {
        final WindowBoundaryMain<?, U> main;
        
        WindowBoundaryOther(final WindowBoundaryMain<?, U> main) {
            this.main = main;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (this.set(s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public Context currentContext() {
            return this.main.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ACTUAL) {
                return this.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final U t) {
            this.main.boundaryNext();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.main.boundaryError(t);
        }
        
        @Override
        public void onComplete() {
            this.main.boundaryComplete();
        }
    }
}
