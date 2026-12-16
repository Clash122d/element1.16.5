// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;

public class RedissonExecutorFuture<V> extends CompletableFutureWrapper<V> implements RExecutorFuture<V>
{
    private final String taskId;
    
    public RedissonExecutorFuture(final RemotePromise<V> promise) {
        this(promise, promise.getRequestId());
    }
    
    public RedissonExecutorFuture(final CompletableFuture<V> promise, final String taskId) {
        super(promise);
        this.taskId = taskId;
    }
    
    @Override
    public String getTaskId() {
        return this.taskId;
    }
}
