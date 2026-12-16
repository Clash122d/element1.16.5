// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.scheduler;

import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.function.Predicate;
import java.util.function.Consumer;

public class Scheduler<T> extends AbstractScheduler
{
    private final T anything;
    private volatile Consumer<T> action;
    private volatile Consumer<T> lastlyAction;
    private volatile Predicate<T> condition;
    
    protected Scheduler(final T anything) {
        this.action = (x -> {});
        this.lastlyAction = (x -> {});
        this.condition = null;
        this.anything = anything;
    }
    
    public static <T> Scheduler<T> create(final T anything) {
        return new Scheduler<T>(anything);
    }
    
    public static VoidScheduler create() {
        return VoidScheduler.create();
    }
    
    public Scheduler<T> perform(final Consumer<T> action) {
        this.action = action;
        return this;
    }
    
    public Scheduler<T> until(final Predicate<T> condition) {
        this.condition = condition;
        return this;
    }
    
    public Scheduler<T> async() {
        this.asyncTask = true;
        this.blocked = true;
        return this;
    }
    
    public Scheduler<T> async(final boolean async) {
        this.asyncTask = async;
        this.blocked = (async || this.blocked);
        return this;
    }
    
    public Scheduler<T> infinite() {
        this.infinite = true;
        return this;
    }
    
    public Scheduler<T> infinite(final boolean infinite) {
        this.infinite = infinite;
        return this;
    }
    
    public Scheduler<T> otherwise(final Consumer<T> lastlyAction) {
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
        else if (this.condition.test(this.anything)) {
            this.run(this.action);
        }
        else {
            this.runWithCancelling(this.lastlyAction);
        }
    }
    
    private void runWithCancelling(final Consumer<T> action) {
        try {
            this.running = true;
            action.accept(this.anything);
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
    
    private void run(final Consumer<T> action) {
        try {
            this.running = true;
            action.accept(this.anything);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        finally {
            this.running = false;
        }
    }
    
    public static void runSync(@NotNull final JavaPlugin plugin, @NotNull final Runnable runnable) {
        if (Bukkit.isPrimaryThread()) {
            runnable.run();
        }
        else {
            Bukkit.getScheduler().runTask((Plugin)plugin, runnable);
        }
    }
}
