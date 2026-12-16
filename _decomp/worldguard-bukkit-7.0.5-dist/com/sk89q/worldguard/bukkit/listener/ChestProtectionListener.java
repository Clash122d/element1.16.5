// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Keyed;
import org.bukkit.Tag;
import org.bukkit.event.block.SignChangeEvent;
import com.sk89q.worldguard.bukkit.event.block.UseBlockEvent;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.bukkit.event.block.BreakBlockEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.ChatColor;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import com.sk89q.worldguard.bukkit.event.block.PlaceBlockEvent;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.bukkit.event.DelegateEvent;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

public class ChestProtectionListener extends AbstractListener
{
    public ChestProtectionListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    private void sendMessage(final DelegateEvent event, final Player player, final String message) {
        if (!event.isSilent()) {
            player.sendMessage(message);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlaceBlock(final PlaceBlockEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        if (player != null) {
            final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)AbstractListener.getWorldConfig(WorldGuardPlugin.inst().wrapPlayer(player));
            if (!wcfg.signChestProtection) {
                return;
            }
            event.filter(target -> {
                if (wcfg.getChestProtection().isChest(BukkitAdapter.asBlockType(event.getEffectiveMaterial())) && wcfg.isChestProtected(BukkitAdapter.adapt(target.getBlock().getLocation()), WorldGuardPlugin.inst().wrapPlayer(player))) {
                    this.sendMessage(event, player, ChatColor.DARK_RED + "This spot is for a chest that you don't have permission for.");
                    return false;
                }
                else {
                    return true;
                }
            }, true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBreakBlock(final BreakBlockEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld()));
        if (!wcfg.signChestProtection) {
            return;
        }
        if (player != null) {
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            event.filter(target -> {
                if (wcfg.isChestProtected(BukkitAdapter.adapt(target.getBlock().getLocation()), localPlayer)) {
                    this.sendMessage(event, player, ChatColor.DARK_RED + "This chest is protected.");
                    return false;
                }
                else {
                    return true;
                }
            }, true);
        }
        else {
            event.filter(target -> !wcfg.isChestProtected(BukkitAdapter.adapt(target.getBlock().getLocation())));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUseBlock(final UseBlockEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld()));
        if (!wcfg.signChestProtection) {
            return;
        }
        if (player != null) {
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            event.filter(target -> {
                if (wcfg.isChestProtected(BukkitAdapter.adapt(target.getBlock().getLocation()), localPlayer)) {
                    this.sendMessage(event, player, ChatColor.DARK_RED + "This chest is protected.");
                    return false;
                }
                else {
                    return true;
                }
            }, true);
        }
        else {
            event.filter(target -> !wcfg.isChestProtected(BukkitAdapter.adapt(target.getBlock().getLocation())));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onSignChange(final SignChangeEvent event) {
        final Player player = event.getPlayer();
        final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)AbstractListener.getWorldConfig(WorldGuardPlugin.inst().wrapPlayer(player));
        if (wcfg.signChestProtection) {
            if ("[Lock]".equalsIgnoreCase(event.getLine(0))) {
                if (wcfg.isChestProtectedPlacement(BukkitAdapter.adapt(event.getBlock().getLocation()), WorldGuardPlugin.inst().wrapPlayer(player))) {
                    player.sendMessage(ChatColor.DARK_RED + "You do not own the adjacent chest.");
                    event.getBlock().breakNaturally();
                    event.setCancelled(true);
                    return;
                }
                if (!Tag.STANDING_SIGNS.isTagged((Keyed)event.getBlock().getType())) {
                    player.sendMessage(ChatColor.RED + "\u0422\u0430\u0431\u043b\u0438\u0447\u043a\u0430 [Lock] \u0434\u043e\u043b\u0436\u043d\u0430 \u0441\u0442\u043e\u044f\u0442\u044c \u043d\u0430 \u0441\u0432\u043e\u0435\u0439 \u043d\u043e\u0436\u043a\u0435, \u0430 \u043d\u0435 \u0432\u0438\u0441\u0435\u0442\u044c.");
                    event.getBlock().breakNaturally();
                    event.setCancelled(true);
                    return;
                }
                if (!player.getName().equalsIgnoreCase(event.getLine(1))) {
                    player.sendMessage(ChatColor.RED + "\u0412 \u043f\u0435\u0440\u0432\u043e\u0439 \u0441\u0442\u0440\u043e\u043a\u0435 \u0434\u043b\u044f \u0432\u043b\u0430\u0434\u0435\u043b\u044c\u0446\u0430 \u0434\u043e\u043b\u0436\u043d\u043e \u0431\u044b\u0442\u044c \u0443\u043a\u0430\u0437\u0430\u043d\u043e \u0432\u0430\u0448\u0435 \u0438\u043c\u044f \u0431\u0435\u0437 \u043e\u0448\u0438\u0431\u043e\u043a.");
                    event.getBlock().breakNaturally();
                    event.setCancelled(true);
                    return;
                }
                final Material below = event.getBlock().getRelative(0, -1, 0).getType();
                if (below == Material.TNT || below == Material.SAND || below == Material.GRAVEL || Tag.STANDING_SIGNS.isTagged((Keyed)below)) {
                    player.sendMessage(ChatColor.RED + "That is not a safe block that you're putting this sign on.");
                    event.getBlock().breakNaturally();
                    event.setCancelled(true);
                    return;
                }
                event.setLine(0, "[Lock]");
                player.sendMessage(ChatColor.YELLOW + "\u0421\u0443\u043d\u0434\u0443\u043a \u0437\u0430\u0449\u0438\u0449\u0435\u043d!");
            }
        }
        else if (!wcfg.disableSignChestProtectionCheck && "[Lock]".equalsIgnoreCase(event.getLine(0))) {
            player.sendMessage(ChatColor.RED + "WorldGuard's sign chest protection is disabled.");
            event.getBlock().breakNaturally();
            event.setCancelled(true);
        }
    }
}
