// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.flow;

import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;

public class Flow<T>
{
    List<FlowAction<T>> actions;
    T object;
    private boolean suppressExceptions;
    
    public Flow(final T object) {
        this.actions = new ArrayList<FlowAction<T>>();
        this.suppressExceptions = true;
        this.object = object;
    }
    
    public static <T> Flow<T> of(final T object) {
        return new Flow<T>(object);
    }
    
    public Flow<T> doNotSuppressExceptions() {
        this.suppressExceptions = false;
        return this;
    }
    
    public Flow<T> next(final Consumer<T> action) {
        this.actions.add(new FlowSimpleAction<T>(action));
        return this;
    }
    
    public Flow<T> doUntil(final Consumer<T> action, final Predicate<T> predicate) {
        this.actions.add(new FlowWhileAction<T>(action, predicate));
        return this;
    }
    
    public Flow<T> doIf(final Consumer<T> action, final Predicate<T> predicate) {
        this.actions.add(new FlowIfAction<T>(action, predicate));
        return this;
    }
    
    public Flow<T> sleep(final int millis) {
        this.next(x -> {
            try {
                Thread.sleep(millis);
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
            }
            return;
        });
        return this;
    }
    
    public BukkitTask startAsync(final JavaPlugin plugin) {
        return Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, () -> this.startHere(plugin));
    }
    
    public BukkitTask startSync(final JavaPlugin plugin) {
        return Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, () -> this.startHere(plugin));
    }
    
    public BukkitTask startAsync(final JavaPlugin plugin, final int delay) {
        return Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)plugin, () -> this.startHere(plugin), (long)delay);
    }
    
    public BukkitTask startSync(final JavaPlugin plugin, final int delay) {
        return Bukkit.getScheduler().runTaskLater((Plugin)plugin, () -> this.startHere(plugin), (long)delay);
    }
    
    public BukkitTask startAsyncTimer(final JavaPlugin plugin, final int delay, final int period) {
        return Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)plugin, () -> this.startHere(plugin), (long)delay, (long)period);
    }
    
    public BukkitTask startSyncTimer(final JavaPlugin plugin, final int delay, final int period) {
        return Bukkit.getScheduler().runTaskTimer((Plugin)plugin, () -> this.startHere(plugin), (long)delay, (long)period);
    }
    
    public void startHere(final JavaPlugin plugin) {
        try {
            for (final FlowAction<T> action : this.actions) {
                action.run(this.object);
            }
        }
        catch (final Exception ignored) {
            if (!this.suppressExceptions) {
                ignored.printStackTrace();
            }
        }
    }
}
