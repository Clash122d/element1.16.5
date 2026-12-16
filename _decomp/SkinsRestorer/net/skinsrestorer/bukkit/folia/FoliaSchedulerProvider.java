// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.folia;

import net.skinsrestorer.shadow.javax.inject.Inject;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.concurrent.TimeUnit;
import org.bukkit.entity.Entity;
import java.util.function.Consumer;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Server;
import net.skinsrestorer.bukkit.utils.SchedulerProvider;

public class FoliaSchedulerProvider implements SchedulerProvider
{
    private final Server server;
    private final JavaPlugin plugin;
    
    public static boolean isAvailable() {
        try {
            Server.class.getMethod("getAsyncScheduler", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final NoSuchMethodException e) {
            return false;
        }
    }
    
    @Override
    public void runAsync(final Runnable runnable) {
        this.server.getAsyncScheduler().runNow((Plugin)this.plugin, (Consumer)this.getCancellingTaskConsumer(runnable));
    }
    
    @Override
    public void runSync(final Runnable runnable) {
        this.server.getGlobalRegionScheduler().run((Plugin)this.plugin, (Consumer)this.getCancellingTaskConsumer(runnable));
    }
    
    @Override
    public void runSyncDelayed(final Runnable runnable, final long ticks) {
        this.server.getGlobalRegionScheduler().runDelayed((Plugin)this.plugin, (Consumer)this.getCancellingTaskConsumer(runnable), ticks);
    }
    
    @Override
    public void runSyncToEntity(final Entity entity, final Runnable runnable) {
        entity.getScheduler().run((Plugin)this.plugin, (Consumer)this.getCancellingTaskConsumer(runnable), (Runnable)null);
    }
    
    @Override
    public void runSyncToEntityDelayed(final Entity entity, final Runnable runnable, final long ticks) {
        entity.getScheduler().runDelayed((Plugin)this.plugin, (Consumer)this.getCancellingTaskConsumer(runnable), (Runnable)null, ticks);
    }
    
    @Override
    public void runRepeatAsync(final Runnable runnable, final int delay, final int interval, final TimeUnit timeUnit) {
        this.server.getAsyncScheduler().runAtFixedRate((Plugin)this.plugin, (Consumer)this.getCancellingTaskConsumer(runnable), (long)delay, (long)interval, timeUnit);
    }
    
    @Override
    public void unregisterTasks() {
        this.server.getAsyncScheduler().cancelTasks((Plugin)this.plugin);
        this.server.getGlobalRegionScheduler().cancelTasks((Plugin)this.plugin);
    }
    
    private Consumer<ScheduledTask> getCancellingTaskConsumer(final Runnable runnable) {
        return scheduledTask -> {
            if (this.plugin.isEnabled()) {
                runnable.run();
            }
            else {
                scheduledTask.cancel();
            }
        };
    }
    
    @Inject
    public FoliaSchedulerProvider(final Server server, final JavaPlugin plugin) {
        this.server = server;
        this.plugin = plugin;
    }
}
