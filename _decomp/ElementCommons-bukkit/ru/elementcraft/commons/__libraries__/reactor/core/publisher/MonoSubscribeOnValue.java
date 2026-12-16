// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class MonoSubscribeOnValue<T> extends Mono<T> implements Scannable
{
    final T value;
    final Scheduler scheduler;
    
    MonoSubscribeOnValue(@Nullable final T value, final Scheduler scheduler) {
        this.value = value;
        this.scheduler = Objects.requireNonNull(scheduler, "scheduler");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final T v = this.value;
        if (v == null) {
            final FluxSubscribeOnValue.ScheduledEmpty parent = new FluxSubscribeOnValue.ScheduledEmpty(actual);
            actual.onSubscribe(parent);
            try {
                parent.setFuture(this.scheduler.schedule(parent));
            }
            catch (final RejectedExecutionException ree) {
                if (parent.future != OperatorDisposables.DISPOSED) {
                    actual.onError(Operators.onRejectedExecution(ree, actual.currentContext()));
                }
            }
        }
        else {
            actual.onSubscribe(new FluxSubscribeOnValue.ScheduledScalar<Object>(actual, v, this.scheduler));
        }
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.RUN_ON) {
            return this.scheduler;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.ASYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
}
