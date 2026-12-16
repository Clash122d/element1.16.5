// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.stream.Stream;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class SinkManyUnicast<T> extends Flux<T> implements InternalManySink<T>, Disposable, QueueSubscription<T>, Fuseable
{
    final Queue<T> queue;
    volatile Disposable onTerminate;
    static final AtomicReferenceFieldUpdater<SinkManyUnicast, Disposable> ON_TERMINATE;
    volatile boolean done;
    volatile boolean subscriptionDelivered;
    Throwable error;
    boolean hasDownstream;
    volatile CoreSubscriber<? super T> actual;
    volatile boolean cancelled;
    volatile int once;
    static final AtomicIntegerFieldUpdater<SinkManyUnicast> ONCE;
    volatile int wip;
    static final AtomicIntegerFieldUpdater<SinkManyUnicast> WIP;
    volatile int discardGuard;
    static final AtomicIntegerFieldUpdater<SinkManyUnicast> DISCARD_GUARD;
    volatile long requested;
    static final AtomicLongFieldUpdater<SinkManyUnicast> REQUESTED;
    boolean outputFused;
    
    static <E> SinkManyUnicast<E> create() {
        return new SinkManyUnicast<E>((Queue<E>)Queues.unbounded().get());
    }
    
    static <E> SinkManyUnicast<E> create(final Queue<E> queue) {
        return new SinkManyUnicast<E>(Hooks.wrapQueue(queue));
    }
    
    static <E> SinkManyUnicast<E> create(final Queue<E> queue, final Disposable endcallback) {
        return new SinkManyUnicast<E>(Hooks.wrapQueue(queue), endcallback);
    }
    
    SinkManyUnicast(final Queue<T> queue) {
        this.queue = Objects.requireNonNull(queue, "queue");
        this.onTerminate = null;
    }
    
    SinkManyUnicast(final Queue<T> queue, final Disposable onTerminate) {
        this.queue = Objects.requireNonNull(queue, "queue");
        this.onTerminate = Objects.requireNonNull(onTerminate, "onTerminate");
    }
    
    @Override
    public Stream<Scannable> inners() {
        return this.hasDownstream ? Stream.of(Scannable.from(this.actual)) : Stream.empty();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (Scannable.Attr.ACTUAL == key) {
            return this.actual;
        }
        if (Scannable.Attr.BUFFERED == key) {
            return this.queue.size();
        }
        if (Scannable.Attr.CAPACITY == key) {
            return Queues.capacity(this.queue);
        }
        if (Scannable.Attr.PREFETCH == key) {
            return Integer.MAX_VALUE;
        }
        if (Scannable.Attr.CANCELLED == key) {
            return this.cancelled;
        }
        if (Scannable.Attr.TERMINATED == key) {
            return this.done;
        }
        if (Scannable.Attr.ERROR == key) {
            return this.error;
        }
        if (InternalProducerAttr.INSTANCE == key) {
            return true;
        }
        return null;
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
        return this;
    }
    
    void doTerminate() {
        final Disposable r = this.onTerminate;
        if (r != null && SinkManyUnicast.ON_TERMINATE.compareAndSet(this, r, null)) {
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
                SinkManyUnicast.REQUESTED.addAndGet(this, -e);
            }
            missed = SinkManyUnicast.WIP.addAndGet(this, -missed);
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
            missed = SinkManyUnicast.WIP.addAndGet(this, -missed);
            if (missed == 0) {
                return;
            }
        }
        this.clear();
        this.hasDownstream = false;
    }
    
    void drain(@Nullable final T dataSignalOfferedBeforeDrain) {
        if (SinkManyUnicast.WIP.getAndIncrement(this) != 0) {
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
        while (!this.subscriptionDelivered) {
            missed = SinkManyUnicast.WIP.addAndGet(this, -missed);
            if (missed == 0) {
                return;
            }
        }
        final CoreSubscriber<? super T> a = this.actual;
        if (this.outputFused) {
            this.drainFused(a);
        }
        else {
            this.drainRegular(a);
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
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        if (this.once == 0 && SinkManyUnicast.ONCE.compareAndSet(this, 0, 1)) {
            this.hasDownstream = true;
            (this.actual = wrapped).onSubscribe(this);
            this.subscriptionDelivered = true;
            if (this.cancelled) {
                this.hasDownstream = false;
            }
            else {
                this.drain(null);
            }
        }
        else {
            Operators.error(wrapped, new IllegalStateException("Sinks.many().unicast() sinks only allow a single Subscriber"));
        }
    }
    
    @Override
    public void request(final long n) {
        if (Operators.validate(n)) {
            Operators.addCap(SinkManyUnicast.REQUESTED, this, n);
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
        if (SinkManyUnicast.WIP.getAndIncrement(this) == 0) {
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
        if (SinkManyUnicast.DISCARD_GUARD.getAndIncrement(this) != 0) {
            return;
        }
        int missed = 1;
        while (true) {
            Operators.onDiscardQueueWithClear(this.queue, this.currentContext(), null);
            final int dg = this.discardGuard;
            if (missed == dg) {
                missed = SinkManyUnicast.DISCARD_GUARD.addAndGet(this, -missed);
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
    public void dispose() {
        this.emitError(new CancellationException("Disposed"), Sinks.EmitFailureHandler.FAIL_FAST);
    }
    
    @Override
    public boolean isDisposed() {
        return this.cancelled || this.done;
    }
    
    static {
        ON_TERMINATE = AtomicReferenceFieldUpdater.newUpdater(SinkManyUnicast.class, Disposable.class, "onTerminate");
        ONCE = AtomicIntegerFieldUpdater.newUpdater(SinkManyUnicast.class, "once");
        WIP = AtomicIntegerFieldUpdater.newUpdater(SinkManyUnicast.class, "wip");
        DISCARD_GUARD = AtomicIntegerFieldUpdater.newUpdater(SinkManyUnicast.class, "discardGuard");
        REQUESTED = AtomicLongFieldUpdater.newUpdater(SinkManyUnicast.class, "requested");
    }
}
