// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.Schedulers;

import org.bukkit.entity.Entity;
import org.bukkit.Location;
import java.util.concurrent.CompletableFuture;

public interface CMIBaseImpl
{
    CompletableFuture<Void> runTask(final Runnable p0);
    
    CompletableFuture<Void> runTaskAsynchronously(final Runnable p0);
    
    CMITask runTaskLater(final Runnable p0, final long p1);
    
    CMITask runLaterAsync(final Runnable p0, final long p1);
    
    CMITask scheduleSyncRepeatingTask(final Runnable p0, final long p1, final long p2);
    
    CMITask runTimerAsync(final Runnable p0, final long p1, final long p2);
    
    CompletableFuture<Void> runAtLocation(final Location p0, final Runnable p1);
    
    CMITask runAtLocationLater(final Location p0, final Runnable p1, final long p2);
    
    CMITask runAtLocationTimer(final Location p0, final Runnable p1, final long p2, final long p3);
    
    CompletableFuture<CMITaskResult> runAtEntity(final Entity p0, final Runnable p1);
    
    CompletableFuture<CMITaskResult> runAtEntityWithFallback(final Entity p0, final Runnable p1, final Runnable p2);
    
    CMITask runAtEntityLater(final Entity p0, final Runnable p1, final long p2);
    
    CMITask runAtEntityTimer(final Entity p0, final Runnable p1, final long p2, final long p3);
}
