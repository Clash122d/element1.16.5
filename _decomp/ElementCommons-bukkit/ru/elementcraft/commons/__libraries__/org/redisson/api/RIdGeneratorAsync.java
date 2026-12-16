// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RIdGeneratorAsync extends RExpirableAsync
{
    RFuture<Boolean> tryInitAsync(final long p0, final long p1);
    
    RFuture<Long> nextIdAsync();
}
