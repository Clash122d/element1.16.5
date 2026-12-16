// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;

public interface RBuckets extends RBucketsAsync
{
     <V> Map<String, V> get(final String... p0);
    
    boolean trySet(final Map<String, ?> p0);
    
    void set(final Map<String, ?> p0);
}
