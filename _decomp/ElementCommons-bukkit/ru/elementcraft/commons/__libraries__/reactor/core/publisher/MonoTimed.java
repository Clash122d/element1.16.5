// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;

final class MonoTimed<T> extends InternalMonoOperator<T, Timed<T>>
{
    final Scheduler clock;
    
    MonoTimed(final Mono<? extends T> source, final Scheduler clock) {
        super(source);
        this.clock = clock;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Timed<T>> actual) {
        return new FluxTimed.TimedSubscriber<Object>((CoreSubscriber<? super Timed<? super T>>)actual, this.clock);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PREFETCH) {
            return 0;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
