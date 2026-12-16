// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.menu;

import org.bukkit.inventory.PlayerInventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.io.IOException;
import org.bukkit.event.inventory.InventoryCloseEvent;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.Inventory;
import fr.k0bus.creativemanager_libs.k0buscore.utils.InventoryUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;

public class MenuExtended extends Menu
{
    HashMap<Integer, MenuItems> playerMenuItemsHashMap;
    
    public MenuExtended(final int size, final String name, final JavaPlugin plugin) {
        super(size, name, plugin);
        this.playerMenuItemsHashMap = new HashMap<Integer, MenuItems>();
    }
    
    @Override
    public void init() {
    }
    
    public void setPlayerItem(final int slot, final MenuItems menuItems) {
        this.playerMenuItemsHashMap.put(slot, menuItems);
    }
    
    @Override
    public void onOpen(final InventoryOpenEvent e) {
        final Player p = (Player)e.getPlayer();
        final String inventoryString = InventoryUtils.toBase64((Inventory)p.getInventory());
        final NamespacedKey key = new NamespacedKey((Plugin)this.getPlugin(), "gui-inventory");
        p.getPersistentDataContainer().set(key, PersistentDataType.STRING, (Object)inventoryString);
        final ItemStack[] armorContent = p.getInventory().getArmorContents();
        p.getInventory().setContents(new ItemStack[36]);
        p.saveData();
        for (final Map.Entry<Integer, MenuItems> entry : this.playerMenuItemsHashMap.entrySet()) {
            p.getInventory().setItem((int)entry.getKey(), (ItemStack)entry.getValue());
        }
        super.onOpen(e);
    }
    
    @Override
    public void onClose(final InventoryCloseEvent e) {
        final Player p = (Player)e.getPlayer();
        try {
            this.getPlugin().getLogger().info("TEST");
            final NamespacedKey key = new NamespacedKey((Plugin)this.getPlugin(), "gui-inventory");
            p.getInventory().setContents(InventoryUtils.itemStackArrayFromBase64((String)p.getPersistentDataContainer().get(key, PersistentDataType.STRING)));
            p.getPersistentDataContainer().remove(key);
            p.saveData();
        }
        catch (final IOException ex) {
            throw new RuntimeException(ex);
        }
        super.onClose(e);
    }
    
    @Override
    public void onClick(final InventoryClickEvent e) {
        if (e.getClickedInventory() instanceof PlayerInventory) {
            if (this.playerMenuItemsHashMap.containsKey(e.getSlot())) {
                final MenuItems menuItems = this.playerMenuItemsHashMap.get(e.getSlot());
                if (menuItems != null) {
                    menuItems.onClick(e);
                }
            }
        }
        else {
            super.onClick(e);
        }
    }
}
