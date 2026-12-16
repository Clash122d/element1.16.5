// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;

public interface RHyperLogLogAsync<V> extends RExpirableAsync
{
    RFuture<Boolean> addAsync(final V p0);
    
    RFuture<Boolean> addAllAsync(final Collection<V> p0);
    
    RFuture<Long> countAsync();
    
    RFuture<Long> countWithAsync(final String... p0);
    
    RFuture<Void> mergeWithAsync(final String... p0);
}
