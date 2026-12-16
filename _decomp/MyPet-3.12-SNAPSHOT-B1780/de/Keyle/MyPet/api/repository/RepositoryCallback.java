// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.repository;

import de.Keyle.MyPet.MyPetApi;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public abstract class RepositoryCallback<T> extends BukkitRunnable
{
    T value;
    
    public void setValue(final T value) {
        this.value = value;
    }
    
    public void run() {
        this.callback(this.value);
    }
    
    public abstract void callback(final T p0);
    
    public void run(final T value) {
        this.setValue(value);
        this.callback(value);
    }
    
    public synchronized BukkitTask runTask(final Plugin plugin, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTask(plugin);
    }
    
    public synchronized BukkitTask runTaskAsynchronously(final Plugin plugin, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskAsynchronously(plugin);
    }
    
    public synchronized BukkitTask runTaskLater(final Plugin plugin, final long delay, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskLater(plugin, delay);
    }
    
    public synchronized BukkitTask runTaskLaterAsynchronously(final Plugin plugin, final long delay, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskLaterAsynchronously(plugin, delay);
    }
    
    public synchronized BukkitTask runTaskTimer(final Plugin plugin, final long delay, final long period, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskTimer(plugin, delay, period);
    }
    
    public synchronized BukkitTask runTaskTimerAsynchronously(final Plugin plugin, final long delay, final long period, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskTimerAsynchronously(plugin, delay, period);
    }
    
    public synchronized BukkitTask runTask(final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTask((Plugin)MyPetApi.getPlugin());
    }
    
    public synchronized BukkitTask runTaskAsynchronously(final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    public synchronized BukkitTask runTaskLater(final long delay, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskLater((Plugin)MyPetApi.getPlugin(), delay);
    }
    
    public synchronized BukkitTask runTaskLaterAsynchronously(final long delay, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskLaterAsynchronously((Plugin)MyPetApi.getPlugin(), delay);
    }
    
    public synchronized BukkitTask runTaskTimer(final long delay, final long period, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskTimer((Plugin)MyPetApi.getPlugin(), delay, period);
    }
    
    public synchronized BukkitTask runTaskTimerAsynchronously(final long delay, final long period, final T value) throws IllegalArgumentException, IllegalStateException {
        this.setValue(value);
        return super.runTaskTimerAsynchronously((Plugin)MyPetApi.getPlugin(), delay, period);
    }
}
