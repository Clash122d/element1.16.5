// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;

public interface RBucketsAsync
{
     <V> RFuture<Map<String, V>> getAsync(final String... p0);
    
    RFuture<Boolean> trySetAsync(final Map<String, ?> p0);
    
    RFuture<Void> setAsync(final Map<String, ?> p0);
}
