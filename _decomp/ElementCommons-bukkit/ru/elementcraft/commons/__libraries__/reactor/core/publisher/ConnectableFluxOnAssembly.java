// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class ConnectableFluxOnAssembly<T> extends InternalConnectableFluxOperator<T, T> implements Fuseable, AssemblyOp, Scannable
{
    final FluxOnAssembly.AssemblySnapshot stacktrace;
    
    ConnectableFluxOnAssembly(final ConnectableFlux<T> source, final FluxOnAssembly.AssemblySnapshot stacktrace) {
        super(source);
        this.stacktrace = stacktrace;
    }
    
    @Override
    public final CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return FluxOnAssembly.wrapSubscriber((CoreSubscriber<? super Object>)actual, (Flux<?>)this.source, (Publisher<?>)this, this.stacktrace);
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> cancelSupport) {
        this.source.connect(cancelSupport);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.ACTUAL_METADATA) {
            return !this.stacktrace.isCheckpoint;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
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
