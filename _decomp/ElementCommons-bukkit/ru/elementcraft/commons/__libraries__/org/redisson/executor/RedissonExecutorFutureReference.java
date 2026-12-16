// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorFuture;
import java.lang.ref.SoftReference;

public class RedissonExecutorFutureReference extends SoftReference<RExecutorFuture<?>>
{
    private final CompletableFuture<?> promise;
    private final String requestId;
    
    public RedissonExecutorFutureReference(final String requestId, final RExecutorFuture<?> referent, final ReferenceQueue<? super RExecutorFuture<?>> q, final CompletableFuture<?> promise) {
        super(referent, q);
        this.requestId = requestId;
        this.promise = promise;
    }
    
    public CompletableFuture<?> getPromise() {
        return this.promise;
    }
    
    public String getRequestId() {
        return this.requestId;
    }
}
