// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;

public interface RCollectionAsync<V> extends RExpirableAsync
{
    RFuture<Boolean> retainAllAsync(final Collection<?> p0);
    
    RFuture<Boolean> removeAllAsync(final Collection<?> p0);
    
    RFuture<Boolean> containsAsync(final Object p0);
    
    RFuture<Boolean> containsAllAsync(final Collection<?> p0);
    
    RFuture<Boolean> removeAsync(final Object p0);
    
    RFuture<Integer> sizeAsync();
    
    RFuture<Boolean> addAsync(final V p0);
    
    RFuture<Boolean> addAllAsync(final Collection<? extends V> p0);
}
