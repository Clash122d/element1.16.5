// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.animation;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.BiConsumer;

public class ObjectAnimation<T>
{
    AnimationProperties properties;
    BiConsumer<Double, T> action;
    Supplier<T> before;
    Consumer<T> after;
    T object;
    
    private ObjectAnimation(final Supplier<T> before) {
        this.before = null;
        this.after = null;
        this.before = before;
    }
    
    public static <T> ObjectAnimation<T> before(final Supplier<T> before) {
        return new ObjectAnimation<T>(before);
    }
    
    public ObjectAnimation<T> setProperties(final AnimationProperties properties) {
        this.properties = properties;
        return this;
    }
    
    public ObjectAnimation<T> setAction(final BiConsumer<Double, T> action) {
        this.action = action;
        return this;
    }
    
    public void start(final JavaPlugin plugin, final ExecutionMode mode) {
        this.runBefore(plugin, mode);
        this.runMain(plugin, mode);
        this.runAfter(plugin, mode);
    }
    
    public ObjectAnimation<T> after(final Consumer<T> after) {
        this.after = after;
        return this;
    }
    
    private void runAfter(final JavaPlugin plugin, final ExecutionMode mode) {
        if (this.after == null) {
            return;
        }
        switch (mode) {
            case ASYNC:
            case INSTANT_ASYNC: {
                Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)plugin, () -> this.after.accept(this.object), this.properties.frameDelayInTicks() + 1L);
                break;
            }
            case SYNC:
            case INSTANT_SYNC: {
                Bukkit.getScheduler().runTaskLater((Plugin)plugin, () -> this.after.accept(this.object), this.properties.frameDelayInTicks() + 1L);
                break;
            }
        }
    }
    
    private void runMain(final JavaPlugin plugin, final ExecutionMode mode) {
        while (this.properties.hasNextFrame()) {
            final double finalCurrent = this.properties.nextFrame();
            switch (mode) {
                case ASYNC:
                case INSTANT_ASYNC: {
                    Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)plugin, () -> this.action.accept(finalCurrent, this.object), this.properties.frameDelayInTicks());
                    continue;
                }
                case SYNC:
                case INSTANT_SYNC: {
                    Bukkit.getScheduler().runTaskLater((Plugin)plugin, () -> this.action.accept(finalCurrent, this.object), this.properties.frameDelayInTicks());
                    continue;
                }
            }
        }
    }
    
    private void runBefore(final JavaPlugin plugin, final ExecutionMode mode) {
        if (this.before == null) {
            return;
        }
        switch (mode) {
            case ASYNC: {
                Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, () -> this.object = this.before.get());
                break;
            }
            case SYNC: {
                Bukkit.getScheduler().runTask((Plugin)plugin, () -> this.object = this.before.get());
                break;
            }
            case INSTANT_ASYNC:
            case INSTANT_SYNC: {
                this.object = this.before.get();
                break;
            }
        }
    }
}
