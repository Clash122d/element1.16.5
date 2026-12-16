// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

public interface Task<T, V>
{
    T run(final V previousResult);
}
