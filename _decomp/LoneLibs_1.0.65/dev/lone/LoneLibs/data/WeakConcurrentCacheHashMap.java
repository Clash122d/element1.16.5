// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.data;

import org.bukkit.scheduler.BukkitRunnable;
import java.util.Iterator;
import lonelibs.org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import dev.lone.LoneLibs.Scheduler;
import dev.lone.LoneLibs.Main;
import lonelibs.org.jetbrains.annotations.Nullable;
import org.bukkit.scheduler.BukkitTask;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
public class WeakConcurrentCacheHashMap<K, V> extends ConcurrentHashMap<K, V>
{
    private final Map<K, Long> times;
    private long expirationTicks;
    @Nullable
    private BukkitTask bukkitTask;
    
    public WeakConcurrentCacheHashMap() {
        this.times = new ConcurrentHashMap<K, Long>();
        this.expirationTicks = 6000L;
        this.init();
    }
    
    public WeakConcurrentCacheHashMap(final long expirationTicks) {
        this.times = new ConcurrentHashMap<K, Long>();
        this.expirationTicks = 6000L;
        this.expirationTicks = expirationTicks;
        this.init();
    }
    
    public void init() {
        final Scheduler scheduler = new Scheduler((Plugin)Main.inst);
        this.bukkitTask = scheduler.asyncLoop(task -> this.cleanup(), this.expirationTicks, this.expirationTicks);
    }
    
    @Override
    public V put(@NotNull final K key, @NotNull final V value) {
        this.times.put(key, System.currentTimeMillis());
        return super.put(key, value);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> m) {
        for (final Map.Entry<? extends K, ? extends V> entry : m.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public V putIfAbsent(final K key, final V value) {
        final V prevValue = super.putIfAbsent(key, value);
        this.times.put(key, System.currentTimeMillis());
        return prevValue;
    }
    
    @Override
    public V remove(@NotNull final Object key) {
        final V remove = super.remove(key);
        if (remove != null) {
            this.times.remove(key);
            if (this.size() == 0) {
                this.cancelTask();
            }
        }
        return remove;
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        final boolean remove = super.remove(key, value);
        if (remove) {
            this.times.remove(key, value);
            if (this.size() == 0) {
                this.cancelTask();
            }
        }
        return remove;
    }
    
    public void deleteCompletely() {
        this.clear();
        this.times.clear();
        this.cancelTask();
    }
    
    private void cleanup() {
        final long currentMs = System.currentTimeMillis();
        final Iterator<Map.Entry<K, Long>> iterator = this.times.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<K, Long> entry = iterator.next();
            if (currentMs >= this.times.get(entry.getKey()) + this.expirationTicks) {
                iterator.remove();
                this.times.remove(entry.getKey());
            }
        }
        if (this.size() == 0) {
            this.cancelTask();
        }
    }
    
    private void cancelTask() {
        if (this.bukkitTask == null) {
            return;
        }
        this.bukkitTask.cancel();
        this.bukkitTask = null;
    }
}
