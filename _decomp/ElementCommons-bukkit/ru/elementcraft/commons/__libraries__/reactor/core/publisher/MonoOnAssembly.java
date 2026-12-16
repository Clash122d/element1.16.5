// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoOnAssembly<T> extends InternalMonoOperator<T, T> implements Fuseable, AssemblyOp
{
    final FluxOnAssembly.AssemblySnapshot stacktrace;
    
    MonoOnAssembly(final Mono<? extends T> source, final FluxOnAssembly.AssemblySnapshot stacktrace) {
        super(source);
        this.stacktrace = stacktrace;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof ConditionalSubscriber) {
            final ConditionalSubscriber<? super T> cs = (ConditionalSubscriber)actual;
            return new FluxOnAssembly.OnAssemblyConditionalSubscriber<Object>(cs, this.stacktrace, this.source, this);
        }
        return new FluxOnAssembly.OnAssemblySubscriber<Object>(actual, this.stacktrace, this.source, this);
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
