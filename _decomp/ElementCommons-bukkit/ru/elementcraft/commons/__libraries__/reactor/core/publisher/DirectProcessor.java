// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

@Deprecated
public final class DirectProcessor<T> extends FluxProcessor<T, T> implements DirectInnerContainer<T>
{
    private volatile SinkManyBestEffort.DirectInner<T>[] subscribers;
    private static final AtomicReferenceFieldUpdater<DirectProcessor, SinkManyBestEffort.DirectInner[]> SUBSCRIBERS;
    Throwable error;
    
    @Deprecated
    public static <E> DirectProcessor<E> create() {
        return new DirectProcessor<E>();
    }
    
    DirectProcessor() {
        this.subscribers = SinkManyBestEffort.EMPTY;
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public Context currentContext() {
        return Operators.multiSubscribersContext(this.subscribers);
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        Objects.requireNonNull(s, "s");
        if (this.subscribers != SinkManyBestEffort.TERMINATED) {
            s.request(Long.MAX_VALUE);
        }
        else {
            s.cancel();
        }
    }
    
    @Override
    public void onComplete() {
        final Sinks.EmitResult emitResult = this.tryEmitComplete();
    }
    
    private void emitComplete() {
        final Sinks.EmitResult emitResult = this.tryEmitComplete();
    }
    
    private Sinks.EmitResult tryEmitComplete() {
        final SinkManyBestEffort.DirectInner<T>[] inners = DirectProcessor.SUBSCRIBERS.getAndSet(this, SinkManyBestEffort.TERMINATED);
        if (inners == SinkManyBestEffort.TERMINATED) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        for (final SinkManyBestEffort.DirectInner<?> s : inners) {
            s.emitComplete();
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public void onError(final Throwable throwable) {
        this.emitError(throwable);
    }
    
    private void emitError(final Throwable error) {
        final Sinks.EmitResult result = this.tryEmitError(error);
        if (result == Sinks.EmitResult.FAIL_TERMINATED) {
            Operators.onErrorDroppedMulticast(error, this.subscribers);
        }
    }
    
    private Sinks.EmitResult tryEmitError(final Throwable t) {
        Objects.requireNonNull(t, "t");
        final SinkManyBestEffort.DirectInner<T>[] inners = DirectProcessor.SUBSCRIBERS.getAndSet(this, SinkManyBestEffort.TERMINATED);
        if (inners == SinkManyBestEffort.TERMINATED) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.error = t;
        for (final SinkManyBestEffort.DirectInner<?> s : inners) {
            s.emitError(t);
        }
        return Sinks.EmitResult.OK;
    }
    
    private void emitNext(final T value) {
        switch (this.tryEmitNext(value)) {
            case FAIL_ZERO_SUBSCRIBER: {
                break;
            }
            case FAIL_OVERFLOW: {
                Operators.onDiscard(value, this.currentContext());
                this.emitError(Exceptions.failWithOverflow("Backpressure overflow during Sinks.Many#emitNext"));
                break;
            }
            case FAIL_CANCELLED: {
                Operators.onDiscard(value, this.currentContext());
                break;
            }
            case FAIL_TERMINATED: {
                Operators.onNextDroppedMulticast(value, this.subscribers);
                break;
            }
            case OK: {
                break;
            }
            default: {
                throw new IllegalStateException("unexpected return code");
            }
        }
    }
    
    @Override
    public void onNext(final T t) {
        this.emitNext(t);
    }
    
    private Sinks.EmitResult tryEmitNext(final T t) {
        Objects.requireNonNull(t, "t");
        final SinkManyBestEffort.DirectInner<T>[] inners = this.subscribers;
        if (inners == SinkManyBestEffort.TERMINATED) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (inners == SinkManyBestEffort.EMPTY) {
            return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        for (final SinkManyBestEffort.DirectInner<T> s : inners) {
            s.directEmitNext(t);
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    protected boolean isIdentityProcessor() {
        return true;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Objects.requireNonNull(actual, "subscribe");
        final SinkManyBestEffort.DirectInner<T> p = new SinkManyBestEffort.DirectInner<T>(actual, this);
        actual.onSubscribe(p);
        if (this.add(p)) {
            if (p.isCancelled()) {
                this.remove(p);
            }
        }
        else {
            final Throwable e = this.error;
            if (e != null) {
                actual.onError(e);
            }
            else {
                actual.onComplete();
            }
        }
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.of((Scannable[])this.subscribers);
    }
    
    @Override
    public boolean isTerminated() {
        return SinkManyBestEffort.TERMINATED == this.subscribers;
    }
    
    @Override
    public long downstreamCount() {
        return this.subscribers.length;
    }
    
    @Override
    public boolean add(final SinkManyBestEffort.DirectInner<T> s) {
        SinkManyBestEffort.DirectInner<T>[] a = this.subscribers;
        if (a == SinkManyBestEffort.TERMINATED) {
            return false;
        }
        synchronized (this) {
            a = this.subscribers;
            if (a == SinkManyBestEffort.TERMINATED) {
                return false;
            }
            final int len = a.length;
            final SinkManyBestEffort.DirectInner<T>[] b = new SinkManyBestEffort.DirectInner[len + 1];
            System.arraycopy(a, 0, b, 0, len);
            b[len] = s;
            this.subscribers = b;
            return true;
        }
    }
    
    @Override
    public void remove(final SinkManyBestEffort.DirectInner<T> s) {
        SinkManyBestEffort.DirectInner<T>[] a = this.subscribers;
        if (a == SinkManyBestEffort.TERMINATED || a == SinkManyBestEffort.EMPTY) {
            return;
        }
        synchronized (this) {
            a = this.subscribers;
            if (a == SinkManyBestEffort.TERMINATED || a == SinkManyBestEffort.EMPTY) {
                return;
            }
            final int len = a.length;
            int j = -1;
            for (int i = 0; i < len; ++i) {
                if (a[i] == s) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            if (len == 1) {
                this.subscribers = SinkManyBestEffort.EMPTY;
                return;
            }
            final SinkManyBestEffort.DirectInner<T>[] b = new SinkManyBestEffort.DirectInner[len - 1];
            System.arraycopy(a, 0, b, 0, j);
            System.arraycopy(a, j + 1, b, j, len - j - 1);
            this.subscribers = b;
        }
    }
    
    @Override
    public boolean hasDownstreams() {
        final SinkManyBestEffort.DirectInner<T>[] s = this.subscribers;
        return s != SinkManyBestEffort.EMPTY && s != SinkManyBestEffort.TERMINATED;
    }
    
    @Nullable
    @Override
    public Throwable getError() {
        if (this.subscribers == SinkManyBestEffort.TERMINATED) {
            return this.error;
        }
        return null;
    }
    
    static {
        SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(DirectProcessor.class, (Class<SinkManyBestEffort.DirectInner[]>)SinkManyBestEffort.DirectInner[].class, "subscribers");
    }
}
