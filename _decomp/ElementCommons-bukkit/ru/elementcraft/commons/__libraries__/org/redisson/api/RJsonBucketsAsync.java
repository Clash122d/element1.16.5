// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import java.util.Map;

public interface RJsonBucketsAsync
{
     <V> RFuture<Map<String, V>> getAsync(final String... p0);
    
     <V> RFuture<Map<String, V>> getAsync(final JsonCodec p0, final String p1, final String... p2);
    
    RFuture<Void> setAsync(final Map<String, ?> p0);
    
    RFuture<Void> setAsync(final JsonCodec p0, final String p1, final Map<String, ?> p2);
}
