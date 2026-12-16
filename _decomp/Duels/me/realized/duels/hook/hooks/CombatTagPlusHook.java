// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import org.bukkit.event.EventHandler;
import net.minelink.ctplus.event.PlayerCombatTagEvent;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.realized.duels.request.RequestManagerImpl;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class CombatTagPlusHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "CombatTagPlus";
    private final Config config;
    private final ArenaManagerImpl arenaManager;
    private final RequestManagerImpl requestManager;
    
    public CombatTagPlusHook(final DuelsPlugin plugin) {
        super(plugin, "CombatTagPlus");
        this.config = plugin.getConfiguration();
        this.arenaManager = plugin.getArenaManager();
        this.requestManager = plugin.getRequestManager();
        Bukkit.getPluginManager().registerEvents((Listener)new CombatTagPlusListener(), (Plugin)plugin);
    }
    
    public boolean isTagged(final Player player) {
        return this.config.isCtpPreventDuel() && ((CombatTagPlus)this.getPlugin()).getTagManager().isTagged(player.getUniqueId());
    }
    
    public class CombatTagPlusListener implements Listener
    {
        @EventHandler(ignoreCancelled = true)
        public void onPlayerCombatTagEvent(final PlayerCombatTagEvent event) {
            final Player player = event.getPlayer();
            if (player == null) {
                return;
            }
            CombatTagPlusHook.this.requestManager.autoRemoveAutoRequest(player);
            final Player victim = event.getVictim();
            if (victim != null) {
                CombatTagPlusHook.this.requestManager.autoRemoveAutoRequest(victim);
            }
            if (!CombatTagPlusHook.this.config.isCtpPreventTag()) {
                return;
            }
            if (!CombatTagPlusHook.this.arenaManager.isInMatch(player)) {
                return;
            }
            event.setCancelled(true);
        }
    }
}
