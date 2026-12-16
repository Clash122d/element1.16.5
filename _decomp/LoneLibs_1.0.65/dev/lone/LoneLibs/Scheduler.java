// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs;

import java.util.ArrayList;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitScheduler;
import java.util.ListIterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import org.bukkit.scheduler.BukkitTask;
import java.util.List;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;

public class Scheduler
{
    private final Plugin plugin;
    private final HashMap<String, List<BukkitTask>> scheduled;
    private final ExecutorService exe;
    
    public Scheduler(final Plugin plugin) {
        this.scheduled = new HashMap<String, List<BukkitTask>>();
        this.exe = Executors.newCachedThreadPool();
        this.plugin = plugin;
    }
    
    private String getCallerClassName() {
        return Thread.currentThread().getStackTrace()[3].getClassName();
    }
    
    public void unregisterTasks(final Class<?> clazz) {
        final List<BukkitTask> bukkitTasks = this.scheduled.get(clazz.getName());
        if (bukkitTasks != null) {
            final ListIterator<BukkitTask> iter = bukkitTasks.listIterator();
            while (iter.hasNext()) {
                final BukkitTask entry = iter.next();
                if (entry != null) {
                    entry.cancel();
                }
                iter.remove();
            }
        }
    }
    
    public BukkitScheduler get() {
        return Bukkit.getServer().getScheduler();
    }
    
    public void async(final Runnable task) {
        Bukkit.getScheduler().runTaskAsynchronously(this.plugin, task);
    }
    
    public void async(final Runnable task, final long delayTicks) {
        Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, task, delayTicks);
    }
    
    public BukkitTask asyncLoop(final Consumer<BukkitRunnable> task, final long delayTicks, final long delay) {
        final BukkitTask bukkitTask = new BukkitRunnable() {
            public void run() {
                task.accept(this);
            }
        }.runTaskTimerAsynchronously(this.plugin, delayTicks, delay);
        this.scheduled.computeIfAbsent(this.getCallerClassName(), k -> new ArrayList()).add(bukkitTask);
        return bukkitTask;
    }
    
    public void sync(final Runnable task) {
        Bukkit.getScheduler().runTask(this.plugin, task);
    }
    
    public void sync(final Runnable task, final long delayTicks) {
        Bukkit.getScheduler().runTaskLater(this.plugin, task, delayTicks);
    }
    
    public void delaySyncIf(final Runnable task, final long delayTicks, final boolean b) {
        if (b) {
            Bukkit.getScheduler().runTaskLater(this.plugin, task, delayTicks);
        }
        else {
            task.run();
        }
    }
    
    public BukkitTask syncLoop(final Consumer<BukkitRunnable> task, final long delayTicks, final long delay) {
        final BukkitTask bukkitTask = new BukkitRunnable() {
            public void run() {
                task.accept(this);
            }
        }.runTaskTimer(this.plugin, delayTicks, delay);
        this.scheduled.computeIfAbsent(this.getCallerClassName(), k -> new ArrayList()).add(bukkitTask);
        return bukkitTask;
    }
    
    public void syncLoop(final Runnable task, final long delay) {
        final BukkitTask bukkitTask = Bukkit.getScheduler().runTaskTimer(this.plugin, task, delay, delay);
        this.scheduled.computeIfAbsent(this.getCallerClassName(), k -> new ArrayList()).add(bukkitTask);
    }
    
    public void asyncNonBukkitIf(final Runnable task, final boolean b) {
        if (b) {
            this.exe.submit(task);
        }
        else {
            task.run();
        }
    }
    
    public void asyncNonBukkit(final Runnable task) {
        this.exe.submit(task);
    }
    
    public void asyncNonBukkit(final Runnable task, final int delayMs) {
        this.exe.submit(() -> {
            try {
                Thread.sleep(delayMs);
            }
            catch (final InterruptedException ex) {}
            task.run();
        });
    }
    
    public void syncDelayedIf(final Runnable runnable, final boolean b) {
        this.syncDelayedIf(runnable, b, 0L);
    }
    
    public void syncDelayedIf(final Runnable runnable, final boolean b, final long delay) {
        if (b) {
            this.sync(runnable, delay);
        }
        else {
            runnable.run();
        }
    }
}
