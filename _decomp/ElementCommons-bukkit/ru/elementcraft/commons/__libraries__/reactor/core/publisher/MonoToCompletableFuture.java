// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.concurrent.CompletableFuture;

final class MonoToCompletableFuture<T> extends CompletableFuture<T> implements CoreSubscriber<T>
{
    final AtomicReference<Subscription> ref;
    final boolean cancelSourceOnNext;
    
    MonoToCompletableFuture(final boolean sourceCanEmitMoreThanOnce) {
        this.ref = new AtomicReference<Subscription>();
        this.cancelSourceOnNext = sourceCanEmitMoreThanOnce;
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        final boolean cancelled = super.cancel(mayInterruptIfRunning);
        if (cancelled) {
            final Subscription s = this.ref.getAndSet(null);
            if (s != null) {
                s.cancel();
            }
        }
        return cancelled;
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (Operators.validate(this.ref.getAndSet(s), s)) {
            s.request(Long.MAX_VALUE);
        }
        else {
            s.cancel();
        }
    }
    
    @Override
    public void onNext(final T t) {
        final Subscription s = this.ref.getAndSet(null);
        if (s != null) {
            this.complete(t);
            if (this.cancelSourceOnNext) {
                s.cancel();
            }
        }
        else {
            Operators.onNextDropped(t, this.currentContext());
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.ref.getAndSet(null) != null) {
            this.completeExceptionally(t);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.ref.getAndSet(null) != null) {
            this.complete(null);
        }
    }
    
    @Override
    public Context currentContext() {
        return Context.empty();
    }
}
