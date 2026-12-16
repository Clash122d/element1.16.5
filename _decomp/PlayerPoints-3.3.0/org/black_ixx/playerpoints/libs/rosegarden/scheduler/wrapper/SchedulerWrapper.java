// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.scheduler.wrapper;

import java.util.concurrent.TimeUnit;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.task.ScheduledTask;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public interface SchedulerWrapper
{
    boolean isEntityThread(final Entity p0);
    
    boolean isLocationThread(final Location p0);
    
    ScheduledTask runTask(final Runnable p0);
    
    ScheduledTask runTaskAsync(final Runnable p0);
    
    ScheduledTask runTaskLater(final Runnable p0, final long p1);
    
    ScheduledTask runTaskLater(final Runnable p0, final long p1, final TimeUnit p2);
    
    ScheduledTask runTaskLaterAsync(final Runnable p0, final long p1);
    
    ScheduledTask runTaskLaterAsync(final Runnable p0, final long p1, final TimeUnit p2);
    
    ScheduledTask runTaskTimer(final Runnable p0, final long p1, final long p2);
    
    ScheduledTask runTaskTimer(final Runnable p0, final long p1, final long p2, final TimeUnit p3);
    
    ScheduledTask runTaskTimerAsync(final Runnable p0, final long p1, final long p2);
    
    ScheduledTask runTaskTimerAsync(final Runnable p0, final long p1, final long p2, final TimeUnit p3);
    
    ScheduledTask runTaskAtLocation(final Location p0, final Runnable p1);
    
    ScheduledTask runTaskAtLocationLater(final Location p0, final Runnable p1, final long p2);
    
    ScheduledTask runTaskAtLocationLater(final Location p0, final Runnable p1, final long p2, final TimeUnit p3);
    
    ScheduledTask runTaskTimerAtLocation(final Location p0, final Runnable p1, final long p2, final long p3);
    
    ScheduledTask runTaskTimerAtLocation(final Location p0, final Runnable p1, final long p2, final long p3, final TimeUnit p4);
    
    ScheduledTask runTaskAtEntity(final Entity p0, final Runnable p1);
    
    ScheduledTask runTaskAtEntityLater(final Entity p0, final Runnable p1, final long p2);
    
    ScheduledTask runTaskAtEntityLater(final Entity p0, final Runnable p1, final long p2, final TimeUnit p3);
    
    ScheduledTask runTaskTimerAtEntity(final Entity p0, final Runnable p1, final long p2, final long p3);
    
    ScheduledTask runTaskTimerAtEntity(final Entity p0, final Runnable p1, final long p2, final long p3, final TimeUnit p4);
    
    void cancelAllTasks();
}
