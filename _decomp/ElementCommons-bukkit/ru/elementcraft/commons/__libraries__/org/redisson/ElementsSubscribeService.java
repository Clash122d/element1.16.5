// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import io.netty.util.Timeout;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import java.util.concurrent.CompletableFuture;
import java.util.Map;
import org.slf4j.Logger;

public class ElementsSubscribeService
{
    private static final Logger log;
    private final Map<Integer, CompletableFuture<?>> subscribeListeners;
    private final ServiceManager serviceManager;
    
    public ElementsSubscribeService(final ServiceManager serviceManager) {
        this.subscribeListeners = new ConcurrentHashMap<Integer, CompletableFuture<?>>();
        this.serviceManager = serviceManager;
    }
    
    public <V> int subscribeOnElements(final Supplier<CompletionStage<V>> func, final Function<V, CompletionStage<Void>> consumer) {
        final int id = System.identityHashCode(consumer);
        final CompletableFuture<?> currentFuture = this.subscribeListeners.putIfAbsent(id, CompletableFuture.completedFuture((Object)null));
        if (currentFuture != null) {
            throw new IllegalArgumentException("Consumer object with listener id " + id + " already registered");
        }
        this.resubscribe(func, consumer);
        return id;
    }
    
    @Deprecated
    public <V> int subscribeOnElements(final Supplier<CompletionStage<V>> func, final Consumer<V> consumer) {
        final int id = System.identityHashCode(consumer);
        final CompletableFuture<?> currentFuture = this.subscribeListeners.putIfAbsent(id, CompletableFuture.completedFuture((Object)null));
        if (currentFuture != null) {
            throw new IllegalArgumentException("Consumer object with listener id " + id + " already registered");
        }
        this.resubscribe(func, consumer);
        return id;
    }
    
    public void unsubscribe(final int listenerId) {
        final CompletableFuture<?> f = this.subscribeListeners.remove(listenerId);
        if (f != null) {
            f.cancel(false);
        }
    }
    
    @Deprecated
    private <V> void resubscribe(final Supplier<CompletionStage<V>> func, final Consumer<V> consumer) {
        final int listenerId = System.identityHashCode(consumer);
        final CompletionStage<V> f = (CompletionStage<V>)this.subscribeListeners.computeIfPresent(listenerId, (k, v) -> func.get().toCompletableFuture());
        if (f == null) {
            return;
        }
        f.whenComplete((r, e) -> {
            if (e != null) {
                if (!this.serviceManager.isShuttingDown(e)) {
                    this.serviceManager.newTimeout(t -> this.resubscribe(func, (Consumer<Object>)consumer), 1L, TimeUnit.SECONDS);
                }
            }
            else {
                consumer.accept(r);
                this.resubscribe(func, (Consumer<Object>)consumer);
            }
        });
    }
    
    private <V> void resubscribe(final Supplier<CompletionStage<V>> func, final Function<V, CompletionStage<Void>> consumer) {
        final int listenerId = System.identityHashCode(consumer);
        final CompletionStage<V> f = (CompletionStage<V>)this.subscribeListeners.computeIfPresent(listenerId, (k, v) -> func.get().toCompletableFuture());
        if (f == null) {
            return;
        }
        f.thenCompose((Function<? super V, ? extends CompletionStage<Object>>)consumer).whenComplete((r, ex) -> {
            if (ex != null) {
                if (!this.serviceManager.isShuttingDown(ex)) {
                    ElementsSubscribeService.log.error(ex.getMessage(), ex);
                    this.serviceManager.newTimeout(t -> this.resubscribe(func, (Function<Object, CompletionStage<Void>>)consumer), 1L, TimeUnit.SECONDS);
                }
            }
            else {
                this.resubscribe(func, (Function<Object, CompletionStage<Void>>)consumer);
            }
        });
    }
    
    static {
        log = LoggerFactory.getLogger((Class)ElementsSubscribeService.class);
    }
}
