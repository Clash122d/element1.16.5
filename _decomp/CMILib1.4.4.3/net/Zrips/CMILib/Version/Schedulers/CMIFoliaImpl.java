// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.Schedulers;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import java.util.concurrent.TimeUnit;
import net.Zrips.CMILib.Container.CMINumber;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.CompletableFuture;
import net.Zrips.CMILib.CMILib;
import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import io.papermc.paper.threadedregions.scheduler.RegionScheduler;
import org.bukkit.plugin.java.JavaPlugin;

public class CMIFoliaImpl implements CMIBaseImpl
{
    private final JavaPlugin plugin;
    private final RegionScheduler regionScheduler;
    private final GlobalRegionScheduler globalRegionScheduler;
    private final AsyncScheduler asyncScheduler;
    
    public CMIFoliaImpl(final CMILib plugin) {
        this.plugin = plugin;
        this.globalRegionScheduler = this.plugin.getServer().getGlobalRegionScheduler();
        this.asyncScheduler = this.plugin.getServer().getAsyncScheduler();
        this.regionScheduler = this.plugin.getServer().getRegionScheduler();
    }
    
    @Override
    public CompletableFuture<Void> runTask(final Runnable runnable) {
        final CompletableFuture<Void> future = new CompletableFuture<Void>();
        this.globalRegionScheduler.execute((Plugin)this.plugin, () -> {
            runnable.run();
            future.complete(null);
            return;
        });
        return future;
    }
    
    @Override
    public CompletableFuture<Void> runTaskAsynchronously(final Runnable runnable) {
        final CompletableFuture<Void> future = new CompletableFuture<Void>();
        this.asyncScheduler.runNow((Plugin)this.plugin, task -> {
            runnable.run();
            future.complete(null);
            return;
        });
        return future;
    }
    
    private static long clamp(final long delay) {
        return CMINumber.clamp(delay, 1L, Math.abs(delay));
    }
    
    @Override
    public CMITask runTaskLater(final Runnable runnable, final long delay) {
        return new CMIFoliaTask(this.globalRegionScheduler.runDelayed((Plugin)this.plugin, task -> runnable.run(), clamp(delay)));
    }
    
    @Override
    public CMITask runLaterAsync(final Runnable runnable, final long delay) {
        return new CMIFoliaTask(this.asyncScheduler.runDelayed((Plugin)this.plugin, task -> runnable.run(), clamp(delay) * 50L, TimeUnit.MILLISECONDS));
    }
    
    @Override
    public CMITask scheduleSyncRepeatingTask(final Runnable runnable, final long delay, final long period) {
        return new CMIFoliaTask(this.globalRegionScheduler.runAtFixedRate((Plugin)this.plugin, task -> runnable.run(), clamp(delay), clamp(period)));
    }
    
    @Override
    public CMITask runTimerAsync(final Runnable runnable, final long delay, final long period) {
        return new CMIFoliaTask(this.asyncScheduler.runAtFixedRate((Plugin)this.plugin, task -> runnable.run(), clamp(delay) * 50L, clamp(period) * 50L, TimeUnit.MILLISECONDS));
    }
    
    @Override
    public CompletableFuture<Void> runAtLocation(final Location location, final Runnable runnable) {
        final CompletableFuture<Void> future = new CompletableFuture<Void>();
        this.regionScheduler.execute((Plugin)this.plugin, location, () -> {
            runnable.run();
            future.complete(null);
            return;
        });
        return future;
    }
    
    @Override
    public CMITask runAtLocationLater(final Location location, final Runnable runnable, final long delay) {
        return new CMIFoliaTask(this.regionScheduler.runDelayed((Plugin)this.plugin, location, task -> runnable.run(), clamp(delay)));
    }
    
    @Override
    public CMITask runAtLocationTimer(final Location location, final Runnable runnable, final long delay, final long period) {
        return new CMIFoliaTask(this.regionScheduler.runAtFixedRate((Plugin)this.plugin, location, task -> runnable.run(), clamp(delay), clamp(period)));
    }
    
    @Override
    public CompletableFuture<CMITaskResult> runAtEntity(final Entity entity, final Runnable runnable) {
        final CompletableFuture<CMITaskResult> future = new CompletableFuture<CMITaskResult>();
        final boolean success = entity.getScheduler().execute((Plugin)this.plugin, () -> {
            runnable.run();
            future.complete(CMITaskResult.SUCCESS);
            return;
        }, (Runnable)null, 0L);
        if (!success) {
            future.complete(CMITaskResult.SCHEDULER_RETIRED);
        }
        return future;
    }
    
    @Override
    public CompletableFuture<CMITaskResult> runAtEntityWithFallback(final Entity entity, final Runnable runnable, final Runnable fallback) {
        final CompletableFuture<CMITaskResult> future = new CompletableFuture<CMITaskResult>();
        final boolean success = entity.getScheduler().execute((Plugin)this.plugin, () -> {
            runnable.run();
            future.complete(CMITaskResult.SUCCESS);
            return;
        }, () -> {
            fallback.run();
            future.complete(CMITaskResult.ENTITY_RETIRED);
            return;
        }, 0L);
        if (!success) {
            future.complete(CMITaskResult.SCHEDULER_RETIRED);
        }
        return future;
    }
    
    @Override
    public CMITask runAtEntityLater(final Entity entity, final Runnable runnable, final long delay) {
        return new CMIFoliaTask(entity.getScheduler().runDelayed((Plugin)this.plugin, task -> runnable.run(), (Runnable)null, clamp(delay)));
    }
    
    @Override
    public CMITask runAtEntityTimer(final Entity entity, final Runnable runnable, final long delay, final long period) {
        return new CMIFoliaTask(entity.getScheduler().runAtFixedRate((Plugin)this.plugin, task -> runnable.run(), (Runnable)null, clamp(delay), clamp(period)));
    }
}
