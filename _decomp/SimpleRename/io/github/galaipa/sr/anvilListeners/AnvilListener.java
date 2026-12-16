// 
// Decompiled by Procyon v0.6.0
// 

package io.github.galaipa.sr.anvilListeners;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.EventHandler;
import io.github.galaipa.sr.Methods;
import org.bukkit.Material;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import io.github.galaipa.sr.SimpleRename;
import org.bukkit.event.Listener;

public class AnvilListener implements Listener
{
    private static char COLOR_CODE;
    SimpleRename plugin;
    
    public AnvilListener(final SimpleRename plugin) {
        this.plugin = plugin;
    }
    
    public static String recoverColorCodes(final String newName, final String oldName) {
        int iOld;
        int iNew;
        for (iOld = 1, iNew = 0; iOld < oldName.length() && iNew < newName.length() && oldName.charAt(iOld) == newName.charAt(iNew); ++iOld, ++iNew) {
            if (iOld + 1 != oldName.length() && oldName.charAt(iOld + 1) == AnvilListener.COLOR_CODE) {
                ++iOld;
            }
        }
        if (oldName.charAt(iOld - 1) == AnvilListener.COLOR_CODE) {
            --iOld;
        }
        final String name = oldName.substring(0, iOld) + newName.substring(iNew, newName.length());
        return name.replace(AnvilListener.COLOR_CODE, '&');
    }
    
    public String getDisplayName(final ItemStack item) {
        if (item != null && item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
            return item.getItemMeta().getDisplayName();
        }
        return "";
    }
    
    public boolean checkPreConditions(final Inventory inv, final HumanEntity p) {
        return inv instanceof AnvilInventory && this.isRealAnvil((AnvilInventory)inv) && p.hasPermission("sr.anvil");
    }
    
    @EventHandler
    public void anvilListener(final PrepareAnvilEvent event) {
        final AnvilInventory inv = event.getInventory();
        if (event.getViewers().isEmpty()) {
            return;
        }
        final HumanEntity p = event.getViewers().get(0);
        if (!this.checkPreConditions((Inventory)inv, p)) {
            return;
        }
        final String oldName = this.getDisplayName(inv.getItem(0));
        final ItemStack newItem = event.getResult();
        if (newItem == null) {
            return;
        }
        String newName = this.getDisplayName(newItem);
        if (!newItem.getType().equals((Object)Material.AIR) && !newName.equals(oldName)) {
            if (oldName.contains(String.valueOf(AnvilListener.COLOR_CODE))) {
                newName = recoverColorCodes(inv.getRenameText(), oldName);
            }
            Methods.setName(newItem, newName, this.plugin.isOverrideDefaultFormat());
            event.setResult(newItem);
        }
    }
    
    @EventHandler
    public void anvilListenerGetResult(final InventoryClickEvent event) {
        final Inventory inv = event.getInventory();
        final HumanEntity p = event.getWhoClicked();
        if (!this.checkPreConditions(inv, p)) {
            return;
        }
        if (inv.getType().equals((Object)InventoryType.ANVIL) && event.getSlotType() == InventoryType.SlotType.RESULT && event.getCurrentItem() != null && event.getCurrentItem().hasItemMeta() && inv.getItem(0) != null) {
            final ItemStack item = event.getCurrentItem();
            final String newName = this.getDisplayName(item);
            final String oldName = this.getDisplayName(inv.getItem(0));
            final String plainNewName = newName.replaceFirst(AnvilListener.COLOR_CODE + "r", "");
            if (!newName.equals(oldName) && !this.plugin.checkEverything((Player)p, plainNewName, null, 1, item)) {
                event.setCancelled(true);
                final Player pl = (Player)p;
                pl.closeInventory();
                pl.updateInventory();
            }
        }
    }
    
    public boolean isRealAnvil(final AnvilInventory anvilInventory) {
        return anvilInventory.getLocation().getBlockX() != 0 || anvilInventory.getLocation().getBlockY() != 0 || anvilInventory.getLocation().getBlockZ() != 0 || anvilInventory.getLocation().getBlock().getType() == Material.ANVIL;
    }
    
    static {
        AnvilListener.COLOR_CODE = '§';
    }
}
