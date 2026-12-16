// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.personal;

import java.util.Iterator;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import java.util.HashSet;
import org.bukkit.entity.Player;
import ru.cwcode.cwutils.scheduler.Scheduler;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class DynamicBossBarManager
{
    ConcurrentHashMap<UUID, Set<DynamicBossBar>> bars;
    JavaPlugin plugin;
    
    public DynamicBossBarManager(final JavaPlugin plugin, final boolean async, final int delay) {
        this.bars = new ConcurrentHashMap<UUID, Set<DynamicBossBar>>();
        this.plugin = plugin;
        Scheduler.create().async(async).infinite().perform(this::tick).register(plugin, delay);
    }
    
    public void send(final Player player, final DynamicBossBar entry) {
        final Set<DynamicBossBar> bossBarEntries = this.getBossBarEntries(player);
        this.removeBar(player, entry.getUUID());
        bossBarEntries.add(entry);
    }
    
    @NotNull
    public Set<DynamicBossBar> getBossBarEntries(final Player player) {
        return this.bars.computeIfAbsent(player.getUniqueId(), uuid -> new HashSet());
    }
    
    private void tick() {
        for (final Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            final Set<DynamicBossBar> bossBarEntries = this.bars.get(onlinePlayer.getUniqueId());
            if (bossBarEntries != null) {
                if (bossBarEntries.isEmpty()) {
                    continue;
                }
                bossBarEntries.removeIf(bar -> {
                    if (bar.getShouldRemove().get()) {
                        bar.onRemove();
                        return true;
                    }
                    else {
                        bar.update(onlinePlayer);
                        return false;
                    }
                });
            }
        }
    }
    
    public void removeBar(final Player player, final UUID bar) {
        this.getBossBarEntries(player).removeIf(x -> {
            if (x.getUUID().equals(bar)) {
                x.onRemove();
                return true;
            }
            else {
                return false;
            }
        });
    }
}
