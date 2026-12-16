// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import org.bukkit.Material;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Util;
import org.bukkit.inventory.ItemStack;

public abstract class ConfigItem
{
    protected ItemStack item;
    protected DurabilityMode durabilityMode;
    
    public ConfigItem(final ItemStack item, final DurabilityMode durabilityMode) {
        this.item = null;
        this.durabilityMode = DurabilityMode.NotUsed;
        this.item = item;
        this.durabilityMode = durabilityMode;
    }
    
    public ConfigItem(final String data) {
        this.item = null;
        this.durabilityMode = DurabilityMode.NotUsed;
        if (data.startsWith(".")) {
            this.load(data.replace(". ", ""));
            return;
        }
        final String[] splitData = data.split("\\s+", 2);
        if (splitData.length == 0) {
            return;
        }
        if (Util.isInt(splitData[0])) {
            MyPetApi.getLogger().warning("Number IDs are not supported anymore! You need to use 1.13 item IDs from now on. Please check your configs.");
            return;
        }
        final ItemDatabase itemDatabase = MyPetApi.getServiceManager().getService((Class<? extends ItemDatabase>)ItemDatabase.class).get();
        final MaterialHolder material = itemDatabase.getByID(splitData[0]);
        if (material == null) {
            MyPetApi.getLogger().warning(splitData[0] + " is not a valid 1.13 item ID! Please check your configs.");
            return;
        }
        this.load(material, (splitData.length == 2) ? splitData[1] : null);
    }
    
    public static ConfigItem createConfigItem(final String data) {
        if (data.equalsIgnoreCase("none")) {
            return null;
        }
        return MyPetApi.getCompatUtil().getCompatInstance((Class<? extends ConfigItem>)ConfigItem.class, "util", "ConfigItem", new Object[] { data });
    }
    
    public static ConfigItem createConfigItem(final ItemStack item, final DurabilityMode durabilityMode) {
        return MyPetApi.getCompatUtil().getCompatInstance((Class<? extends ConfigItem>)ConfigItem.class, "util", "ConfigItem", new Object[] { item, durabilityMode });
    }
    
    public boolean compare(final ItemStack compareItem) {
        if (this.item == null || this.item.getType() == Material.AIR) {
            return compareItem == null || compareItem.getType() == Material.AIR;
        }
        if (compareItem == null) {
            return false;
        }
        if (this.item.getType() != compareItem.getType()) {
            return false;
        }
        switch (this.durabilityMode.ordinal()) {
            case 1: {
                if (compareItem.getDurability() <= this.item.getDurability()) {
                    return false;
                }
                break;
            }
            case 0: {
                if (compareItem.getDurability() >= this.item.getDurability()) {
                    return false;
                }
                break;
            }
            case 3: {
                if (compareItem.getDurability() != this.item.getDurability()) {
                    return false;
                }
                break;
            }
        }
        return true;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public DurabilityMode getDurabilityMode() {
        return this.durabilityMode;
    }
    
    @Override
    public String toString() {
        return "ConfigItem{mode: " + this.durabilityMode.name() + ", item: " + this.item + "}";
    }
    
    public abstract boolean compare(final Object p0);
    
    public void load(final String data) {
        MyPetApi.getLogger().warning("You are trying to use 1.20.5+ item-NBT! You need to use 1.13 item IDs and NBT for this version.");
    }
    
    public abstract void load(final MaterialHolder p0, final String p1);
    
    public enum DurabilityMode
    {
        Smaller, 
        Bigger, 
        NotUsed, 
        Equal;
    }
}
