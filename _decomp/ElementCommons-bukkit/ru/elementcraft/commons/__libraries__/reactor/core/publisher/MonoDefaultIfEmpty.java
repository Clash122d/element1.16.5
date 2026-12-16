// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;

final class MonoDefaultIfEmpty<T> extends InternalMonoOperator<T, T>
{
    final T defaultValue;
    
    MonoDefaultIfEmpty(final Mono<? extends T> source, final T defaultValue) {
        super(source);
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return (CoreSubscriber<? super T>)new FluxDefaultIfEmpty.DefaultIfEmptySubscriber((CoreSubscriber<? super Object>)actual, this.defaultValue);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
