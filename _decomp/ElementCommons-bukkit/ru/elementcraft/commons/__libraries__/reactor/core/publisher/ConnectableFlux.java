// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;

public abstract class ConnectableFlux<T> extends Flux<T>
{
    static final Consumer<Disposable> NOOP_DISCONNECT;
    
    public final Flux<T> autoConnect() {
        return this.autoConnect(1);
    }
    
    public final Flux<T> autoConnect(final int minSubscribers) {
        return this.autoConnect(minSubscribers, ConnectableFlux.NOOP_DISCONNECT);
    }
    
    public final Flux<T> autoConnect(final int minSubscribers, final Consumer<? super Disposable> cancelSupport) {
        if (minSubscribers == 0) {
            this.connect(cancelSupport);
            return this;
        }
        if (this instanceof Fuseable) {
            return Flux.onAssembly(new FluxAutoConnectFuseable<T>((ConnectableFlux<? extends T>)this, minSubscribers, cancelSupport));
        }
        return Flux.onAssembly(new FluxAutoConnect<T>((ConnectableFlux<? extends T>)this, minSubscribers, cancelSupport));
    }
    
    public final Disposable connect() {
        final Disposable[] out = { null };
        this.connect(r -> out[0] = r);
        return out[0];
    }
    
    public abstract void connect(final Consumer<? super Disposable> p0);
    
    @Override
    public final ConnectableFlux<T> hide() {
        return (ConnectableFlux<T>)new ConnectableFluxHide((ConnectableFlux<Object>)this);
    }
    
    public final Flux<T> refCount() {
        return this.refCount(1);
    }
    
    public final Flux<T> refCount(final int minSubscribers) {
        return Flux.onAssembly(new FluxRefCount<T>((ConnectableFlux<? extends T>)this, minSubscribers));
    }
    
    public final Flux<T> refCount(final int minSubscribers, final Duration gracePeriod) {
        return this.refCount(minSubscribers, gracePeriod, Schedulers.parallel());
    }
    
    public final Flux<T> refCount(final int minSubscribers, final Duration gracePeriod, final Scheduler scheduler) {
        return Flux.onAssembly(new FluxRefCountGrace<T>(this, minSubscribers, gracePeriod, scheduler));
    }
    
    static {
        NOOP_DISCONNECT = (runnable -> {});
    }
}
