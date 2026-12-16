// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event.plugin;

import org.bukkit.event.Event;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.NBTItem;
import io.github.thebusybiscuit.slimefun4.api.events.PlayerRightClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.HumanEntity;
import java.util.HashMap;
import org.bukkit.GameMode;
import fr.k0bus.creativemanager.settings.Protections;
import io.github.thebusybiscuit.slimefun4.api.events.MultiBlockInteractEvent;
import java.util.Set;
import org.bukkit.plugin.PluginManager;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import org.bukkit.permissions.Permission;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class SlimeFun implements Listener
{
    final CreativeManager plugin;
    
    public SlimeFun(final CreativeManager plugin) {
        this.plugin = plugin;
        final PluginManager pm = plugin.getServer().getPluginManager();
        final Set<Permission> permissions = pm.getPermissions();
        final Permission perm = new Permission("creativemanager.bypass.slimefun");
        if (!permissions.contains(perm)) {
            pm.addPermission(perm);
        }
        K0busCore.getLog().log("&2Slimefun permissions registered ! &7[1]");
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onMultiBlockInteract(final MultiBlockInteractEvent e) {
        if (!CreativeManager.getSettings().getProtection(Protections.PL_SLIMEFUN)) {
            return;
        }
        if (!e.getPlayer().getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (e.getPlayer().hasPermission("creativemanager.bypass.slimefun")) {
            return;
        }
        final HashMap<String, String> replaceMap = new HashMap<String, String>();
        replaceMap.put("{PLUGIN}", "SlimeFun");
        K0busCore.sendMessage((HumanEntity)e.getPlayer(), CreativeManager.TAG + CreativeManager.getLang().getString("permission.plugin", replaceMap));
        e.setCancelled(true);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void protectBreakWithSlimefun(final BlockBreakEvent e) {
        if (!CreativeManager.getSettings().getProtection(Protections.PL_SLIMEFUN)) {
            return;
        }
        if (SlimefunItem.getByItem(e.getPlayer().getItemInUse()) == null) {
            return;
        }
        if (!e.getPlayer().getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (e.getPlayer().hasPermission("creativemanager.bypass.slimefun")) {
            return;
        }
        final HashMap<String, String> replaceMap = new HashMap<String, String>();
        replaceMap.put("{PLUGIN}", "SlimeFun");
        K0busCore.sendMessage((HumanEntity)e.getPlayer(), CreativeManager.TAG + CreativeManager.getLang().getString("permission.plugin", replaceMap));
        e.setCancelled(true);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void protectSlimefunItemInventory(final InventoryClickEvent e) {
        final Player p = (Player)e.getWhoClicked();
        if (!CreativeManager.getSettings().getProtection(Protections.PL_SLIMEFUN)) {
            return;
        }
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.slimefun")) {
            return;
        }
        if (SlimefunItem.getByItem(e.getCurrentItem()) != null) {
            final HashMap<String, String> replaceMap = new HashMap<String, String>();
            replaceMap.put("{PLUGIN}", "SlimeFun");
            K0busCore.sendMessage(e.getWhoClicked(), CreativeManager.TAG + CreativeManager.getLang().getString("permission.plugin", replaceMap));
            e.setCancelled(true);
            e.setCurrentItem((ItemStack)null);
            p.setItemOnCursor((ItemStack)null);
            p.updateInventory();
            return;
        }
        if (SlimefunItem.getByItem(e.getCursor()) != null) {
            final HashMap<String, String> replaceMap = new HashMap<String, String>();
            replaceMap.put("{PLUGIN}", "SlimeFun");
            K0busCore.sendMessage(e.getWhoClicked(), CreativeManager.TAG + CreativeManager.getLang().getString("permission.plugin", replaceMap));
            e.getWhoClicked().setItemOnCursor((ItemStack)null);
            e.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void protectSlimefunItemInteract(final PlayerRightClickEvent e) {
        if (!CreativeManager.getSettings().getProtection(Protections.PL_SLIMEFUN)) {
            return;
        }
        if (!e.getPlayer().getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (e.getPlayer().hasPermission("creativemanager.bypass.slimefun")) {
            return;
        }
        final NBTItem tmp = new NBTItem(e.getPlayer().getInventory().getItemInMainHand());
        if (tmp.hasNBTData() && tmp.hasKey("PublicBukkitValues") && tmp.getCompound("PublicBukkitValues").hasKey("slimefun:slimefun_item")) {
            final HashMap<String, String> replaceMap = new HashMap<String, String>();
            replaceMap.put("{PLUGIN}", "SlimeFun");
            K0busCore.sendMessage((HumanEntity)e.getPlayer(), CreativeManager.TAG + CreativeManager.getLang().getString("permission.plugin", replaceMap));
            e.setUseBlock(Event.Result.DENY);
            e.setUseItem(Event.Result.DENY);
            e.cancel();
        }
    }
}
