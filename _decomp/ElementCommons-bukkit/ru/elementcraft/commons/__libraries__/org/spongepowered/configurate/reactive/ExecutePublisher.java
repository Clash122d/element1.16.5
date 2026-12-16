// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedSupplier;
import java.util.concurrent.Executor;
import java.util.concurrent.CompletableFuture;

class ExecutePublisher<V> implements Publisher<V>
{
    private final CompletableFuture<V> actor;
    private final Executor executor;
    
    ExecutePublisher(final CheckedSupplier<V, ? extends Exception> action, final Executor exec) {
        this.actor = new CompletableFuture<V>();
        exec.execute(() -> {
            try {
                this.actor.complete(action.get());
            }
            catch (final Exception ex) {
                this.actor.completeExceptionally(ex);
            }
            return;
        });
        this.executor = exec;
    }
    
    @Override
    public Disposable subscribe(final Subscriber<? super V> subscriber) {
        final AtomicBoolean subscribed = new AtomicBoolean();
        this.actor.whenCompleteAsync((value, err) -> {
            if (subscribed.compareAndSet(true, false)) {
                if (err != null) {
                    subscriber.onError(err);
                }
                else {
                    try {
                        subscriber.submit(value);
                        subscriber.onClose();
                    }
                    catch (final Exception t) {
                        subscriber.onError(t);
                    }
                }
            }
            return;
        }, this.executor).exceptionally(ex -> {
            throw new Error(ex);
        });
        return () -> subscribed.set(false);
    }
    
    @Override
    public boolean hasSubscribers() {
        return !this.actor.isDone() && this.actor.getNumberOfDependents() > 0;
    }
    
    @Override
    public Executor executor() {
        return this.executor;
    }
}
