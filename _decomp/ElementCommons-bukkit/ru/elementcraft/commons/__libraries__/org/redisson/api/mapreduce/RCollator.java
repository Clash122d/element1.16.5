// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce;

import java.util.Map;
import java.io.Serializable;

public interface RCollator<K, V, R> extends Serializable
{
    R collate(final Map<K, V> p0);
}
