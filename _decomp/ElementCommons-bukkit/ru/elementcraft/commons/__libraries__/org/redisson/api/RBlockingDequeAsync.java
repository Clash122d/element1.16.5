// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public interface RBlockingDequeAsync<V> extends RDequeAsync<V>, RBlockingQueueAsync<V>
{
    RFuture<V> pollFirstFromAnyAsync(final long p0, final TimeUnit p1, final String... p2);
    
    RFuture<V> pollLastFromAnyAsync(final long p0, final TimeUnit p1, final String... p2);
    
    RFuture<Void> putFirstAsync(final V p0);
    
    RFuture<Void> putLastAsync(final V p0);
    
    RFuture<V> pollLastAsync(final long p0, final TimeUnit p1);
    
    RFuture<V> takeLastAsync();
    
    RFuture<V> pollFirstAsync(final long p0, final TimeUnit p1);
    
    RFuture<V> takeFirstAsync();
    
    RFuture<V> moveAsync(final Duration p0, final DequeMoveArgs p1);
}
