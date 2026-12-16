// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoFilterFuseable<T> extends InternalMonoOperator<T, T> implements Fuseable
{
    final Predicate<? super T> predicate;
    
    MonoFilterFuseable(final Mono<? extends T> source, final Predicate<? super T> predicate) {
        super(source);
        this.predicate = Objects.requireNonNull(predicate, "predicate");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof ConditionalSubscriber) {
            return new FluxFilterFuseable.FilterFuseableConditionalSubscriber<Object>((ConditionalSubscriber)actual, this.predicate);
        }
        return new FluxFilterFuseable.FilterFuseableSubscriber<Object>(actual, this.predicate);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
