// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class MonoSwitchIfEmpty<T> extends InternalMonoOperator<T, T>
{
    final Mono<? extends T> other;
    
    MonoSwitchIfEmpty(final Mono<? extends T> source, final Mono<? extends T> other) {
        super(source);
        this.other = Mono.fromDirect((Publisher<? extends T>)Objects.requireNonNull((Publisher<? extends I>)other, "other"));
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final FluxSwitchIfEmpty.SwitchIfEmptySubscriber<T> parent = new FluxSwitchIfEmpty.SwitchIfEmptySubscriber<T>(actual, this.other);
        actual.onSubscribe(parent);
        return (CoreSubscriber<? super T>)parent;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
