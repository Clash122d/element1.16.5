// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

public interface DelayedTask<T>
{
    int getDelay(final T previousResult);
}
