// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.properties;

import org.bukkit.inventory.meta.ItemMeta;
import java.util.Iterator;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import me.jet315.antiafkpro.reflection.MinecraftVersion;
import me.jet315.antiafkpro.reflection.ReflectionUtils;
import org.bukkit.Material;
import me.jet315.antiafkpro.utils.Utils;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import me.jet315.antiafkpro.gui.GUIItem;
import java.util.ArrayList;

public class GUIProperties extends DataFile
{
    private int inventorySlots;
    private String inventoryName;
    private ArrayList<GUIItem> inventoryItems;
    
    public GUIProperties(final String s, final JetsAntiAFKPro jetsAntiAFKPro) {
        super(s, jetsAntiAFKPro);
        this.inventorySlots = 9;
        this.inventoryName = "Play Time Menu";
        this.inventoryItems = new ArrayList<GUIItem>();
    }
    
    @Override
    public void enable() {
        this.loadProperties();
    }
    
    public void disable() {
    }
    
    private void loadProperties() {
        this.inventoryName = Utils.translateColorCodes(super.getConfig().getString("playtime_gui.gui_name"));
        this.inventorySlots = super.getConfig().getInt("playtime_gui.slots");
        for (final String str : super.getConfig().getConfigurationSection("playtime_gui.items").getKeys(false)) {
            try {
                final String string = "playtime_gui.items." + str;
                final Material value = Material.valueOf(super.getConfig().getString(string + ".type"));
                if (value != null) {
                    ItemStack itemStack;
                    if (ReflectionUtils.mcVersion == MinecraftVersion.MC1_13 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_14 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_15 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_16 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_17 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_18 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_19 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_20 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_21) {
                        itemStack = new ItemStack(value, 1);
                    }
                    else {
                        itemStack = new ItemStack(value, 1, (short)super.getConfig().getInt(string + ".data"));
                    }
                    final String translateColorCodes = Utils.translateColorCodes(super.getConfig().getString(string + ".name"));
                    final int int1 = super.getConfig().getInt(string + ".slot");
                    final List stringList = super.getConfig().getStringList(string + ".lore");
                    final ArrayList lore = new ArrayList();
                    if (stringList != null && stringList.size() > 0) {
                        final Iterator iterator2 = stringList.iterator();
                        while (iterator2.hasNext()) {
                            lore.add(Utils.translateColorCodes((String)iterator2.next()));
                        }
                    }
                    final ItemMeta itemMeta = itemStack.getItemMeta();
                    itemMeta.setDisplayName(translateColorCodes);
                    itemMeta.setLore((List)lore);
                    itemStack.setItemMeta(itemMeta);
                    this.inventoryItems.add(new GUIItem(itemStack, super.getConfig().getString(string + ".command_to_perform"), int1));
                }
                else {
                    Bukkit.getLogger().log(Level.INFO, "An error has occured while loading an item:");
                    Bukkit.getLogger().log(Level.INFO, "File: timeplayedgui.yml, (the material type is invalid for the item " + str + ")");
                }
            }
            catch (final Exception obj) {
                Bukkit.getLogger().log(Level.INFO, "An error has occured while loading an item:");
                Bukkit.getLogger().log(Level.INFO, "File: timeplayedgui.yml, on item: " + str);
                Bukkit.getLogger().log(Level.INFO, "Details about the error: " + obj);
            }
        }
    }
    
    public int getInventorySlots() {
        return this.inventorySlots;
    }
    
    public String getInventoryName() {
        return this.inventoryName;
    }
    
    public ArrayList<GUIItem> getInventoryItems() {
        return this.inventoryItems;
    }
}
