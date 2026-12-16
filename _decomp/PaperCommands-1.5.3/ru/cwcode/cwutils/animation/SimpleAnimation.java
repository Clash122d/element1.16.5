// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.animation;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.function.Consumer;

public class SimpleAnimation
{
    AnimationProperties properties;
    Consumer<Double> action;
    private Runnable before;
    private Runnable after;
    private boolean andBack;
    
    public SimpleAnimation() {
        this.before = null;
        this.after = null;
        this.andBack = false;
    }
    
    public SimpleAnimation setProperties(final AnimationProperties properties) {
        this.properties = properties;
        return this;
    }
    
    public SimpleAnimation setAction(final Consumer<Double> action) {
        this.action = action;
        return this;
    }
    
    public void start(final JavaPlugin plugin, final ExecutionMode mode) {
        this.runBefore(plugin, mode);
        this.runMain(plugin, mode);
        this.runAfter(plugin, mode);
    }
    
    public SimpleAnimation before(final Runnable before) {
        this.before = before;
        return this;
    }
    
    public SimpleAnimation after(final Runnable after) {
        this.after = after;
        return this;
    }
    
    public SimpleAnimation andBack() {
        this.andBack = true;
        return this;
    }
    
    private void runAfter(final JavaPlugin plugin, final ExecutionMode mode) {
        if (this.after == null) {
            return;
        }
        switch (mode) {
            case ASYNC:
            case INSTANT_ASYNC: {
                Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)plugin, () -> this.after.run(), this.properties.frameDelayInTicks() + 1L);
                break;
            }
            case SYNC:
            case INSTANT_SYNC: {
                Bukkit.getScheduler().runTaskLater((Plugin)plugin, () -> this.after.run(), this.properties.frameDelayInTicks() + 1L);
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
                    Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)plugin, () -> this.action.accept(finalCurrent), this.properties.frameDelayInTicks());
                    if (this.andBack) {
                        Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)plugin, () -> this.action.accept(finalCurrent), this.properties.lastFrameDelayInTicks() * 2L - this.properties.frameDelayInTicks());
                        continue;
                    }
                    continue;
                }
                case SYNC:
                case INSTANT_SYNC: {
                    Bukkit.getScheduler().runTaskLater((Plugin)plugin, () -> this.action.accept(finalCurrent), this.properties.frameDelayInTicks());
                    if (this.andBack) {
                        Bukkit.getScheduler().runTaskLater((Plugin)plugin, () -> this.action.accept(finalCurrent), this.properties.lastFrameDelayInTicks() * 2L - this.properties.frameDelayInTicks());
                        continue;
                    }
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
                Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, () -> this.before.run());
                break;
            }
            case SYNC: {
                Bukkit.getScheduler().runTask((Plugin)plugin, () -> this.before.run());
                break;
            }
            case INSTANT_ASYNC:
            case INSTANT_SYNC: {
                this.before.run();
                break;
            }
        }
    }
}
