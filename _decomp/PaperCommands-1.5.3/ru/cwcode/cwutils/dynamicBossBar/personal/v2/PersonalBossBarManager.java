// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.personal.v2;

import java.util.Map;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.player.PlayerQuitEvent;
import ru.cwcode.cwutils.event.EventHandler;
import ru.cwcode.cwutils.scheduler.Scheduler;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PersonalBossBarManager
{
    ConcurrentHashMap<UUID, PersonalBossBar> bars;
    JavaPlugin plugin;
    
    public PersonalBossBarManager(final JavaPlugin plugin, final boolean async, final int delay) {
        this.bars = new ConcurrentHashMap<UUID, PersonalBossBar>();
        this.plugin = plugin;
        Scheduler.create().async(async).infinite().perform(this::tick).register(plugin, delay);
        new EventHandler(PlayerQuitEvent.class, event -> this.onQuit(event.getPlayer()), (Plugin)plugin);
    }
    
    public void add(final PersonalBossBar personalBossBar) {
        this.bars.put(personalBossBar.uuid, personalBossBar);
    }
    
    public void remove(final PersonalBossBar personalBossBar) {
        this.bars.remove(personalBossBar.uuid);
        personalBossBar.delete();
    }
    
    protected void onQuit(final Player player) {
        this.bars.values().forEach(personalBossBar -> personalBossBar.remove(player));
    }
    
    protected void tick() {
        final Collection<? extends Player> onlinePlayers = Bukkit.getOnlinePlayers();
        this.bars.entrySet().removeIf(entry -> entry.getValue().shouldRemove());
        for (final PersonalBossBar personalBossBar : this.bars.values()) {
            for (final Player player : onlinePlayers) {
                personalBossBar.update(player);
            }
        }
    }
}
