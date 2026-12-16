// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

public interface StreamTrimLimitArgs<T>
{
    T noLimit();
    
    T limit(final int p0);
}
