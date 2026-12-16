// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import fr.k0bus.creativemanager.settings.Protections;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.Listener;

public class InventoryOpen implements Listener
{
    @EventHandler
    public void onInventoryOpen(final InventoryOpenEvent e) {
        if (e.isCancelled()) {
            return;
        }
        if (e.getPlayer() instanceof Player) {
            final Player p = (Player)e.getPlayer();
            if (p.getGameMode().equals((Object)GameMode.CREATIVE) && CreativeManager.getSettings().getProtection(Protections.CONTAINER) && this.isProtectedChest(e.getInventory()) && !p.hasPermission("creativemanager.bypass.container")) {
                if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                    K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.container"));
                }
                e.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onGuiOpen(final InventoryOpenEvent e) {
        if (e.isCancelled()) {
            return;
        }
        if (e.getPlayer() instanceof Player) {
            final Player p = (Player)e.getPlayer();
            if (p.getGameMode().equals((Object)GameMode.CREATIVE) && CreativeManager.getSettings().getProtection(Protections.GUI) && !p.hasPermission("creativemanager.bypass.container")) {
                if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                    K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.gui"));
                }
                e.setCancelled(true);
            }
        }
    }
    
    public boolean isProtectedChest(final Inventory inventory) {
        return inventory.getType().equals((Object)InventoryType.ENDER_CHEST) || (this.getProtectedType().contains(inventory.getType()) && inventory.getHolder() != null && inventory.getHolder().getClass().toString().contains("org.bukkit"));
    }
    
    public List<InventoryType> getProtectedType() {
        final List<InventoryType> typeList = new ArrayList<InventoryType>();
        try {
            typeList.add(InventoryType.CHEST);
        }
        catch (final NoSuchFieldError noSuchFieldError) {}
        try {
            typeList.add(InventoryType.FURNACE);
        }
        catch (final NoSuchFieldError noSuchFieldError2) {}
        try {
            typeList.add(InventoryType.BLAST_FURNACE);
        }
        catch (final NoSuchFieldError noSuchFieldError3) {}
        try {
            typeList.add(InventoryType.SMOKER);
        }
        catch (final NoSuchFieldError noSuchFieldError4) {}
        try {
            typeList.add(InventoryType.BARREL);
        }
        catch (final NoSuchFieldError noSuchFieldError5) {}
        try {
            typeList.add(InventoryType.BEACON);
        }
        catch (final NoSuchFieldError noSuchFieldError6) {}
        try {
            typeList.add(InventoryType.BREWING);
        }
        catch (final NoSuchFieldError noSuchFieldError7) {}
        try {
            typeList.add(InventoryType.DISPENSER);
        }
        catch (final NoSuchFieldError noSuchFieldError8) {}
        try {
            typeList.add(InventoryType.DROPPER);
        }
        catch (final NoSuchFieldError noSuchFieldError9) {}
        try {
            typeList.add(InventoryType.HOPPER);
        }
        catch (final NoSuchFieldError noSuchFieldError10) {}
        try {
            typeList.add(InventoryType.SHULKER_BOX);
        }
        catch (final NoSuchFieldError noSuchFieldError11) {}
        try {
            typeList.add(InventoryType.LECTERN);
        }
        catch (final NoSuchFieldError noSuchFieldError12) {}
        return typeList;
    }
}
