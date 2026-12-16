// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_8_R3;

import org.bukkit.inventory.meta.ItemMeta;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class Placeholders
{
    private static final byte WHITE = 0;
    private static final byte ORANGE = 1;
    private static final byte MAGENTA = 2;
    private static final byte LIGHT_BLUE = 3;
    private static final byte YELLOW = 4;
    private static final byte LIME = 5;
    private static final byte PINK = 6;
    private static final byte GRAY = 7;
    private static final byte LIGHT_GRAY = 8;
    private static final byte CYAN = 9;
    private static final byte PURPLE = 10;
    private static final byte BLUE = 11;
    private static final byte BROWN = 12;
    private static final byte GREEN = 13;
    private static final byte RED = 14;
    private static final byte BLACK = 15;
    private static final byte LAPIS_LAZULI = 4;
    private static final ItemStack GLASS_INACCESSIBLE;
    private static final ItemStack GLASS_ARMOUR_HELMET;
    private static final ItemStack GLASS_ARMOUR_CHESTPLATE;
    private static final ItemStack GLASS_ARMOUR_LEGGINGS;
    private static final ItemStack GLASS_ARMOUR_BOOTS;
    private static final ItemStack GLASS_CURSOR;
    private static final ItemStack GLASS_CRAFTING;
    private static final ItemStack GLASS_ANVIL;
    private static final ItemStack GLASS_MERCHANT;
    private static final ItemStack GLASS_ENCHANTING_ITEM;
    private static final ItemStack GLASS_ENCHANTING_FUEL;
    private static final ItemStack GLASS_GENERIC;
    private static final ItemStack ICON_INACCESSIBLE;
    private static final ItemStack ICON_ARMOUR_HELMET;
    private static final ItemStack ICON_ARMOUR_CHESTPLATE;
    private static final ItemStack ICON_ARMOUR_LEGGINGS;
    private static final ItemStack ICON_ARMOUR_BOOTS;
    private static final ItemStack ICON_CURSOR;
    private static final ItemStack ICON_CRAFTING;
    private static final ItemStack ICON_ANVIL;
    private static final ItemStack ICON_MERCHANT;
    private static final ItemStack ICON_ENCHANTING_ITEM;
    private static final ItemStack ICON_ENCHANTING_FUEL;
    private static final ItemStack ICON_GENERIC;
    static final PlaceholderPalette PALETTE_GLASS;
    static final PlaceholderPalette PALETTE_ICONS;
    
    private Placeholders() {
    }
    
    static {
        GLASS_INACCESSIBLE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)15, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.INACCESSIBLE));
        GLASS_ARMOUR_HELMET = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)3, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HELMET));
        GLASS_ARMOUR_CHESTPLATE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)3, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CHESTPLATE));
        GLASS_ARMOUR_LEGGINGS = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)3, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.LEGGINGS));
        GLASS_ARMOUR_BOOTS = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)3, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.BOOTS));
        GLASS_CURSOR = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)0, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CURSOR));
        GLASS_CRAFTING = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)1, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CRAFTING));
        GLASS_ANVIL = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)7, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ANVIL));
        GLASS_MERCHANT = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)5, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.MERCHANT));
        GLASS_ENCHANTING_ITEM = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)11, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ENCHANTING_ITEM));
        GLASS_ENCHANTING_FUEL = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)11, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ENCHANTING_FUEL));
        GLASS_GENERIC = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STAINED_GLASS_PANE, (byte)9, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.GENERIC));
        ICON_INACCESSIBLE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.BARRIER, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.INACCESSIBLE));
        ICON_ARMOUR_HELMET = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHAINMAIL_HELMET, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.and(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HELMET), com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HIDE_ATTRIBUTES));
        ICON_ARMOUR_CHESTPLATE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHAINMAIL_CHESTPLATE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.and(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CHESTPLATE), com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HIDE_ATTRIBUTES));
        ICON_ARMOUR_LEGGINGS = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHAINMAIL_LEGGINGS, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.and(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.LEGGINGS), com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HIDE_ATTRIBUTES));
        ICON_ARMOUR_BOOTS = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHAINMAIL_BOOTS, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.and(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.BOOTS), com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HIDE_ATTRIBUTES));
        ICON_CURSOR = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.TORCH, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CURSOR));
        ICON_CRAFTING = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.WORKBENCH, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CRAFTING));
        ICON_ANVIL = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.ANVIL, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ANVIL));
        ICON_MERCHANT = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.EMERALD, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.MERCHANT));
        ICON_ENCHANTING_ITEM = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.ENCHANTMENT_TABLE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ENCHANTING_ITEM));
        ICON_ENCHANTING_FUEL = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.INK_SACK, (byte)4, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ENCHANTING_ITEM));
        ICON_GENERIC = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHEST, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.GENERIC));
        PALETTE_GLASS = new PlaceholderPalette("glass panes", Placeholders.GLASS_INACCESSIBLE, Placeholders.GLASS_ARMOUR_HELMET, Placeholders.GLASS_ARMOUR_CHESTPLATE, Placeholders.GLASS_ARMOUR_LEGGINGS, Placeholders.GLASS_ARMOUR_BOOTS, null, Placeholders.GLASS_CURSOR, Placeholders.GLASS_CRAFTING, Placeholders.GLASS_ANVIL, Placeholders.GLASS_MERCHANT, null, Placeholders.GLASS_ENCHANTING_ITEM, Placeholders.GLASS_ENCHANTING_FUEL, null, null, null, null, null, null, Placeholders.GLASS_GENERIC);
        PALETTE_ICONS = new PlaceholderPalette("icons", Placeholders.ICON_INACCESSIBLE, Placeholders.ICON_ARMOUR_HELMET, Placeholders.ICON_ARMOUR_CHESTPLATE, Placeholders.ICON_ARMOUR_LEGGINGS, Placeholders.ICON_ARMOUR_BOOTS, null, Placeholders.ICON_CURSOR, Placeholders.ICON_CRAFTING, Placeholders.ICON_ANVIL, Placeholders.ICON_MERCHANT, null, Placeholders.ICON_ENCHANTING_ITEM, Placeholders.ICON_ENCHANTING_FUEL, null, null, null, null, null, null, Placeholders.ICON_GENERIC);
    }
}
