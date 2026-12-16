// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.pool;

public interface PoolEntryCallback<T, C>
{
    void process(final PoolEntry<T, C> p0);
}
