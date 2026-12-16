// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

public interface ReceiveTask<T>
{
    void run(final T previous);
}
