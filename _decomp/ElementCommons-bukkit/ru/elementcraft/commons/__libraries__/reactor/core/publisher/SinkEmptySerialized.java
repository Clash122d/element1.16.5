// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.stream.Stream;
import java.util.Objects;

class SinkEmptySerialized<T> extends SinksSpecs.AbstractSerializedSink implements InternalEmptySink<T>, ContextHolder
{
    final Sinks.Empty<T> sink;
    final ContextHolder contextHolder;
    
    SinkEmptySerialized(final Sinks.Empty<T> sink, final ContextHolder contextHolder) {
        this.sink = sink;
        this.contextHolder = contextHolder;
    }
    
    @Override
    public final Sinks.EmitResult tryEmitEmpty() {
        final Thread currentThread = Thread.currentThread();
        if (!this.tryAcquire(currentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.sink.tryEmitEmpty();
        }
        finally {
            if (SinkEmptySerialized.WIP.decrementAndGet(this) == 0) {
                SinkEmptySerialized.LOCKED_AT.compareAndSet(this, currentThread, null);
            }
        }
    }
    
    @Override
    public final Sinks.EmitResult tryEmitError(final Throwable t) {
        Objects.requireNonNull(t, "t is null in sink.error(t)");
        final Thread currentThread = Thread.currentThread();
        if (!this.tryAcquire(currentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.sink.tryEmitError(t);
        }
        finally {
            if (SinkEmptySerialized.WIP.decrementAndGet(this) == 0) {
                SinkEmptySerialized.LOCKED_AT.compareAndSet(this, currentThread, null);
            }
        }
    }
    
    @Override
    public int currentSubscriberCount() {
        return this.sink.currentSubscriberCount();
    }
    
    @Override
    public Mono<T> asMono() {
        return this.sink.asMono();
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return this.sink.inners();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        return this.sink.scanUnsafe(key);
    }
    
    @Override
    public Context currentContext() {
        return this.contextHolder.currentContext();
    }
}
