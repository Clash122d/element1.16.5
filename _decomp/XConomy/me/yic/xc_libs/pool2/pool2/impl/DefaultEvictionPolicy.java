// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import me.yic.xc_libs.pool2.pool2.PooledObject;

public class DefaultEvictionPolicy<T> implements EvictionPolicy<T>
{
    @Override
    public boolean evict(final EvictionConfig config, final PooledObject<T> underTest, final int idleCount) {
        return (config.getIdleSoftEvictDuration().compareTo(underTest.getIdleDuration()) < 0 && config.getMinIdle() < idleCount) || config.getIdleEvictDuration().compareTo(underTest.getIdleDuration()) < 0;
    }
}
