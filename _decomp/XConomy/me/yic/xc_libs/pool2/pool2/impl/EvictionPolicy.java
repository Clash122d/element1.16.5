// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import me.yic.xc_libs.pool2.pool2.PooledObject;

public interface EvictionPolicy<T>
{
    boolean evict(final EvictionConfig p0, final PooledObject<T> p1, final int p2);
}
