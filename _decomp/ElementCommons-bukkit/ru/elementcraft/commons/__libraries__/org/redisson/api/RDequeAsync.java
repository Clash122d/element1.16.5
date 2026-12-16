// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import java.util.List;

public interface RDequeAsync<V> extends RQueueAsync<V>
{
    RFuture<Integer> addFirstIfExistsAsync(final V... p0);
    
    RFuture<Integer> addFirstAsync(final V... p0);
    
    RFuture<Integer> addLastIfExistsAsync(final V... p0);
    
    RFuture<Integer> addLastAsync(final V... p0);
    
    RFuture<Boolean> removeLastOccurrenceAsync(final Object p0);
    
    RFuture<V> removeLastAsync();
    
    RFuture<V> removeFirstAsync();
    
    RFuture<Boolean> removeFirstOccurrenceAsync(final Object p0);
    
    RFuture<Void> pushAsync(final V p0);
    
    RFuture<V> popAsync();
    
    RFuture<V> pollLastAsync();
    
    RFuture<V> pollFirstAsync();
    
    RFuture<V> peekLastAsync();
    
    RFuture<V> peekFirstAsync();
    
    RFuture<Boolean> offerLastAsync(final V p0);
    
    RFuture<V> getLastAsync();
    
    RFuture<Void> addLastAsync(final V p0);
    
    RFuture<Void> addFirstAsync(final V p0);
    
    RFuture<Boolean> offerFirstAsync(final V p0);
    
    RFuture<List<V>> pollFirstAsync(final int p0);
    
    RFuture<List<V>> pollLastAsync(final int p0);
    
    RFuture<V> moveAsync(final DequeMoveArgs p0);
}
