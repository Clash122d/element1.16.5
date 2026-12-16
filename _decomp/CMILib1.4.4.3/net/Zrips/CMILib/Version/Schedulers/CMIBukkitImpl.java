// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.Schedulers;

import org.bukkit.entity.Entity;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.CompletableFuture;
import net.Zrips.CMILib.CMILib;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.plugin.java.JavaPlugin;

public class CMIBukkitImpl implements CMIBaseImpl
{
    private final JavaPlugin plugin;
    private final BukkitScheduler scheduler;
    
    public CMIBukkitImpl(final CMILib plugin) {
        this.plugin = plugin;
        this.scheduler = this.plugin.getServer().getScheduler();
    }
    
    @Override
    public CompletableFuture<Void> runTask(final Runnable runnable) {
        final CompletableFuture<Void> future = new CompletableFuture<Void>();
        this.scheduler.runTask((Plugin)this.plugin, () -> {
            runnable.run();
            future.complete(null);
            return;
        });
        return future;
    }
    
    @Override
    public CompletableFuture<Void> runTaskAsynchronously(final Runnable runnable) {
        final CompletableFuture<Void> future = new CompletableFuture<Void>();
        this.scheduler.runTaskAsynchronously((Plugin)this.plugin, () -> {
            runnable.run();
            future.complete(null);
            return;
        });
        return future;
    }
    
    @Override
    public CMITask runTaskLater(final Runnable runnable, final long delay) {
        return new CMIBukkitTask(this.scheduler.runTaskLater((Plugin)this.plugin, runnable, delay));
    }
    
    @Override
    public CMITask runLaterAsync(final Runnable runnable, final long delay) {
        return new CMIBukkitTask(this.scheduler.runTaskLaterAsynchronously((Plugin)this.plugin, runnable, delay));
    }
    
    @Override
    public CMITask scheduleSyncRepeatingTask(final Runnable runnable, final long delay, final long period) {
        return new CMIBukkitTask(this.scheduler.runTaskTimer((Plugin)this.plugin, runnable, delay, period));
    }
    
    @Override
    public CMITask runTimerAsync(final Runnable runnable, final long delay, final long period) {
        return new CMIBukkitTask(this.scheduler.runTaskTimerAsynchronously((Plugin)this.plugin, runnable, delay, period));
    }
    
    @Override
    public CompletableFuture<Void> runAtLocation(final Location location, final Runnable runnable) {
        final CompletableFuture<Void> future = new CompletableFuture<Void>();
        this.scheduler.runTask((Plugin)this.plugin, () -> {
            runnable.run();
            future.complete(null);
            return;
        });
        return future;
    }
    
    @Override
    public CMITask runAtLocationLater(final Location location, final Runnable runnable, final long delay) {
        return new CMIBukkitTask(this.scheduler.runTaskLater((Plugin)this.plugin, runnable, delay));
    }
    
    @Override
    public CMITask runAtLocationTimer(final Location location, final Runnable runnable, final long delay, final long period) {
        return new CMIBukkitTask(this.scheduler.runTaskTimer((Plugin)this.plugin, runnable, delay, period));
    }
    
    @Override
    public CompletableFuture<CMITaskResult> runAtEntity(final Entity entity, final Runnable runnable) {
        final CompletableFuture<CMITaskResult> future = new CompletableFuture<CMITaskResult>();
        this.scheduler.runTask((Plugin)this.plugin, () -> {
            runnable.run();
            future.complete(CMITaskResult.SUCCESS);
            return;
        });
        return future;
    }
    
    @Override
    public CompletableFuture<CMITaskResult> runAtEntityWithFallback(final Entity entity, final Runnable runnable, final Runnable fallback) {
        final CompletableFuture<CMITaskResult> future = new CompletableFuture<CMITaskResult>();
        this.scheduler.runTask((Plugin)this.plugin, () -> {
            if (entity.isValid()) {
                runnable.run();
                future.complete(CMITaskResult.SUCCESS);
            }
            else {
                fallback.run();
                future.complete(CMITaskResult.ENTITY_RETIRED);
            }
            return;
        });
        return future;
    }
    
    @Override
    public CMITask runAtEntityLater(final Entity entity, final Runnable runnable, final long delay) {
        return new CMIBukkitTask(this.scheduler.runTaskLater((Plugin)this.plugin, runnable, delay));
    }
    
    @Override
    public CMITask runAtEntityTimer(final Entity entity, final Runnable runnable, final long delay, final long period) {
        return new CMIBukkitTask(this.scheduler.runTaskTimer((Plugin)this.plugin, runnable, delay, period));
    }
}
