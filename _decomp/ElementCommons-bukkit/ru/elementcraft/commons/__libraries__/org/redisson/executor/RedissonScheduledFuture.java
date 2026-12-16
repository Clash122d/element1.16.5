// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.Delayed;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScheduledFuture;

public class RedissonScheduledFuture<V> extends RedissonExecutorFuture<V> implements RScheduledFuture<V>
{
    private final long scheduledExecutionTime;
    private final RemotePromise<V> promise;
    
    public RedissonScheduledFuture(final RemotePromise<V> promise, final long scheduledExecutionTime) {
        super(promise);
        this.scheduledExecutionTime = scheduledExecutionTime;
        this.promise = promise;
    }
    
    public RemotePromise<V> getInnerPromise() {
        return this.promise;
    }
    
    @Override
    public int compareTo(final Delayed other) {
        if (this == other) {
            return 0;
        }
        final long diff = this.getDelay(TimeUnit.MILLISECONDS) - other.getDelay(TimeUnit.MILLISECONDS);
        if (diff == 0L) {
            return 0;
        }
        if (diff < 0L) {
            return -1;
        }
        return 1;
    }
    
    @Override
    public long getDelay(final TimeUnit unit) {
        return unit.convert(this.scheduledExecutionTime - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }
}
