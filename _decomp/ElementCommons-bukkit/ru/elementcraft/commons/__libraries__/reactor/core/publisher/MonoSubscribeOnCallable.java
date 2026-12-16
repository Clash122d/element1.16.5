// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoSubscribeOnCallable<T> extends Mono<T> implements Fuseable, Scannable
{
    final Callable<? extends T> callable;
    final Scheduler scheduler;
    
    MonoSubscribeOnCallable(final Callable<? extends T> callable, final Scheduler scheduler) {
        this.callable = Objects.requireNonNull(callable, "callable");
        this.scheduler = Objects.requireNonNull(scheduler, "scheduler");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final FluxSubscribeOnCallable.CallableSubscribeOnSubscription<T> parent = new FluxSubscribeOnCallable.CallableSubscribeOnSubscription<T>(actual, this.callable, this.scheduler);
        actual.onSubscribe(parent);
        try {
            parent.setMainFuture(this.scheduler.schedule(parent));
        }
        catch (final RejectedExecutionException ree) {
            if (parent.state != 4) {
                actual.onError(Operators.onRejectedExecution(ree, actual.currentContext()));
            }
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
