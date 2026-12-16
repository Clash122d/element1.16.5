// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map;

import org.slf4j.LoggerFactory;
import io.netty.util.Timeout;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import org.slf4j.Logger;

public class RetryableMapWriterAsync<K, V> implements MapWriterAsync<K, V>
{
    private static final Logger log;
    private final MapOptions<K, V> options;
    private final MapWriterAsync<K, V> mapWriterAsync;
    private ServiceManager serviceManager;
    
    public void setServiceManager(final ServiceManager serviceManager) {
        this.serviceManager = serviceManager;
    }
    
    public RetryableMapWriterAsync(final MapOptions<K, V> options, final MapWriterAsync<K, V> mapWriterAsync) {
        this.options = options;
        this.mapWriterAsync = mapWriterAsync;
    }
    
    @Override
    public CompletionStage<Void> write(final Map<K, V> addedMap) {
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        this.retryWrite(Math.max(1, this.options.getWriterRetryAttempts()), addedMap, result);
        return result;
    }
    
    private void retryWrite(final int leftAttempts, final Map<K, V> addedMap, final CompletableFuture<Void> result) {
        this.mapWriterAsync.write(addedMap).whenComplete((x, e) -> {
            if (e == null) {
                result.complete(null);
            }
            else if (leftAttempts - 1 <= 0) {
                result.completeExceptionally(e);
            }
            else if (this.serviceManager == null) {
                RetryableMapWriterAsync.log.warn("The serviceManager is null, so cannot retry writing keys: {}", (Object)addedMap);
                result.completeExceptionally(e);
            }
            else {
                RetryableMapWriterAsync.log.warn("Unable to add keys: {}, will retry after {}ms", new Object[] { addedMap, this.options.getWriterRetryInterval(), e });
                this.serviceManager.newTimeout(t -> this.retryWrite(leftAttempts - 1, addedMap, result), this.options.getWriterRetryInterval(), TimeUnit.MILLISECONDS);
            }
        });
    }
    
    @Override
    public CompletionStage<Void> delete(final Collection<K> keys) {
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        this.retryDelete(Math.max(1, this.options.getWriterRetryAttempts()), keys, result);
        return result;
    }
    
    private void retryDelete(final int leftAttempts, final Collection<K> keys, final CompletableFuture<Void> result) {
        this.mapWriterAsync.delete(keys).whenComplete((x, e) -> {
            if (e == null) {
                result.complete(null);
            }
            else if (leftAttempts - 1 <= 0) {
                result.completeExceptionally(e);
            }
            else if (this.serviceManager == null) {
                RetryableMapWriterAsync.log.warn("The serviceManager is null so cannot retry deleting keys: {}", (Object)keys);
                result.completeExceptionally(e);
            }
            else {
                RetryableMapWriterAsync.log.warn("Unable to delete keys: {}, will retry after {}ms", new Object[] { keys, this.options.getWriterRetryInterval(), e });
                this.serviceManager.newTimeout(t -> this.retryDelete(leftAttempts - 1, keys, result), this.options.getWriterRetryInterval(), TimeUnit.MILLISECONDS);
            }
        });
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RetryableMapWriterAsync.class);
    }
}
