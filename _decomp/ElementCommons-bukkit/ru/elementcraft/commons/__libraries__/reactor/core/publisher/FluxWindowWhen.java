// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxWindowWhen<T, U, V> extends InternalFluxOperator<T, Flux<T>>
{
    final Publisher<U> start;
    final Function<? super U, ? extends Publisher<V>> end;
    final Supplier<? extends Queue<T>> processorQueueSupplier;
    
    FluxWindowWhen(final Flux<? extends T> source, final Publisher<U> start, final Function<? super U, ? extends Publisher<V>> end, final Supplier<? extends Queue<T>> processorQueueSupplier) {
        super(source);
        this.start = (Publisher<U>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)start, "start"));
        this.end = Objects.requireNonNull(end, "end");
        this.processorQueueSupplier = Objects.requireNonNull(processorQueueSupplier, "processorQueueSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Nullable
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Flux<T>> actual) {
        final WindowWhenMainSubscriber<T, U, V> main = new WindowWhenMainSubscriber<T, U, V>(actual, this.start, this.end, this.processorQueueSupplier);
        actual.onSubscribe(main);
        if (main.cancelled) {
            return null;
        }
        final WindowWhenOpenSubscriber<T, U> os = new WindowWhenOpenSubscriber<T, U>(main);
        if (WindowWhenMainSubscriber.BOUNDARY.compareAndSet(main, null, os)) {
            WindowWhenMainSubscriber.OPEN_WINDOW_COUNT.incrementAndGet(main);
            this.start.subscribe(os);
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
    
    static final class WindowWhenMainSubscriber<T, U, V> extends QueueDrainSubscriber<T, Object, Flux<T>>
    {
        final Publisher<U> open;
        final Function<? super U, ? extends Publisher<V>> close;
        final Supplier<? extends Queue<T>> processorQueueSupplier;
        final Disposable.Composite resources;
        Subscription s;
        volatile Disposable boundary;
        static final AtomicReferenceFieldUpdater<WindowWhenMainSubscriber, Disposable> BOUNDARY;
        final List<Sinks.Many<T>> windows;
        volatile long openWindowCount;
        static final AtomicLongFieldUpdater<WindowWhenMainSubscriber> OPEN_WINDOW_COUNT;
        
        WindowWhenMainSubscriber(final CoreSubscriber<? super Flux<T>> actual, final Publisher<U> open, final Function<? super U, ? extends Publisher<V>> close, final Supplier<? extends Queue<T>> processorQueueSupplier) {
            super(actual, Queues.unboundedMultiproducer().get());
            this.open = open;
            this.close = close;
            this.processorQueueSupplier = processorQueueSupplier;
            this.resources = Disposables.composite();
            this.windows = new ArrayList<Sinks.Many<T>>();
            WindowWhenMainSubscriber.OPEN_WINDOW_COUNT.lazySet(this, 1L);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                (this.s = s).request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            if (this.fastEnter()) {
                for (final Sinks.Many<T> w : this.windows) {
                    w.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
                }
                if (this.leave(-1) == 0) {
                    return;
                }
            }
            else {
                this.queue.offer((U)t);
                if (!this.enter()) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.error = t;
            this.done = true;
            if (this.enter()) {
                this.drainLoop();
            }
            if (WindowWhenMainSubscriber.OPEN_WINDOW_COUNT.decrementAndGet(this) == 0L) {
                this.resources.dispose();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            if (this.enter()) {
                this.drainLoop();
            }
            if (WindowWhenMainSubscriber.OPEN_WINDOW_COUNT.decrementAndGet(this) == 0L) {
                this.resources.dispose();
            }
        }
        
        void error(final Throwable t) {
            this.s.cancel();
            this.resources.dispose();
            OperatorDisposables.dispose(WindowWhenMainSubscriber.BOUNDARY, this);
            this.actual.onError(t);
        }
        
        @Override
        public void request(final long n) {
            this.requested(n);
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
        }
        
        void dispose() {
            this.resources.dispose();
            OperatorDisposables.dispose(WindowWhenMainSubscriber.BOUNDARY, this);
        }
        
        void drainLoop() {
            final Queue<Object> q = (Queue<Object>)this.queue;
            final Subscriber<? super Flux<T>> a = (Subscriber<? super Flux<T>>)this.actual;
            final List<Sinks.Many<T>> ws = this.windows;
            int missed = 1;
            while (true) {
                final boolean d = this.done;
                final Object o = q.poll();
                final boolean empty = o == null;
                if (d && empty) {
                    this.dispose();
                    final Throwable e = this.error;
                    if (e != null) {
                        for (final Sinks.Many<T> w : ws) {
                            w.emitError(Exceptions.wrapSource(e), Sinks.EmitFailureHandler.FAIL_FAST);
                        }
                        this.actual.onError(e);
                    }
                    else {
                        for (final Sinks.Many<T> w : ws) {
                            w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                        }
                        this.actual.onComplete();
                    }
                    ws.clear();
                    return;
                }
                if (empty) {
                    missed = this.leave(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else if (o instanceof WindowOperation) {
                    final WindowOperation<T, U> wo = (WindowOperation<T, U>)o;
                    Sinks.Many<T> w2 = wo.w;
                    if (w2 != null) {
                        if (!ws.remove(wo.w)) {
                            continue;
                        }
                        wo.w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                        if (WindowWhenMainSubscriber.OPEN_WINDOW_COUNT.decrementAndGet(this) == 0L) {
                            this.dispose();
                            return;
                        }
                        continue;
                    }
                    else {
                        if (this.cancelled) {
                            continue;
                        }
                        w2 = Sinks.unsafe().many().unicast().onBackpressureBuffer((Queue<T>)this.processorQueueSupplier.get());
                        final long r = this.requested();
                        if (r != 0L) {
                            ws.add(w2);
                            a.onNext(w2.asFlux());
                            if (r != Long.MAX_VALUE) {
                                this.produced(1L);
                            }
                            Publisher<V> p;
                            try {
                                p = Objects.requireNonNull((Publisher<V>)this.close.apply(wo.open), "The publisher supplied is null");
                            }
                            catch (final Throwable e2) {
                                this.cancelled = true;
                                a.onError(e2);
                                continue;
                            }
                            final WindowWhenCloseSubscriber<T, V> cl = new WindowWhenCloseSubscriber<T, V>(this, w2);
                            if (!this.resources.add(cl)) {
                                continue;
                            }
                            WindowWhenMainSubscriber.OPEN_WINDOW_COUNT.getAndIncrement(this);
                            Operators.toFluxOrMono(p).subscribe(cl);
                        }
                        else {
                            this.cancelled = true;
                            a.onError(Exceptions.failWithOverflow("Could not deliver new window due to lack of requests"));
                        }
                    }
                }
                else {
                    for (final Sinks.Many<T> w2 : ws) {
                        final T t = (T)o;
                        w2.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                }
            }
        }
        
        void open(final U b) {
            this.queue.offer((U)new WindowOperation(null, (U)b));
            if (this.enter()) {
                this.drainLoop();
            }
        }
        
        void close(final WindowWhenCloseSubscriber<T, V> w) {
            this.resources.remove(w);
            this.queue.offer((U)new WindowOperation((Sinks.Many<T>)w.w, null));
            if (this.enter()) {
                this.drainLoop();
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            BOUNDARY = AtomicReferenceFieldUpdater.newUpdater(WindowWhenMainSubscriber.class, Disposable.class, "boundary");
            OPEN_WINDOW_COUNT = AtomicLongFieldUpdater.newUpdater(WindowWhenMainSubscriber.class, "openWindowCount");
        }
    }
    
    static final class WindowOperation<T, U>
    {
        final Sinks.Many<T> w;
        final U open;
        
        WindowOperation(@Nullable final Sinks.Many<T> w, @Nullable final U open) {
            this.w = w;
            this.open = open;
        }
    }
    
    static final class WindowWhenOpenSubscriber<T, U> implements Disposable, Subscriber<U>
    {
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<WindowWhenOpenSubscriber, Subscription> SUBSCRIPTION;
        final WindowWhenMainSubscriber<T, U, ?> parent;
        boolean done;
        
        WindowWhenOpenSubscriber(final WindowWhenMainSubscriber<T, U, ?> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(WindowWhenOpenSubscriber.SUBSCRIPTION, this, s)) {
                this.subscription.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void dispose() {
            Operators.terminate(WindowWhenOpenSubscriber.SUBSCRIPTION, this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.subscription == Operators.cancelledSubscription();
        }
        
        @Override
        public void onNext(final U t) {
            if (this.done) {
                return;
            }
            this.parent.open(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.parent.actual.currentContext());
                return;
            }
            this.done = true;
            this.parent.error(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.onComplete();
        }
        
        static {
            SUBSCRIPTION = AtomicReferenceFieldUpdater.newUpdater(WindowWhenOpenSubscriber.class, Subscription.class, "subscription");
        }
    }
    
    static final class WindowWhenCloseSubscriber<T, V> implements Disposable, Subscriber<V>
    {
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<WindowWhenCloseSubscriber, Subscription> SUBSCRIPTION;
        final WindowWhenMainSubscriber<T, ?, V> parent;
        final Sinks.Many<T> w;
        boolean done;
        
        WindowWhenCloseSubscriber(final WindowWhenMainSubscriber<T, ?, V> parent, final Sinks.Many<T> w) {
            this.parent = parent;
            this.w = w;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(WindowWhenCloseSubscriber.SUBSCRIPTION, this, s)) {
                this.subscription.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void dispose() {
            Operators.terminate(WindowWhenCloseSubscriber.SUBSCRIPTION, this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.subscription == Operators.cancelledSubscription();
        }
        
        @Override
        public void onNext(final V t) {
            if (this.done) {
                return;
            }
            this.done = true;
            this.dispose();
            this.parent.close(this);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.parent.actual.currentContext());
                return;
            }
            this.done = true;
            this.parent.error(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.close(this);
        }
        
        static {
            SUBSCRIPTION = AtomicReferenceFieldUpdater.newUpdater(WindowWhenCloseSubscriber.class, Subscription.class, "subscription");
        }
    }
}
