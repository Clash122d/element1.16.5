// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.scheduler;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import java.util.function.Supplier;
import org.bukkit.plugin.java.JavaPlugin;

public class VoidScheduler extends AbstractScheduler
{
    JavaPlugin registrant;
    private volatile Runnable action;
    private volatile Runnable lastlyAction;
    private volatile Supplier<Boolean> condition;
    
    private VoidScheduler() {
        this.registrant = null;
        this.action = (() -> {});
        this.lastlyAction = (() -> {});
        this.condition = null;
    }
    
    public static VoidScheduler create() {
        return new VoidScheduler();
    }
    
    public VoidScheduler perform(final Runnable action) {
        this.action = action;
        return this;
    }
    
    public VoidScheduler until(final Supplier<Boolean> condition) {
        this.condition = condition;
        return this;
    }
    
    public VoidScheduler async() {
        this.asyncTask = true;
        this.blocked = true;
        return this;
    }
    
    public VoidScheduler async(final boolean async) {
        this.asyncTask = async;
        this.blocked = (async || this.blocked);
        return this;
    }
    
    public VoidScheduler infinite() {
        this.infinite = true;
        return this;
    }
    
    public VoidScheduler infinite(final boolean infinite) {
        this.infinite = infinite;
        return this;
    }
    
    public VoidScheduler otherwise(final Runnable lastlyAction) {
        this.lastlyAction = lastlyAction;
        return this;
    }
    
    public BukkitTask registerTask(final JavaPlugin plugin, final long delay) {
        BukkitTask task;
        if (this.asyncTask) {
            task = Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)plugin, this::tick, delay, delay);
        }
        else {
            task = Bukkit.getScheduler().runTaskTimer((Plugin)plugin, this::tick, delay, delay);
        }
        this.registrant = plugin;
        this.taskId = task.getTaskId();
        Tasks.put(this.id, this);
        return task;
    }
    
    public int register(final JavaPlugin plugin, final long delay) {
        return this.registerTask(plugin, delay).getTaskId();
    }
    
    private void tick() {
        if (this.blocked && this.running) {
            return;
        }
        if (this.condition == null) {
            this.runWithCancelling(this.action);
        }
        else if (this.condition.get()) {
            this.run(this.action);
        }
        else {
            this.runWithCancelling(this.lastlyAction);
        }
    }
    
    private void runWithCancelling(final Runnable action) {
        try {
            this.running = true;
            action.run();
            if (!this.infinite) {
                Tasks.cancelTask(this.id);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        finally {
            this.running = false;
        }
    }
    
    private void run(final Runnable action) {
        try {
            this.running = true;
            action.run();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        finally {
            this.running = false;
        }
    }
}
