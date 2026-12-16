// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;

final class SinkManyUnicastNoBackpressure<T> extends Flux<T> implements InternalManySink<T>, Subscription, ContextHolder
{
    volatile State state;
    private static final AtomicReferenceFieldUpdater<SinkManyUnicastNoBackpressure, State> STATE;
    private volatile CoreSubscriber<? super T> actual;
    volatile long requested;
    static final AtomicLongFieldUpdater<SinkManyUnicastNoBackpressure> REQUESTED;
    
    public static <E> SinkManyUnicastNoBackpressure<E> create() {
        return new SinkManyUnicastNoBackpressure<E>();
    }
    
    SinkManyUnicastNoBackpressure() {
        this.actual = null;
        SinkManyUnicastNoBackpressure.STATE.lazySet(this, State.INITIAL);
    }
    
    @Override
    public int currentSubscriberCount() {
        return (this.state == State.SUBSCRIBED) ? 1 : 0;
    }
    
    @Override
    public Flux<T> asFlux() {
        return this;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Objects.requireNonNull(actual, "subscribe");
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        if (!SinkManyUnicastNoBackpressure.STATE.compareAndSet(this, State.INITIAL, State.SUBSCRIBED)) {
            Operators.reportThrowInSubscribe(wrapped, new IllegalStateException("Unicast Sinks.Many allows only a single Subscriber"));
            return;
        }
        (this.actual = wrapped).onSubscribe(this);
    }
    
    @Override
    public void request(final long n) {
        if (Operators.validate(n)) {
            Operators.addCap(SinkManyUnicastNoBackpressure.REQUESTED, this, n);
        }
    }
    
    @Override
    public void cancel() {
        if (SinkManyUnicastNoBackpressure.STATE.getAndSet(this, State.CANCELLED) == State.SUBSCRIBED) {
            this.actual = null;
        }
    }
    
    @Override
    public Context currentContext() {
        final CoreSubscriber<? super T> actual = this.actual;
        return (actual != null) ? actual.currentContext() : Context.empty();
    }
    
    @Override
    public Sinks.EmitResult tryEmitNext(final T t) {
        Objects.requireNonNull(t, "t");
        switch (this.state) {
            case INITIAL: {
                return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
            }
            case SUBSCRIBED: {
                if (this.requested == 0L) {
                    return Sinks.EmitResult.FAIL_OVERFLOW;
                }
                this.actual.onNext(t);
                Operators.produced(SinkManyUnicastNoBackpressure.REQUESTED, this, 1L);
                return Sinks.EmitResult.OK;
            }
            case TERMINATED: {
                return Sinks.EmitResult.FAIL_TERMINATED;
            }
            case CANCELLED: {
                return Sinks.EmitResult.FAIL_CANCELLED;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    @Override
    public Sinks.EmitResult tryEmitError(final Throwable t) {
        Objects.requireNonNull(t, "t");
        State s;
        do {
            s = this.state;
            switch (s) {
                case INITIAL: {
                    return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
                }
                case SUBSCRIBED: {
                    continue;
                }
                case TERMINATED: {
                    return Sinks.EmitResult.FAIL_TERMINATED;
                }
                case CANCELLED: {
                    return Sinks.EmitResult.FAIL_CANCELLED;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        } while (!SinkManyUnicastNoBackpressure.STATE.compareAndSet(this, s, State.TERMINATED));
        this.actual.onError(t);
        this.actual = null;
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public Sinks.EmitResult tryEmitComplete() {
        State s;
        do {
            s = this.state;
            switch (s) {
                case INITIAL: {
                    return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
                }
                case SUBSCRIBED: {
                    continue;
                }
                case TERMINATED: {
                    return Sinks.EmitResult.FAIL_TERMINATED;
                }
                case CANCELLED: {
                    return Sinks.EmitResult.FAIL_CANCELLED;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        } while (!SinkManyUnicastNoBackpressure.STATE.compareAndSet(this, s, State.TERMINATED));
        this.actual.onComplete();
        this.actual = null;
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        final CoreSubscriber<? super T> a = this.actual;
        return (a == null) ? Stream.empty() : Stream.of(Scannable.from(a));
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.ACTUAL) {
            return this.actual;
        }
        if (key == Scannable.Attr.TERMINATED) {
            return this.state == State.TERMINATED;
        }
        if (key == Scannable.Attr.CANCELLED) {
            return this.state == State.CANCELLED;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    static {
        STATE = AtomicReferenceFieldUpdater.newUpdater(SinkManyUnicastNoBackpressure.class, State.class, "state");
        REQUESTED = AtomicLongFieldUpdater.newUpdater(SinkManyUnicastNoBackpressure.class, "requested");
    }
    
    enum State
    {
        INITIAL, 
        SUBSCRIBED, 
        TERMINATED, 
        CANCELLED;
    }
}
