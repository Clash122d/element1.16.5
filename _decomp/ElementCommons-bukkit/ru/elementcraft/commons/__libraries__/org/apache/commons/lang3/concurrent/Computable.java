// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

public interface Computable<I, O>
{
    O compute(final I p0) throws InterruptedException;
}
