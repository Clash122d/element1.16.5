// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoHandleFuseable<T, R> extends InternalMonoOperator<T, R> implements Fuseable
{
    final BiConsumer<? super T, SynchronousSink<R>> handler;
    
    MonoHandleFuseable(final Mono<? extends T> source, final BiConsumer<? super T, SynchronousSink<R>> handler) {
        super(source);
        this.handler = Objects.requireNonNull(handler, "handler");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final BiConsumer<? super T, SynchronousSink<R>> handler2 = ContextPropagationSupport.shouldRestoreThreadLocalsInSomeOperators() ? ContextPropagation.contextRestoreForHandle(this.handler, actual::currentContext) : this.handler;
        return new FluxHandleFuseable.HandleFuseableSubscriber<Object, Object>(actual, (BiConsumer<? super T, SynchronousSink<?>>)handler2);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
