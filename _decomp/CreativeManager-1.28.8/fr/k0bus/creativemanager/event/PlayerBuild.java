// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.OfflinePlayer;
import fr.k0bus.creativemanager.log.BlockLog;
import java.util.List;
import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import java.util.HashMap;
import fr.k0bus.creativemanager.utils.SearchUtils;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import fr.k0bus.creativemanager.settings.Protections;
import org.bukkit.GameMode;
import org.bukkit.event.block.BlockPlaceEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class PlayerBuild implements Listener
{
    private final CreativeManager plugin;
    
    public PlayerBuild(final CreativeManager instance) {
        this.plugin = instance;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void checkBuild(final BlockPlaceEvent e) {
        final Player p = e.getPlayer();
        if (p.getGameMode() == GameMode.CREATIVE && CreativeManager.getSettings().getProtection(Protections.BUILD) && !p.hasPermission("creativemanager.bypass.build")) {
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.build"));
            }
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void checkBlackList(final BlockPlaceEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final Player p = e.getPlayer();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        final List<String> blacklist = CreativeManager.getSettings().getPlaceBL();
        final String blockName = e.getBlock().getType().name().toLowerCase();
        if (blacklist.isEmpty()) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blacklist.place")) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blacklist.place." + blockName)) {
            return;
        }
        if (SearchUtils.inList(blacklist, blockName)) {
            final HashMap<String, String> replaceMap = new HashMap<String, String>();
            replaceMap.put("{BLOCK}", StringUtils.proper(e.getBlock().getType().name()));
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("blacklist.place", replaceMap));
            }
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void logBlock(final BlockPlaceEvent e) {
        final Player p = e.getPlayer();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.logged")) {
            return;
        }
        if (!e.isCancelled()) {
            this.plugin.getDataManager().addBlock(new BlockLog(e.getBlock(), (OfflinePlayer)e.getPlayer()));
        }
    }
    
    @EventHandler
    public void checkLog(final BlockPlaceEvent e) {
        final Player p = e.getPlayer();
        if (p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        final BlockLog blockLog = this.plugin.getDataManager().getBlockFrom(e.getBlock().getLocation());
        if (blockLog != null && blockLog.isCreative()) {
            this.plugin.getDataManager().removeBlock(blockLog.getLocation());
        }
    }
}
