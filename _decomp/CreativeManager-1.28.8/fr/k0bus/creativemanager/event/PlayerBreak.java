// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import fr.k0bus.creativemanager.log.BlockLog;
import org.bukkit.Material;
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
import org.bukkit.event.block.BlockBreakEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class PlayerBreak implements Listener
{
    private final CreativeManager plugin;
    
    public PlayerBreak(final CreativeManager instance) {
        this.plugin = instance;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onBreak(final BlockBreakEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final Player p = e.getPlayer();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (!CreativeManager.getSettings().getProtection(Protections.BUILD)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.build")) {
            return;
        }
        if (p.getGameMode() == GameMode.CREATIVE) {
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.build"));
            }
            e.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void checkBlacklist(final BlockBreakEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final Player p = e.getPlayer();
        final String blockName = e.getBlock().getType().name().toLowerCase();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blacklist.break")) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blacklist.break." + blockName)) {
            return;
        }
        final List<String> blacklist = CreativeManager.getSettings().getBreakBL();
        if (SearchUtils.inList(blacklist, blockName)) {
            final HashMap<String, String> replaceMap = new HashMap<String, String>();
            replaceMap.put("{BLOCK}", StringUtils.proper(e.getBlock().getType().name()));
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("blacklist.place", replaceMap));
            }
            e.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void checkLog(final BlockBreakEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final Player p = e.getPlayer();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            if (p.hasPermission("creativemanager.bypass.log")) {
                return;
            }
            if (!CreativeManager.getSettings().getProtection(Protections.LOOT)) {
                return;
            }
            final BlockLog blockLog = this.plugin.getDataManager().getBlockFrom(e.getBlock().getLocation());
            if (blockLog != null && blockLog.isCreative()) {
                e.getBlock().setType(Material.AIR);
                this.plugin.getDataManager().removeBlock(blockLog.getLocation());
                e.setCancelled(true);
            }
        }
        else {
            final BlockLog blockLog = this.plugin.getDataManager().getBlockFrom(e.getBlock().getLocation());
            if (blockLog != null) {
                this.plugin.getDataManager().removeBlock(blockLog.getLocation());
            }
        }
    }
}
