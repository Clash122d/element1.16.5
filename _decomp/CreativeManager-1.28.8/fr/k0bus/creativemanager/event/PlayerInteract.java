// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventPriority;
import org.bukkit.inventory.meta.SpawnEggMeta;
import fr.k0bus.creativemanager.settings.Protections;
import org.bukkit.event.block.Action;
import org.bukkit.event.EventHandler;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import java.util.HashMap;
import fr.k0bus.creativemanager.utils.SearchUtils;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Listener;

public class PlayerInteract implements Listener
{
    @EventHandler
    public void checkBlacklistUse(final PlayerInteractEvent e) {
        final Player p = e.getPlayer();
        final ItemStack itemStack = e.getItem();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (itemStack == null) {
            return;
        }
        final String itemName = itemStack.getType().name().toLowerCase();
        if (p.hasPermission("creativemanager.bypass.blacklist.use")) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blacklist.use." + itemName)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blacklist.use" + itemName)) {
            return;
        }
        final List<String> blacklist = CreativeManager.getSettings().getUseBL();
        if (SearchUtils.inList(blacklist, itemName)) {
            final HashMap<String, String> replaceMap = new HashMap<String, String>();
            replaceMap.put("{ITEM}", StringUtils.proper(itemName));
            K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("blacklist.use", replaceMap));
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void checkBlacklistUseBlock(final PlayerInteractEvent e) {
        final Player p = e.getPlayer();
        final List<String> blacklist = CreativeManager.getSettings().getUseBlockBL();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (!e.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK)) {
            return;
        }
        if (e.getClickedBlock() == null) {
            return;
        }
        final String itemName = e.getClickedBlock().getType().name().toLowerCase();
        if (blacklist.isEmpty()) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blacklist.useblock")) {
            return;
        }
        if (SearchUtils.inList(blacklist, itemName)) {
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("blacklist.useblock"));
            }
            e.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void checkSpawnEgg(final PlayerInteractEvent e) {
        final Player p = e.getPlayer();
        final ItemStack itemStack = e.getItem();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (itemStack == null) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.spawn_egg")) {
            return;
        }
        if (!CreativeManager.getSettings().getProtection(Protections.SPAWN)) {
            return;
        }
        try {
            Class.forName("org.bukkit.inventory.meta.SpawnEggMeta");
            if (itemStack.getItemMeta() instanceof SpawnEggMeta) {
                if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                    K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.spawn"));
                }
                e.setCancelled(true);
            }
        }
        catch (final ClassNotFoundException ex) {}
    }
}
