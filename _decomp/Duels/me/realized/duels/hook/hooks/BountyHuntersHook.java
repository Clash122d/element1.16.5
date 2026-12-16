// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import org.bukkit.entity.Player;
import net.Indyuce.bountyhunters.api.event.BountyCreateEvent;
import org.bukkit.event.EventHandler;
import net.Indyuce.bountyhunters.api.event.BountyClaimEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Config;
import org.bukkit.event.Listener;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class BountyHuntersHook extends PluginHook<DuelsPlugin> implements Listener
{
    public static final String NAME = "BountyHunters";
    private final Config config;
    private final ArenaManagerImpl arenaManager;
    
    public BountyHuntersHook(final DuelsPlugin plugin) {
        super(plugin, "BountyHunters");
        this.config = plugin.getConfiguration();
        this.arenaManager = plugin.getArenaManager();
        try {
            Class.forName("net.Indyuce.bountyhunters.api.event.BountyClaimEvent");
            Class.forName("net.Indyuce.bountyhunters.api.event.BountyCreateEvent");
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException("This version of " + this.getName() + " is not supported. Please try upgrading to the latest version.");
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void on(final BountyClaimEvent event) {
        if (!this.config.isPreventBountyLoss() || !this.arenaManager.isInMatch(event.getClaimer())) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void on(final BountyCreateEvent event) {
        final Player target = event.getBounty().getTarget().getPlayer();
        if (!this.config.isPreventBountyLoss() || target == null || !this.arenaManager.isInMatch(target)) {
            return;
        }
        event.setCancelled(true);
    }
}
