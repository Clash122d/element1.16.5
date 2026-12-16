// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxCallableOnAssembly<T> extends InternalFluxOperator<T, T> implements Fuseable, Callable<T>, AssemblyOp
{
    final FluxOnAssembly.AssemblySnapshot stacktrace;
    
    FluxCallableOnAssembly(final Flux<? extends T> source, final FluxOnAssembly.AssemblySnapshot stacktrace) {
        super(source);
        this.stacktrace = stacktrace;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return FluxOnAssembly.wrapSubscriber((CoreSubscriber<? super Object>)actual, (Flux<?>)this.source, (Publisher<?>)this, this.stacktrace);
    }
    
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
