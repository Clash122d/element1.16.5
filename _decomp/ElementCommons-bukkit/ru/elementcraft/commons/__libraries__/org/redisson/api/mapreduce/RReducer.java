// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce;

import java.util.Iterator;
import java.io.Serializable;

public interface RReducer<K, V> extends Serializable
{
    V reduce(final K p0, final Iterator<V> p1);
}
