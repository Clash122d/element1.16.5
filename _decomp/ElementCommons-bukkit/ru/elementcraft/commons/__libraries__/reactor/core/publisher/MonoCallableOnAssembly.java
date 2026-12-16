// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.time.Duration;
import java.util.concurrent.Callable;

final class MonoCallableOnAssembly<T> extends InternalMonoOperator<T, T> implements Callable<T>, AssemblyOp
{
    final FluxOnAssembly.AssemblySnapshot stacktrace;
    
    MonoCallableOnAssembly(final Mono<? extends T> source, final FluxOnAssembly.AssemblySnapshot stacktrace) {
        super(source);
        this.stacktrace = stacktrace;
    }
    
    @Nullable
    @Override
    public T block() {
        return this.block(Duration.ZERO);
    }
    
    @Nullable
    @Override
    public T block(final Duration timeout) {
        try {
            return ((Callable)this.source).call();
        }
        catch (final Throwable e) {
            throw Exceptions.propagate(e);
        }
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            final Fuseable.ConditionalSubscriber<? super T> cs = (Fuseable.ConditionalSubscriber)actual;
            return new FluxOnAssembly.OnAssemblyConditionalSubscriber<Object>(cs, this.stacktrace, this.source, this);
        }
        return new FluxOnAssembly.OnAssemblySubscriber<Object>(actual, this.stacktrace, this.source, this);
    }
    
    @Nullable
    @Override
    public T call() throws Exception {
        return ((Callable)this.source).call();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.ACTUAL_METADATA) {
            return !this.stacktrace.isCheckpoint;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public String stepName() {
        return this.stacktrace.operatorAssemblyInformation();
    }
    
    @Override
    public String toString() {
        return this.stacktrace.operatorAssemblyInformation();
    }
}
