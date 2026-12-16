// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.iterator;

public abstract class RedissonBaseIterator<V> extends BaseIterator<V, Object>
{
    @Override
    protected V getValue(final Object entry) {
        return (V)entry;
    }
}
