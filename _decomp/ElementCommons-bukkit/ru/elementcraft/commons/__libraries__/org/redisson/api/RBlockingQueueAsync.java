// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public interface RBlockingQueueAsync<V> extends RQueueAsync<V>
{
    RFuture<V> pollFromAnyAsync(final long p0, final TimeUnit p1, final String... p2);
    
    RFuture<Entry<String, V>> pollFromAnyWithNameAsync(final Duration p0, final String... p1);
    
    RFuture<Map<String, List<V>>> pollFirstFromAnyAsync(final Duration p0, final int p1, final String... p2);
    
    RFuture<Map<String, List<V>>> pollLastFromAnyAsync(final Duration p0, final int p1, final String... p2);
    
    RFuture<Entry<String, V>> pollLastFromAnyWithNameAsync(final Duration p0, final String... p1);
    
    RFuture<Integer> drainToAsync(final Collection<? super V> p0, final int p1);
    
    RFuture<Integer> drainToAsync(final Collection<? super V> p0);
    
    RFuture<V> pollLastAndOfferFirstToAsync(final String p0, final long p1, final TimeUnit p2);
    
    RFuture<V> takeLastAndOfferFirstToAsync(final String p0);
    
    RFuture<V> pollAsync(final long p0, final TimeUnit p1);
    
    RFuture<V> takeAsync();
    
    RFuture<Void> putAsync(final V p0);
}
