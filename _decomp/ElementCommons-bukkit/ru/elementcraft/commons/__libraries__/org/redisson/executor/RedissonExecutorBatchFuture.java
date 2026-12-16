// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorFuture;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorBatchFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;

public class RedissonExecutorBatchFuture extends CompletableFutureWrapper<Void> implements RExecutorBatchFuture
{
    private final List<RExecutorFuture<?>> futures;
    
    public RedissonExecutorBatchFuture(final CompletableFuture<Void> future, final List<RExecutorFuture<?>> futures) {
        super(future);
        this.futures = futures;
    }
    
    @Override
    public List<RExecutorFuture<?>> getTaskFutures() {
        return this.futures;
    }
}
