// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.HashMap;

public class ItemTypes
{
    static final HashMap<Material, ItemType> mappedTypes;
    static final HashMap<Material, Instruments> mappedInstruments;
    
    public static ItemType getItemType(final ItemStack item) {
        return (item == null) ? ItemType.NONE : getItemType(item.getType());
    }
    
    public static Instruments getToolType(final ItemStack item) {
        return (item == null) ? Instruments.NONE : getToolType(item.getType());
    }
    
    public static ItemType getItemType(final Material itemType) {
        return (itemType == null) ? ItemType.NONE : ItemTypes.mappedTypes.getOrDefault(itemType, ItemType.NONE);
    }
    
    public static Instruments getToolType(final Material itemType) {
        return (itemType == null) ? Instruments.NONE : ItemTypes.mappedInstruments.getOrDefault(itemType, Instruments.NONE);
    }
    
    public static boolean isSword(final ItemStack item) {
        return item != null && Instruments.SWORD.contains(item.getType());
    }
    
    public static boolean isAxe(final ItemStack item) {
        return item != null && Instruments.AXE.contains(item.getType());
    }
    
    public static boolean isHoe(final ItemStack item) {
        return item != null && Instruments.HOE.contains(item.getType());
    }
    
    public static boolean isShovel(final ItemStack item) {
        return item != null && Instruments.SHOVEL.contains(item.getType());
    }
    
    public static boolean isPickaxe(final ItemStack item) {
        return item != null && Instruments.PICKAXE.contains(item.getType());
    }
    
    public static boolean isTool(final ItemStack item) {
        return item != null && ItemTypes.mappedInstruments.containsKey(item.getType());
    }
    
    public static boolean isTrident(final ItemStack item) {
        return item != null && item.getType() == Material.TRIDENT;
    }
    
    public static boolean isUsable(final ItemStack item) {
        return item != null && isUsable(item.getType());
    }
    
    public static boolean isUsable(final Material material) {
        switch (material) {
            case POTION:
            case LINGERING_POTION:
            case SPLASH_POTION:
            case WRITABLE_BOOK:
            case WRITTEN_BOOK:
            case ENDER_EYE:
            case ENDER_PEARL:
            case BOW:
            case CROSSBOW: {
                return true;
            }
            default: {
                return material.isEdible();
            }
        }
    }
    
    static {
        mappedTypes = new HashMap<Material, ItemType>();
        mappedInstruments = new HashMap<Material, Instruments>();
    }
    
    public enum Instruments
    {
        NONE(false), 
        SWORD(true), 
        HOE(true), 
        PICKAXE(true), 
        SHOVEL(true), 
        AXE(true);
        
        final Set<Material> values;
        
        private Instruments(final boolean shouldTryToFoundItems) {
            this.values = new HashSet<Material>();
            if (!shouldTryToFoundItems) {
                return;
            }
            Arrays.stream(Material.values()).filter(x -> x.name().endsWith("_" + this.name())).forEach(e -> {
                this.values.add(e);
                ItemTypes.mappedInstruments.put(e, this);
            });
        }
        
        public boolean contains(final Material type) {
            return this.values.contains(type);
        }
    }
    
    public enum ItemType
    {
        NONE(false), 
        WOODEN(true), 
        STONE(true), 
        LEATHER(true), 
        CHAINMAIL(true), 
        GOLDEN(true), 
        IRON(true), 
        DIAMOND(true), 
        NETHERITE(true);
        
        private ItemType(final boolean shouldTryToFoundItems) {
            if (!shouldTryToFoundItems) {
                return;
            }
            Arrays.stream(Material.values()).filter(x -> x.name().startsWith(this.name())).forEach(x -> ItemTypes.mappedTypes.put(x, this));
        }
    }
}
