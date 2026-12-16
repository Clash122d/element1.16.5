// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import java.util.Map;

public interface RJsonBuckets extends RJsonBucketsAsync
{
     <V> Map<String, V> get(final String... p0);
    
     <V> Map<String, V> get(final JsonCodec p0, final String p1, final String... p2);
    
    void set(final Map<String, ?> p0);
    
    void set(final JsonCodec p0, final String p1, final Map<String, ?> p2);
}
