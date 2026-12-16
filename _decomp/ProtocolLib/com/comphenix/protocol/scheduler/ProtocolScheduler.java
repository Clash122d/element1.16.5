// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.scheduler;

public interface ProtocolScheduler
{
    Task scheduleSyncRepeatingTask(final Runnable p0, final long p1, final long p2);
    
    Task runTask(final Runnable p0);
    
    Task scheduleSyncDelayedTask(final Runnable p0, final long p1);
    
    Task runTaskAsync(final Runnable p0);
}
