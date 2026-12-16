// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import java.util.concurrent.TimeUnit;
import org.bukkit.entity.Entity;

public interface SchedulerProvider
{
    void runAsync(final Runnable runnable);
    
    void runSync(final Runnable runnable);
    
    void runSyncDelayed(final Runnable runnable, final long ticks);
    
    void runSyncToEntity(final Entity entity, final Runnable runnable);
    
    void runSyncToEntityDelayed(final Entity entity, final Runnable runnable, final long ticks);
    
    void runRepeatAsync(final Runnable runnable, final int delay, final int interval, final TimeUnit timeUnit);
    
    void unregisterTasks();
}
