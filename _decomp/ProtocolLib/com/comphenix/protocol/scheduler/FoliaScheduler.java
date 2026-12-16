// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.scheduler;

import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.function.Consumer;
import com.comphenix.protocol.reflect.accessors.Accessors;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class FoliaScheduler implements ProtocolScheduler
{
    private final Object foliaRegionScheduler;
    private final MethodAccessor runAtFixedRate;
    private final MethodAccessor runDelayed;
    private final MethodAccessor execute;
    private final MethodAccessor cancel;
    private final Object foliaAsyncScheduler;
    private final MethodAccessor executeAsync;
    private final Plugin plugin;
    
    public FoliaScheduler(final Plugin plugin) {
        this.plugin = plugin;
        final MethodAccessor getScheduler = Accessors.getMethodAccessor(Bukkit.getServer().getClass(), "getGlobalRegionScheduler", (Class<?>[])new Class[0]);
        this.foliaRegionScheduler = getScheduler.invoke(Bukkit.getServer(), new Object[0]);
        this.runAtFixedRate = Accessors.getMethodAccessor(this.foliaRegionScheduler.getClass(), "runAtFixedRate", Plugin.class, Consumer.class, Long.TYPE, Long.TYPE);
        this.execute = Accessors.getMethodAccessor(this.foliaRegionScheduler.getClass(), "run", Plugin.class, Consumer.class);
        this.runDelayed = Accessors.getMethodAccessor(this.foliaRegionScheduler.getClass(), "runDelayed", Plugin.class, Consumer.class, Long.TYPE);
        final MethodAccessor getAsyncScheduler = Accessors.getMethodAccessor(Bukkit.getServer().getClass(), "getAsyncScheduler", (Class<?>[])new Class[0]);
        this.foliaAsyncScheduler = getAsyncScheduler.invoke(Bukkit.getServer(), new Object[0]);
        this.executeAsync = Accessors.getMethodAccessor(this.foliaAsyncScheduler.getClass(), "runNow", Plugin.class, Consumer.class);
        final Class<?> taskClass = MinecraftReflection.getLibraryClass("io.papermc.paper.threadedregions.scheduler.ScheduledTask");
        this.cancel = Accessors.getMethodAccessor(taskClass, "cancel", (Class<?>[])new Class[0]);
    }
    
    @Override
    public Task scheduleSyncRepeatingTask(final Runnable task, final long delay, final long period) {
        final Object taskHandle = this.runAtFixedRate.invoke(this.foliaRegionScheduler, this.plugin, t -> task.run(), delay, period);
        return new FoliaTask(this.cancel, taskHandle);
    }
    
    @Override
    public Task runTask(final Runnable task) {
        final Object taskHandle = this.execute.invoke(this.foliaRegionScheduler, this.plugin, t -> task.run());
        return new FoliaTask(this.cancel, taskHandle);
    }
    
    @Override
    public Task scheduleSyncDelayedTask(final Runnable task, final long delay) {
        final Object taskHandle = this.runDelayed.invoke(this.foliaRegionScheduler, this.plugin, t -> task.run(), delay);
        return new FoliaTask(this.cancel, taskHandle);
    }
    
    @Override
    public Task runTaskAsync(final Runnable task) {
        final Object taskHandle = this.executeAsync.invoke(this.foliaAsyncScheduler, this.plugin, t -> task.run());
        return new FoliaTask(this.cancel, taskHandle);
    }
}
