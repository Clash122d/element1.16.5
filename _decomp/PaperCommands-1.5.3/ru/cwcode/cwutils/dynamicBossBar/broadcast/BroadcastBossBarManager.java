// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.broadcast;

import org.jetbrains.annotations.NotNull;
import java.util.Queue;
import java.util.UUID;
import ru.cwcode.cwutils.scheduler.Scheduler;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.concurrent.ConcurrentLinkedQueue;

public class BroadcastBossBarManager
{
    ConcurrentLinkedQueue<BroadcastBossBar> bars;
    JavaPlugin plugin;
    
    public BroadcastBossBarManager(final JavaPlugin plugin, final boolean async, final int delay) {
        this.bars = new ConcurrentLinkedQueue<BroadcastBossBar>();
        this.plugin = plugin;
        Scheduler.create().async(async).infinite().perform(this::tick).register(plugin, delay);
    }
    
    public void add(final BroadcastBossBar bar) {
        this.removeBar(bar.getUUID());
        this.bars.add(bar);
    }
    
    public void removeBar(final UUID bar) {
        this.getBossBarEntries().removeIf(x -> {
            if (x.getUUID().equals(bar)) {
                x.onRemove();
                return true;
            }
            else {
                return false;
            }
        });
    }
    
    public void removeBar(final BroadcastBossBar bar) {
        this.getBossBarEntries().removeIf(x -> {
            if (x.getUUID().equals(bar.getUUID())) {
                x.onRemove();
                return true;
            }
            else {
                return false;
            }
        });
    }
    
    @NotNull
    public Queue<BroadcastBossBar> getBossBarEntries() {
        return this.bars;
    }
    
    private void tick() {
        if (this.bars == null || this.bars.isEmpty()) {
            return;
        }
        this.bars.removeIf(bar -> {
            if (bar.getShouldRemove().get()) {
                bar.onRemove();
                return true;
            }
            else {
                bar.update();
                return false;
            }
        });
    }
}
