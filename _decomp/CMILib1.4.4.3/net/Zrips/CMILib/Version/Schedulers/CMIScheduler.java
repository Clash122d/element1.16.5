// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.Schedulers;

import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import java.util.concurrent.CompletableFuture;

public class CMIScheduler
{
    private static final CMIBaseImpl implementation;
    
    public static CMIBaseImpl get() {
        return CMIScheduler.implementation;
    }
    
    public static CompletableFuture<Void> runTask(final Runnable runnable) {
        return get().runTask(runnable);
    }
    
    public static CompletableFuture<Void> runTaskAsynchronously(final Runnable runnable) {
        return get().runTaskAsynchronously(runnable);
    }
    
    public static CMITask runTaskLater(final Runnable runnable, final long delay) {
        return get().runTaskLater(runnable, delay);
    }
    
    public static CMITask runLaterAsync(final Runnable runnable, final long delay) {
        return get().runLaterAsync(runnable, delay);
    }
    
    public static CMITask scheduleSyncRepeatingTask(final Runnable runnable, final long delay, final long period) {
        return get().scheduleSyncRepeatingTask(runnable, delay, period);
    }
    
    public static CMITask runTimerAsync(final Runnable runnable, final long delay, final long period) {
        return get().runTimerAsync(runnable, delay, period);
    }
    
    public static CompletableFuture<Void> runAtLocation(final Location location, final Runnable runnable) {
        return get().runAtLocation(location, runnable);
    }
    
    public static CMITask runAtLocationLater(final Location location, final Runnable runnable, final long delay) {
        return get().runAtLocationLater(location, runnable, delay);
    }
    
    public static CMITask runAtLocationTimer(final Location location, final Runnable runnable, final long delay, final long period) {
        return get().runAtLocationTimer(location, runnable, delay, period);
    }
    
    public static CompletableFuture<CMITaskResult> runAtEntity(final Entity entity, final Runnable runnable) {
        return get().runAtEntity(entity, runnable);
    }
    
    public static CompletableFuture<CMITaskResult> runAtEntityWithFallback(final Entity entity, final Runnable runnable, final Runnable fallback) {
        return get().runAtEntityWithFallback(entity, runnable, fallback);
    }
    
    public static CMITask runAtEntityLater(final Entity entity, final Runnable runnable, final long delay) {
        return get().runAtEntityLater(entity, runnable, delay);
    }
    
    public static CMITask runAtEntityTimer(final Entity entity, final Runnable runnable, final long delay, final long period) {
        return get().runAtEntityTimer(entity, runnable, delay, period);
    }
    
    static {
        switch (Version.getPlatform()) {
            case folia: {
                implementation = new CMIFoliaImpl(CMILib.getInstance());
                break;
            }
            default: {
                implementation = new CMIBukkitImpl(CMILib.getInstance());
                break;
            }
        }
    }
}
