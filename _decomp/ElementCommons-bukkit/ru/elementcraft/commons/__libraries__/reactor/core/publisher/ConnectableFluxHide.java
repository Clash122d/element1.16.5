// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ConnectableFluxHide<T> extends InternalConnectableFluxOperator<T, T> implements Scannable
{
    ConnectableFluxHide(final ConnectableFlux<T> source) {
        super(source);
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public final CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return actual;
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> cancelSupport) {
        this.source.connect(cancelSupport);
    }
}
