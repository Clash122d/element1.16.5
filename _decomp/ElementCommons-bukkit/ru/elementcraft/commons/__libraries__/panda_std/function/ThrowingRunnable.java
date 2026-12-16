// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

@FunctionalInterface
public interface ThrowingRunnable<E extends Throwable>
{
    void run() throws E, Throwable;
}
