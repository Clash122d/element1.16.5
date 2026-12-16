// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;

final class FluxWindow<T> extends InternalFluxOperator<T, Flux<T>>
{
    final int size;
    final int skip;
    final Supplier<? extends Queue<T>> processorQueueSupplier;
    final Supplier<? extends Queue<Sinks.Many<T>>> overflowQueueSupplier;
    
    FluxWindow(final Flux<? extends T> source, final int size, final Supplier<? extends Queue<T>> processorQueueSupplier) {
        super(source);
        if (size <= 0) {
            throw new IllegalArgumentException("size > 0 required but it was " + size);
        }
        this.size = size;
        this.skip = size;
        this.processorQueueSupplier = Objects.requireNonNull(processorQueueSupplier, "processorQueueSupplier");
        this.overflowQueueSupplier = null;
    }
    
    FluxWindow(final Flux<? extends T> source, final int size, final int skip, final Supplier<? extends Queue<T>> processorQueueSupplier, final Supplier<? extends Queue<Sinks.Many<T>>> overflowQueueSupplier) {
        super(source);
        if (size <= 0) {
            throw new IllegalArgumentException("size > 0 required but it was " + size);
        }
        if (skip <= 0) {
            throw new IllegalArgumentException("skip > 0 required but it was " + skip);
        }
        this.size = size;
        this.skip = skip;
        this.processorQueueSupplier = Objects.requireNonNull(processorQueueSupplier, "processorQueueSupplier");
        this.overflowQueueSupplier = Objects.requireNonNull(overflowQueueSupplier, "overflowQueueSupplier");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Flux<T>> actual) {
        if (this.skip == this.size) {
            return new WindowExactSubscriber<Object>((CoreSubscriber<? super Flux<? super T>>)actual, this.size, this.processorQueueSupplier);
        }
        if (this.skip > this.size) {
            return new WindowSkipSubscriber<Object>((CoreSubscriber<? super Flux<? super T>>)actual, this.size, this.skip, this.processorQueueSupplier);
        }
        return new WindowOverlapSubscriber<Object>((CoreSubscriber<? super Flux<? super T>>)actual, this.size, this.skip, this.processorQueueSupplier, (Queue<Sinks.Many<? super T>>)this.overflowQueueSupplier.get());
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class WindowExactSubscriber<T> implements Disposable, InnerOperator<T, Flux<T>>
    {
        final CoreSubscriber<? super Flux<T>> actual;
        final Supplier<? extends Queue<T>> processorQueueSupplier;
        final int size;
        volatile int cancelled;
        static final AtomicIntegerFieldUpdater<WindowExactSubscriber> CANCELLED;
        volatile int windowCount;
        static final AtomicIntegerFieldUpdater<WindowExactSubscriber> WINDOW_COUNT;
        int index;
        Subscription s;
        Sinks.Many<T> window;
        boolean done;
        
        WindowExactSubscriber(final CoreSubscriber<? super Flux<T>> actual, final int size, final Supplier<? extends Queue<T>> processorQueueSupplier) {
            this.actual = actual;
            this.size = size;
            this.processorQueueSupplier = processorQueueSupplier;
            WindowExactSubscriber.WINDOW_COUNT.lazySet(this, 1);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            int i = this.index;
            Sinks.Many<T> w = this.window;
            if (this.cancelled == 0 && i == 0) {
                WindowExactSubscriber.WINDOW_COUNT.getAndIncrement(this);
                w = Sinks.unsafe().many().unicast().onBackpressureBuffer((Queue<T>)this.processorQueueSupplier.get(), this);
                this.window = w;
                this.actual.onNext(w.asFlux());
            }
            ++i;
            w.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
            if (i == this.size) {
                this.index = 0;
                this.window = null;
                w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
            }
            else {
                this.index = i;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final Sinks.Many<T> w = this.window;
            if (w != null) {
                this.window = null;
                w.emitError(Exceptions.wrapSource(t), Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final Sinks.Many<T> w = this.window;
            if (w != null) {
                this.window = null;
                w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.actual.onComplete();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                final long u = Operators.multiplyCap(this.size, n);
                this.s.request(u);
            }
        }
        
        @Override
        public void cancel() {
            if (WindowExactSubscriber.CANCELLED.compareAndSet(this, 0, 1)) {
                this.dispose();
            }
        }
        
        @Override
        public void dispose() {
            if (WindowExactSubscriber.WINDOW_COUNT.decrementAndGet(this) == 0) {
                this.s.cancel();
            }
        }
        
        @Override
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.actual;
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled == 1 || this.done;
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
            if (key == Scannable.Attr.CAPACITY) {
                return this.size;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.window));
        }
        
        static {
            CANCELLED = AtomicIntegerFieldUpdater.newUpdater(WindowExactSubscriber.class, "cancelled");
            WINDOW_COUNT = AtomicIntegerFieldUpdater.newUpdater(WindowExactSubscriber.class, "windowCount");
        }
    }
    
    static final class WindowSkipSubscriber<T> implements Disposable, InnerOperator<T, Flux<T>>
    {
        final CoreSubscriber<? super Flux<T>> actual;
        final Context ctx;
        final Supplier<? extends Queue<T>> processorQueueSupplier;
        final int size;
        final int skip;
        volatile int cancelled;
        static final AtomicIntegerFieldUpdater<WindowSkipSubscriber> CANCELLED;
        volatile int windowCount;
        static final AtomicIntegerFieldUpdater<WindowSkipSubscriber> WINDOW_COUNT;
        volatile int firstRequest;
        static final AtomicIntegerFieldUpdater<WindowSkipSubscriber> FIRST_REQUEST;
        int index;
        Subscription s;
        Sinks.Many<T> window;
        boolean done;
        
        WindowSkipSubscriber(final CoreSubscriber<? super Flux<T>> actual, final int size, final int skip, final Supplier<? extends Queue<T>> processorQueueSupplier) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.size = size;
            this.skip = skip;
            this.processorQueueSupplier = processorQueueSupplier;
            WindowSkipSubscriber.WINDOW_COUNT.lazySet(this, 1);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return;
            }
            int i = this.index;
            Sinks.Many<T> w = this.window;
            if (i == 0) {
                WindowSkipSubscriber.WINDOW_COUNT.getAndIncrement(this);
                w = Sinks.unsafe().many().unicast().onBackpressureBuffer((Queue<T>)this.processorQueueSupplier.get(), this);
                this.window = w;
                this.actual.onNext(w.asFlux());
            }
            ++i;
            if (w != null) {
                w.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
            }
            else {
                Operators.onDiscard(t, this.ctx);
            }
            if (i == this.size) {
                this.window = null;
                if (w != null) {
                    w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                }
            }
            if (i == this.skip) {
                this.index = 0;
            }
            else {
                this.index = i;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.done = true;
            final Sinks.Many<T> w = this.window;
            if (w != null) {
                this.window = null;
                w.emitError(Exceptions.wrapSource(t), Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final Sinks.Many<T> w = this.window;
            if (w != null) {
                this.window = null;
                w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.actual.onComplete();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                if (this.firstRequest == 0 && WindowSkipSubscriber.FIRST_REQUEST.compareAndSet(this, 0, 1)) {
                    final long u = Operators.multiplyCap(this.size, n);
                    final long v = Operators.multiplyCap(this.skip - this.size, n - 1L);
                    final long w = Operators.addCap(u, v);
                    this.s.request(w);
                }
                else {
                    final long u = Operators.multiplyCap(this.skip, n);
                    this.s.request(u);
                }
            }
        }
        
        @Override
        public void cancel() {
            if (WindowSkipSubscriber.CANCELLED.compareAndSet(this, 0, 1)) {
                this.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled == 1 || this.done;
        }
        
        @Override
        public void dispose() {
            if (WindowSkipSubscriber.WINDOW_COUNT.decrementAndGet(this) == 0) {
                this.s.cancel();
            }
        }
        
        @Override
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.actual;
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
            if (key == Scannable.Attr.CAPACITY) {
                return this.size;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.window));
        }
        
        static {
            CANCELLED = AtomicIntegerFieldUpdater.newUpdater(WindowSkipSubscriber.class, "cancelled");
            WINDOW_COUNT = AtomicIntegerFieldUpdater.newUpdater(WindowSkipSubscriber.class, "windowCount");
            FIRST_REQUEST = AtomicIntegerFieldUpdater.newUpdater(WindowSkipSubscriber.class, "firstRequest");
        }
    }
    
    static final class WindowOverlapSubscriber<T> extends ArrayDeque<Sinks.Many<T>> implements Disposable, InnerOperator<T, Flux<T>>
    {
        final CoreSubscriber<? super Flux<T>> actual;
        final Supplier<? extends Queue<T>> processorQueueSupplier;
        final Queue<Sinks.Many<T>> queue;
        final int size;
        final int skip;
        volatile int cancelled;
        static final AtomicIntegerFieldUpdater<WindowOverlapSubscriber> CANCELLED;
        volatile int windowCount;
        static final AtomicIntegerFieldUpdater<WindowOverlapSubscriber> WINDOW_COUNT;
        volatile int firstRequest;
        static final AtomicIntegerFieldUpdater<WindowOverlapSubscriber> FIRST_REQUEST;
        volatile long requested;
        static final AtomicLongFieldUpdater<WindowOverlapSubscriber> REQUESTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<WindowOverlapSubscriber> WIP;
        int index;
        int produced;
        Subscription s;
        volatile boolean done;
        Throwable error;
        
        WindowOverlapSubscriber(final CoreSubscriber<? super Flux<T>> actual, final int size, final int skip, final Supplier<? extends Queue<T>> processorQueueSupplier, final Queue<Sinks.Many<T>> overflowQueue) {
            this.actual = actual;
            this.size = size;
            this.skip = skip;
            this.processorQueueSupplier = processorQueueSupplier;
            WindowOverlapSubscriber.WINDOW_COUNT.lazySet(this, 1);
            this.queue = overflowQueue;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            int i = this.index;
            if (i == 0 && this.cancelled == 0) {
                WindowOverlapSubscriber.WINDOW_COUNT.getAndIncrement(this);
                final Sinks.Many<T> w = Sinks.unsafe().many().unicast().onBackpressureBuffer((Queue<T>)this.processorQueueSupplier.get(), this);
                this.offer(w);
                this.queue.offer(w);
                this.drain();
            }
            ++i;
            for (final Sinks.Many<T> w2 : this) {
                w2.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
            }
            final int p = this.produced + 1;
            if (p == this.size) {
                this.produced = p - this.skip;
                final Sinks.Many<T> w2 = this.poll();
                if (w2 != null) {
                    w2.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                }
            }
            else {
                this.produced = p;
            }
            if (i == this.skip) {
                this.index = 0;
            }
            else {
                this.index = i;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            for (final Sinks.Many<T> w : this) {
                w.emitError(Exceptions.wrapSource(t), Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.clear();
            this.error = t;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            for (final Sinks.Many<T> w : this) {
                w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.clear();
            this.drain();
        }
        
        void drain() {
            if (WindowOverlapSubscriber.WIP.getAndIncrement(this) != 0) {
                return;
            }
            final Subscriber<? super Flux<T>> a = this.actual;
            final Queue<Sinks.Many<T>> q = this.queue;
            int missed = 1;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; e != r; ++e) {
                    final boolean d = this.done;
                    final Sinks.Many<T> t = q.poll();
                    final boolean empty = t == null;
                    if (this.checkTerminated(d, empty, a, q)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(t.asFlux());
                }
                if (e == r && this.checkTerminated(this.done, q.isEmpty(), a, q)) {
                    return;
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    WindowOverlapSubscriber.REQUESTED.addAndGet(this, -e);
                }
                missed = WindowOverlapSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final Queue<?> q) {
            if (this.cancelled == 1) {
                q.clear();
                return true;
            }
            if (d) {
                final Throwable e = this.error;
                if (e != null) {
                    q.clear();
                    a.onError(e);
                    return true;
                }
                if (empty) {
                    a.onComplete();
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(WindowOverlapSubscriber.REQUESTED, this, n);
                if (this.firstRequest == 0 && WindowOverlapSubscriber.FIRST_REQUEST.compareAndSet(this, 0, 1)) {
                    final long u = Operators.multiplyCap(this.skip, n - 1L);
                    final long v = Operators.addCap(this.size, u);
                    this.s.request(v);
                }
                else {
                    final long u = Operators.multiplyCap(this.skip, n);
                    this.s.request(u);
                }
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (WindowOverlapSubscriber.CANCELLED.compareAndSet(this, 0, 1)) {
                this.dispose();
            }
        }
        
        @Override
        public void dispose() {
            if (WindowOverlapSubscriber.WINDOW_COUNT.decrementAndGet(this) == 0) {
                this.s.cancel();
            }
        }
        
        @Override
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.actual;
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled == 1 || this.done;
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
            if (key == Scannable.Attr.CAPACITY) {
                return this.size;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.LARGE_BUFFERED) {
                return this.queue.size() + (long)this.size();
            }
            if (key == Scannable.Attr.BUFFERED) {
                final long realBuffered = this.queue.size() + (long)this.size();
                if (realBuffered < 2147483647L) {
                    return (int)realBuffered;
                }
                return Integer.MIN_VALUE;
            }
            else {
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
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.toArray()).map((Function<? super Object, ? extends Scannable>)Scannable::from);
        }
        
        static {
            CANCELLED = AtomicIntegerFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "cancelled");
            WINDOW_COUNT = AtomicIntegerFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "windowCount");
            FIRST_REQUEST = AtomicIntegerFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "firstRequest");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "wip");
        }
    }
}
