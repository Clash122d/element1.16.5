// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoMapFuseable<T, R> extends InternalMonoOperator<T, R> implements Fuseable
{
    final Function<? super T, ? extends R> mapper;
    
    MonoMapFuseable(final Mono<? extends T> source, final Function<? super T, ? extends R> mapper) {
        super(source);
        this.mapper = Objects.requireNonNull(mapper, "mapper");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (actual instanceof ConditionalSubscriber) {
            final ConditionalSubscriber<? super R> cs = (ConditionalSubscriber)actual;
            return new FluxMapFuseable.MapFuseableConditionalSubscriber<Object, Object>(cs, this.mapper);
        }
        return new FluxMapFuseable.MapFuseableSubscriber<Object, Object>(actual, this.mapper);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
