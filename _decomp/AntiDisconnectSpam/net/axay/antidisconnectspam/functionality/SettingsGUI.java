// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.functionality;

import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.plugin.Plugin;
import net.axay.antidisconnectspam.main.Manager;
import org.bukkit.DyeColor;
import java.util.ArrayList;
import org.bukkit.enchantments.Enchantment;
import net.axay.antidisconnectspam.utils.ItemBuilder;
import net.axay.antidisconnectspam.utils.UniversalVersionManager;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryType;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.Listener;

public class SettingsGUI implements Listener
{
    private Inventory settingsInv;
    private ItemStack activated;
    private ItemStack deactivated;
    private ItemStack neutralAction;
    private HashMap<Integer, SettingCallback> settingCallbacks;
    private HashMap<Integer, SettingType> settingTypes;
    
    public SettingsGUI(final String name, final InventoryType inventoryType) {
        this(name, inventoryType, 0);
    }
    
    public SettingsGUI(final String name, final int size) {
        this(name, null, size);
    }
    
    private SettingsGUI(final String name, final InventoryType inventoryType, final int size) {
        if (inventoryType != null) {
            this.settingsInv = Bukkit.getServer().createInventory((InventoryHolder)null, inventoryType, name);
        }
        else {
            this.settingsInv = Bukkit.getServer().createInventory((InventoryHolder)null, size, name);
        }
        final Material woolMaterial = UniversalVersionManager.getWoolMaterial();
        UniversalVersionManager.applyWoolColor(this.activated = ItemBuilder.buildItem(woolMaterial, 1, "§aACTIVE", null, null), DyeColor.GREEN);
        UniversalVersionManager.applyWoolColor(this.deactivated = ItemBuilder.buildItem(woolMaterial, 1, "§cINACTIVE", null, null), DyeColor.RED);
        UniversalVersionManager.applyWoolColor(this.neutralAction = ItemBuilder.buildItem(woolMaterial, 1, "§fSETTING", null, null), DyeColor.WHITE);
        this.settingCallbacks = new HashMap<Integer, SettingCallback>();
        this.settingTypes = new HashMap<Integer, SettingType>();
        Manager.getPlugin().getPluginManager().registerEvents((Listener)this, (Plugin)Manager.getPlugin());
    }
    
    public void setSetting(final int location, final SettingType settingType, final String name, final ArrayList<String> settingLore, final SettingCallback clickCallback) {
        ItemStack itemStack = null;
        switch (settingType) {
            case BOOLEAN_ACTIVE: {
                itemStack = this.activated.clone();
                break;
            }
            case BOOLEAN_INACTIVE: {
                itemStack = this.deactivated.clone();
                break;
            }
            default: {
                itemStack = this.neutralAction.clone();
                break;
            }
        }
        final ItemMeta itemMeta = itemStack.getItemMeta();
        settingLore.add(0, "§d\u25b6 §7" + name);
        itemMeta.setLore((List)settingLore);
        itemStack.setItemMeta(itemMeta);
        this.settingsInv.setItem(location, itemStack);
        this.settingTypes.put(location, settingType);
        this.settingCallbacks.put(location, clickCallback);
    }
    
    public void toggleSetting(final int location, final SettingType toggleTo) {
        this.settingTypes.put(location, toggleTo);
        final ItemStack toggleItem = this.settingsInv.getItem(location);
        final ItemMeta toggleMeta = toggleItem.getItemMeta();
        if (toggleTo.equals(SettingType.BOOLEAN_ACTIVE)) {
            UniversalVersionManager.applyWoolColor(toggleItem, DyeColor.GREEN);
            toggleMeta.setDisplayName(this.activated.getItemMeta().getDisplayName());
        }
        else {
            UniversalVersionManager.applyWoolColor(toggleItem, DyeColor.RED);
            toggleMeta.setDisplayName(this.deactivated.getItemMeta().getDisplayName());
        }
        toggleItem.setItemMeta(toggleMeta);
    }
    
    public void removeSetting(final int location) {
        this.settingsInv.setItem(location, (ItemStack)null);
        this.settingCallbacks.remove(location);
        this.settingTypes.remove(location);
    }
    
    public void open(final Player p) {
        p.openInventory(this.settingsInv);
    }
    
    @EventHandler
    public void onInventoryClick(final InventoryClickEvent e) {
        if (e.getInventory().equals(this.settingsInv)) {
            e.setCancelled(true);
            final SettingType settingType = this.settingTypes.get(e.getSlot());
            final SettingCallback settingCallback = this.settingCallbacks.get(e.getSlot());
            final Player p = (Player)e.getWhoClicked();
            if (settingCallback != null) {
                if (settingType != null) {
                    switch (settingType) {
                        case BOOLEAN_ACTIVE: {
                            if (settingCallback.runToggle(p, false)) {
                                this.toggleSetting(e.getSlot(), SettingType.BOOLEAN_INACTIVE);
                                break;
                            }
                            break;
                        }
                        case BOOLEAN_INACTIVE: {
                            if (settingCallback.runToggle(p, true)) {
                                this.toggleSetting(e.getSlot(), SettingType.BOOLEAN_ACTIVE);
                                break;
                            }
                            break;
                        }
                        default: {
                            settingCallback.run(p);
                            break;
                        }
                    }
                }
                else {
                    settingCallback.run(p);
                }
                try {
                    p.playSound(p.getLocation(), UniversalVersionManager.getBasicNoteblockSound(), 1.0f, 1.0f);
                }
                catch (final Exception ex) {}
            }
        }
    }
    
    public Inventory getSettingsInv() {
        return this.settingsInv;
    }
    
    public enum SettingType
    {
        BOOLEAN_ACTIVE, 
        BOOLEAN_INACTIVE, 
        NEUTRAL;
    }
    
    public interface SettingCallback
    {
        default void run(final Player p) {
        }
        
        default boolean runToggle(final Player p, final boolean newstate) {
            return false;
        }
    }
}
