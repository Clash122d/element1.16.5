// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce;

public interface RCollector<K, V>
{
    void emit(final K p0, final V p1);
}
