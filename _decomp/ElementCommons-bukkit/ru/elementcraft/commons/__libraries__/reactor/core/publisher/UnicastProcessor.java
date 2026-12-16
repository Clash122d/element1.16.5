// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.stream.Stream;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

@Deprecated
public final class UnicastProcessor<T> extends FluxProcessor<T, T> implements QueueSubscription<T>, Fuseable, InnerOperator<T, T>, InternalManySink<T>
{
    final Queue<T> queue;
    final Consumer<? super T> onOverflow;
    volatile Disposable onTerminate;
    static final AtomicReferenceFieldUpdater<UnicastProcessor, Disposable> ON_TERMINATE;
    volatile boolean done;
    Throwable error;
    boolean hasDownstream;
    volatile CoreSubscriber<? super T> actual;
    volatile boolean cancelled;
    volatile int once;
    static final AtomicIntegerFieldUpdater<UnicastProcessor> ONCE;
    volatile int wip;
    static final AtomicIntegerFieldUpdater<UnicastProcessor> WIP;
    volatile int discardGuard;
    static final AtomicIntegerFieldUpdater<UnicastProcessor> DISCARD_GUARD;
    volatile long requested;
    static final AtomicLongFieldUpdater<UnicastProcessor> REQUESTED;
    boolean outputFused;
    
    @Deprecated
    public static <E> UnicastProcessor<E> create() {
        return new UnicastProcessor<E>((Queue<E>)Queues.unbounded().get());
    }
    
    @Deprecated
    public static <E> UnicastProcessor<E> create(final Queue<E> queue) {
        return new UnicastProcessor<E>(Hooks.wrapQueue(queue));
    }
    
    @Deprecated
    public static <E> UnicastProcessor<E> create(final Queue<E> queue, final Disposable endcallback) {
        return new UnicastProcessor<E>(Hooks.wrapQueue(queue), endcallback);
    }
    
    @Deprecated
    public static <E> UnicastProcessor<E> create(final Queue<E> queue, final Consumer<? super E> onOverflow, final Disposable endcallback) {
        return new UnicastProcessor<E>(Hooks.wrapQueue(queue), onOverflow, endcallback);
    }
    
    public UnicastProcessor(final Queue<T> queue) {
        this.queue = Objects.requireNonNull(queue, "queue");
        this.onTerminate = null;
        this.onOverflow = null;
    }
    
    public UnicastProcessor(final Queue<T> queue, final Disposable onTerminate) {
        this.queue = Objects.requireNonNull(queue, "queue");
        this.onTerminate = Objects.requireNonNull(onTerminate, "onTerminate");
        this.onOverflow = null;
    }
    
    @Deprecated
    public UnicastProcessor(final Queue<T> queue, final Consumer<? super T> onOverflow, final Disposable onTerminate) {
        this.queue = Objects.requireNonNull(queue, "queue");
        this.onOverflow = Objects.requireNonNull(onOverflow, "onOverflow");
        this.onTerminate = Objects.requireNonNull(onTerminate, "onTerminate");
    }
    
    @Override
    public int getBufferSize() {
        return Queues.capacity(this.queue);
    }
    
