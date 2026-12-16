// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;

public class SinkOneSerialized<T> extends SinkEmptySerialized<T> implements InternalOneSink<T>, ContextHolder
{
    final Sinks.One<T> sinkOne;
    
    public SinkOneSerialized(final Sinks.One<T> sinkOne, final ContextHolder contextHolder) {
        super(sinkOne, contextHolder);
        this.sinkOne = sinkOne;
    }
    
    @Override
    public Sinks.EmitResult tryEmitValue(final T t) {
        final Thread currentThread = Thread.currentThread();
        if (!this.tryAcquire(currentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.sinkOne.tryEmitValue(t);
        }
        finally {
            if (SinkOneSerialized.WIP.decrementAndGet(this) == 0) {
                SinkOneSerialized.LOCKED_AT.compareAndSet(this, currentThread, null);
            }
        }
    }
}
