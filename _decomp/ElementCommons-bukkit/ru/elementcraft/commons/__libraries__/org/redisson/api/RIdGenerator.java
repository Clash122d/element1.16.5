// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RIdGenerator extends RExpirable, RIdGeneratorAsync
{
    boolean tryInit(final long p0, final long p1);
    
    long nextId();
}