    @Override
    public Stream<Scannable> inners() {
        return this.hasDownstream ? Stream.of(Scannable.from(this.actual)) : Stream.empty();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (Scannable.Attr.ACTUAL == key) {
            return this.actual();
        }
        if (Scannable.Attr.BUFFERED == key) {
            return this.queue.size();
        }
        if (Scannable.Attr.PREFETCH == key) {
            return Integer.MAX_VALUE;
        }
        if (Scannable.Attr.CANCELLED == key) {
            return this.cancelled;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public void onComplete() {
        final Sinks.EmitResult emitResult = this.tryEmitComplete();
    }
    
    @Override
    public Sinks.EmitResult tryEmitComplete() {
        if (this.done) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (this.cancelled) {
            return Sinks.EmitResult.FAIL_CANCELLED;
        }
        this.done = true;
        this.doTerminate();
        this.drain(null);
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public void onError(final Throwable throwable) {
        this.emitError(throwable, Sinks.EmitFailureHandler.FAIL_FAST);
    }
    
    @Override
    public Sinks.EmitResult tryEmitError(final Throwable t) {
        if (this.done) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (this.cancelled) {
            return Sinks.EmitResult.FAIL_CANCELLED;
        }
        this.error = t;
        this.done = true;
        this.doTerminate();
        this.drain(null);
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public void onNext(final T t) {
        this.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
    }
    
    @Override
    public void emitNext(final T value, final Sinks.EmitFailureHandler failureHandler) {
        if (this.onOverflow == null) {
            super.emitNext(value, failureHandler);
            return;
        }
        super.emitNext(value, (signalType, emission) -> {
            final boolean shouldRetry = failureHandler.onEmitFailure(SignalType.ON_NEXT, emission);
            if (!shouldRetry) {
                switch (emission) {
                    case FAIL_ZERO_SUBSCRIBER:
                    case FAIL_OVERFLOW: {
                        try {
                            this.onOverflow.accept((Object)value);
                        }
                        catch (final Throwable e) {
                            Exceptions.throwIfFatal(e);
                            this.emitError(e, Sinks.EmitFailureHandler.FAIL_FAST);
                        }
                        break;
                    }
                }
            }
            return shouldRetry;
        });
    }
    
    @Override
    public Sinks.EmitResult tryEmitNext(final T t) {
        if (this.done) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (this.cancelled) {
            return Sinks.EmitResult.FAIL_CANCELLED;
        }
        if (!this.queue.offer(t)) {
            return (this.once > 0) ? Sinks.EmitResult.FAIL_OVERFLOW : Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        this.drain(t);
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public int currentSubscriberCount() {
        return this.hasDownstream ? 1 : 0;
    }
    
    @Override
    public Flux<T> asFlux() {
        return (Flux<T>)this;
    }
    
    @Override
    protected boolean isIdentityProcessor() {
        return true;
    }
    
    void doTerminate() {
        final Disposable r = this.onTerminate;
        if (r != null && UnicastProcessor.ON_TERMINATE.compareAndSet(this, r, null)) {
            r.dispose();
        }
    }
    
    void drainRegular(final CoreSubscriber<? super T> a) {
        int missed = 1;
        final Queue<T> q = this.queue;
        while (true) {
            long r;
            long e;
            for (r = this.requested, e = 0L; r != e; ++e) {
                final boolean d = this.done;
                final T t = q.poll();
                final boolean empty = t == null;
                if (this.checkTerminated(d, empty, a, q, t)) {
                    return;
                }
                if (empty) {
                    break;
                }
                a.onNext(t);
            }
            if (r == e && this.checkTerminated(this.done, q.isEmpty(), a, q, null)) {
                return;
            }
            if (e != 0L && r != Long.MAX_VALUE) {
                UnicastProcessor.REQUESTED.addAndGet(this, -e);
            }
            missed = UnicastProcessor.WIP.addAndGet(this, -missed);
            if (missed == 0) {
                return;
            }
        }
    }
    
    void drainFused(final CoreSubscriber<? super T> a) {
        int missed = 1;
        while (!this.cancelled) {
            final boolean d = this.done;
            a.onNext(null);
            if (d) {
                this.hasDownstream = false;
                final Throwable ex = this.error;
                if (ex != null) {
                    a.onError(ex);
                }
                else {
                    a.onComplete();
                }
                return;
            }
            missed = UnicastProcessor.WIP.addAndGet(this, -missed);
            if (missed == 0) {
                return;
            }
        }
        this.clear();
        this.hasDownstream = false;
    }
    
    void drain(@Nullable final T dataSignalOfferedBeforeDrain) {
        if (UnicastProcessor.WIP.getAndIncrement(this) != 0) {
            if (dataSignalOfferedBeforeDrain != null) {
                if (this.cancelled) {
                    Operators.onDiscard(dataSignalOfferedBeforeDrain, this.actual.currentContext());
                }
                else if (this.done) {
                    Operators.onNextDropped(dataSignalOfferedBeforeDrain, this.currentContext());
                }
            }
            return;
        }
        int missed = 1;
        while (true) {
            final CoreSubscriber<? super T> a = this.actual;
            if (a != null) {
                if (this.outputFused) {
                    this.drainFused(a);
                }
                else {
                    this.drainRegular(a);
                }
                return;
            }
            missed = UnicastProcessor.WIP.addAndGet(this, -missed);
            if (missed == 0) {
                return;
            }
        }
    }
    
    boolean checkTerminated(final boolean d, final boolean empty, final CoreSubscriber<? super T> a, final Queue<T> q, @Nullable final T t) {
        if (this.cancelled) {
            Operators.onDiscard(t, a.currentContext());
            Operators.onDiscardQueueWithClear(q, a.currentContext(), null);
            this.hasDownstream = false;
            return true;
        }
        if (d && empty) {
            final Throwable e = this.error;
            this.hasDownstream = false;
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
    public void onSubscribe(final Subscription s) {
        if (this.done || this.cancelled) {
            s.cancel();
        }
        else {
            s.request(Long.MAX_VALUE);
        }
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public Context currentContext() {
        final CoreSubscriber<? super T> actual = this.actual;
        return (actual != null) ? actual.currentContext() : Context.empty();
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Objects.requireNonNull(actual, "subscribe");
        if (this.once == 0 && UnicastProcessor.ONCE.compareAndSet(this, 0, 1)) {
            this.hasDownstream = true;
            actual.onSubscribe(this);
            this.actual = actual;
            if (this.cancelled) {
                this.hasDownstream = false;
            }
            else {
                this.drain(null);
            }
        }
        else {
            Operators.error(actual, new IllegalStateException("UnicastProcessor allows only a single Subscriber"));
        }
    }
    
    @Override
    public void request(final long n) {
        if (Operators.validate(n)) {
            Operators.addCap(UnicastProcessor.REQUESTED, this, n);
            this.drain(null);
        }
    }
    
    @Override
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.doTerminate();
        if (UnicastProcessor.WIP.getAndIncrement(this) == 0) {
            if (!this.outputFused) {
                Operators.onDiscardQueueWithClear(this.queue, this.currentContext(), null);
            }
            this.hasDownstream = false;
        }
    }
    
    @Nullable
    @Override
    public T poll() {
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
        if (UnicastProcessor.DISCARD_GUARD.getAndIncrement(this) != 0) {
            return;
        }
        int missed = 1;
        while (true) {
            Operators.onDiscardQueueWithClear(this.queue, this.currentContext(), null);
            final int dg = this.discardGuard;
            if (missed == dg) {
                missed = UnicastProcessor.DISCARD_GUARD.addAndGet(this, -missed);
                if (missed == 0) {
                    break;
                }
                continue;
            }
            else {
                missed = dg;
            }
        }
    }
    
    @Override
    public int requestFusion(final int requestedMode) {
        if ((requestedMode & 0x2) != 0x0) {
            this.outputFused = true;
            return 2;
        }
        return 0;
    }
    
    @Override
    public boolean isDisposed() {
        return this.cancelled || this.done;
    }
    
    @Override
    public boolean isTerminated() {
        return this.done;
    }
    
    @Nullable
    @Override
    public Throwable getError() {
        return this.error;
    }
    
    @Override
    public CoreSubscriber<? super T> actual() {
        return this.actual;
    }
    
    @Override
    public long downstreamCount() {
        return this.hasDownstreams() ? 1 : 0;
    }
    
    @Override
    public boolean hasDownstreams() {
        return this.hasDownstream;
    }
    
    static {
        ON_TERMINATE = AtomicReferenceFieldUpdater.newUpdater(UnicastProcessor.class, Disposable.class, "onTerminate");
        ONCE = AtomicIntegerFieldUpdater.newUpdater(UnicastProcessor.class, "once");
        WIP = AtomicIntegerFieldUpdater.newUpdater(UnicastProcessor.class, "wip");
        DISCARD_GUARD = AtomicIntegerFieldUpdater.newUpdater(UnicastProcessor.class, "discardGuard");
        REQUESTED = AtomicLongFieldUpdater.newUpdater(UnicastProcessor.class, "requested");
    }
}
