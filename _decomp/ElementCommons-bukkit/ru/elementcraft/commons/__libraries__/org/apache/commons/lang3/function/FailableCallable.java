// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableCallable<R, E extends Throwable>
{
    R call() throws E, Throwable;
}
