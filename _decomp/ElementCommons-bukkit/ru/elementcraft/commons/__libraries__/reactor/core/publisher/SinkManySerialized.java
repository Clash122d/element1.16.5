// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class SinkManySerialized<T> extends SinksSpecs.AbstractSerializedSink implements InternalManySink<T>, Scannable
{
    final Sinks.Many<T> sink;
    final ContextHolder contextHolder;
    
    SinkManySerialized(final Sinks.Many<T> sink, final ContextHolder contextHolder) {
        this.sink = sink;
        this.contextHolder = contextHolder;
    }
    
    @Override
    public int currentSubscriberCount() {
        return this.sink.currentSubscriberCount();
    }
    
    @Override
    public Flux<T> asFlux() {
        return this.sink.asFlux();
    }
    
    @Override
    public Context currentContext() {
        return this.contextHolder.currentContext();
    }
    
    public boolean isCancelled() {
        return Scannable.from(this.sink).scanOrDefault(Attr.CANCELLED, false);
    }
    
    @Override
    public Sinks.EmitResult tryEmitComplete() {
        final Thread currentThread = Thread.currentThread();
        if (!this.tryAcquire(currentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.sink.tryEmitComplete();
        }
        finally {
            if (SinkManySerialized.WIP.decrementAndGet(this) == 0) {
                SinkManySerialized.LOCKED_AT.compareAndSet(this, currentThread, null);
            }
        }
    }
    
    @Override
    public Sinks.EmitResult tryEmitError(final Throwable t) {
        Objects.requireNonNull(t, "t is null in sink.error(t)");
        final Thread currentThread = Thread.currentThread();
        if (!this.tryAcquire(currentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.sink.tryEmitError(t);
        }
        finally {
            if (SinkManySerialized.WIP.decrementAndGet(this) == 0) {
                SinkManySerialized.LOCKED_AT.compareAndSet(this, currentThread, null);
            }
        }
    }
    
    @Override
    public Sinks.EmitResult tryEmitNext(final T t) {
        Objects.requireNonNull(t, "t is null in sink.next(t)");
        final Thread currentThread = Thread.currentThread();
        if (!this.tryAcquire(currentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.sink.tryEmitNext(t);
        }
        finally {
            if (SinkManySerialized.WIP.decrementAndGet(this) == 0) {
                SinkManySerialized.LOCKED_AT.compareAndSet(this, currentThread, null);
            }
        }
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        return this.sink.scanUnsafe(key);
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Scannable.from(this.sink).inners();
    }
    
    @Override
    public String toString() {
        return this.sink.toString();
    }
}
