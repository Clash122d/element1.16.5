// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import org.bukkit.event.EventHandler;
import me.NoChance.PvPManager.Events.PlayerTagEvent;
import me.NoChance.PvPManager.PvPlayer;
import me.NoChance.PvPManager.Managers.PlayerHandler;
import me.NoChance.PvPManager.PvPManager;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class PvPManagerHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "PvPManager";
    private final Config config;
    private final ArenaManagerImpl arenaManager;
    
    public PvPManagerHook(final DuelsPlugin plugin) {
        super(plugin, "PvPManager");
        this.config = plugin.getConfiguration();
        this.arenaManager = plugin.getArenaManager();
        try {
            Class.forName("me.NoChance.PvPManager.Events.PlayerTagEvent");
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException("This version of " + this.getName() + " is not supported. Please try upgrading to the latest version.");
        }
        Bukkit.getPluginManager().registerEvents((Listener)new PvPManagerListener(), (Plugin)plugin);
    }
    
    public boolean isTagged(final Player player) {
        if (this.config.isPmPreventDuel()) {
            return false;
        }
        final PlayerHandler playerHandler = ((PvPManager)this.getPlugin()).getPlayerHandler();
        if (playerHandler == null) {
            return false;
        }
        final PvPlayer pvPlayer = playerHandler.get(player);
        return pvPlayer != null && pvPlayer.isInCombat();
    }
    
    public class PvPManagerListener implements Listener
    {
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerTagEvent event) {
            if (!PvPManagerHook.this.config.isPmPreventTag()) {
                return;
            }
            final Player player = event.getPlayer();
            if (!PvPManagerHook.this.arenaManager.isInMatch(player)) {
                return;
            }
            event.setCancelled(true);
        }
    }
}
