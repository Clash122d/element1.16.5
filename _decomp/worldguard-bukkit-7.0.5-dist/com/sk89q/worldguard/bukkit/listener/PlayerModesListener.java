// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.session.handler.WaterBreathing;
import java.util.logging.Level;
import com.sk89q.worldguard.session.handler.GodMode;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.event.player.ProcessPlayerEvent;
import org.bukkit.command.CommandSender;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import java.util.logging.Logger;

public class PlayerModesListener extends AbstractListener
{
    private static final Logger log;
    private static final String INVINCIBLE_PERMISSION = "worldguard.auto-invincible";
    private static final String INVINCIBLE_GROUP = "wg-invincible";
    private static final String AMPHIBIOUS_GROUP = "wg-amphibious";
    
    public PlayerModesListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    private boolean hasGodModeGroup(final Player player) {
        return AbstractListener.getConfig().useGodGroup && this.getPlugin().inGroup((OfflinePlayer)player, "wg-invincible");
    }
    
    private boolean hasGodModePermission(final Player player) {
        return AbstractListener.getConfig().useGodPermission && this.getPlugin().hasPermission((CommandSender)player, "worldguard.auto-invincible");
    }
    
    private boolean hasAmphibiousGroup(final Player player) {
        return AbstractListener.getConfig().useAmphibiousGroup && this.getPlugin().inGroup((OfflinePlayer)player, "wg-amphibious");
    }
    
    @EventHandler
    public void onProcessPlayer(final ProcessPlayerEvent event) {
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
        final Session session = WorldGuard.getInstance().getPlatform().getSessionManager().get(localPlayer);
        if ((this.hasGodModeGroup(player) || this.hasGodModePermission(player)) && GodMode.set(localPlayer, session, true)) {
            PlayerModesListener.log.log(Level.INFO, "Enabled auto-god mode for " + player.getName());
        }
        if (this.hasAmphibiousGroup(player) && WaterBreathing.set(localPlayer, session, true)) {
            PlayerModesListener.log.log(Level.INFO, "Enabled water breathing mode for " + player.getName() + " (player is in group 'wg-amphibious')");
        }
    }
    
    static {
        log = Logger.getLogger(PlayerModesListener.class.getCanonicalName());
    }
}
