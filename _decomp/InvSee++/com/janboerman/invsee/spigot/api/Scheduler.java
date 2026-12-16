// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import java.util.UUID;

public interface Scheduler
{
    void executeSyncPlayer(final UUID playerId, final Runnable task, final Runnable retired);
    
    void executeSyncGlobal(final Runnable task);
    
    void executeSyncGlobalRepeatedly(final Runnable task, final long ticksInitialDelay, final long ticksPeriod);
    
    void executeAsync(final Runnable task);
    
    void executeLaterGlobal(final Runnable task, final long delayTicks);
    
    void executeLaterAsync(final Runnable task, final long delayTicks);
}
