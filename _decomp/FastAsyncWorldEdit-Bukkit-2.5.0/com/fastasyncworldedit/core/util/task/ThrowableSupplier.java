// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

public interface ThrowableSupplier<T extends Throwable>
{
    Object get() throws T, Throwable;
}
