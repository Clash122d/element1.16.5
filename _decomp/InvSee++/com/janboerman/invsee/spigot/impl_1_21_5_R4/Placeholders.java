// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_5_R4;

import org.bukkit.inventory.meta.ItemMeta;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.block.BlockState;
import java.util.List;
import org.bukkit.block.banner.Pattern;
import org.bukkit.block.banner.PatternType;
import org.bukkit.DyeColor;
import org.bukkit.block.Banner;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.ItemStack;

public class Placeholders
{
    private static final ItemStack GLASS_INACCESSIBLE;
    private static final ItemStack GLASS_ARMOUR_HELMET;
    private static final ItemStack GLASS_ARMOUR_CHESTPLATE;
    private static final ItemStack GLASS_ARMOUR_LEGGINGS;
    private static final ItemStack GLASS_ARMOUR_BOOTS;
    private static final ItemStack GLASS_OFFHAND;
    private static final ItemStack GLASS_CURSOR;
    private static final ItemStack GLASS_CRAFTING;
    private static final ItemStack GLASS_ANVIL;
    private static final ItemStack GLASS_MERCHANT;
    private static final ItemStack GLASS_CARTOGRAPHY;
    private static final ItemStack GLASS_ENCHANTING_ITEM;
    private static final ItemStack GLASS_ENCHANTING_FUEL;
    private static final ItemStack GLASS_GRINDSTONE;
    private static final ItemStack GLASS_LOOM;
    private static final ItemStack GLASS_SMITHING_BASE;
    private static final ItemStack GLASS_SMITHING_TEMPLATE;
    private static final ItemStack GLASS_SMITHING_ADDITION;
    private static final ItemStack GLASS_STONECUTTER;
    private static final ItemStack GLASS_GENERIC;
    private static final ItemStack ICON_INACCESSIBLE;
    private static final ItemStack ICON_ARMOUR_HELMET;
    private static final ItemStack ICON_ARMOUR_CHESTPLATE;
    private static final ItemStack ICON_ARMOUR_LEGGINGS;
    private static final ItemStack ICON_ARMOUR_BOOTS;
    private static final ItemStack ICON_OFFHAND;
    private static final ItemStack ICON_CURSOR;
    private static final ItemStack ICON_CRAFTING;
    private static final ItemStack ICON_ANVIL;
    private static final ItemStack ICON_MERCHANT;
    private static final ItemStack ICON_CARTOGRAPHY;
    private static final ItemStack ICON_ENCHANTING_ITEM;
    private static final ItemStack ICON_ENCHANTING_FUEL;
    private static final ItemStack ICON_GRINDSTONE;
    private static final ItemStack ICON_LOOM;
    private static final ItemStack ICON_SMITHING_BASE;
    private static final ItemStack ICON_SMITHING_TEMPLATE;
    private static final ItemStack ICON_SMITHING_ADDITION;
    private static final ItemStack ICON_STONECUTTER;
    private static final ItemStack ICON_GENERIC;
    static final PlaceholderPalette PALETTE_GLASS;
    static final PlaceholderPalette PALETTE_ICONS;
    
    private Placeholders() {
    }
    
    static {
        GLASS_INACCESSIBLE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.BLACK_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.INACCESSIBLE));
        GLASS_ARMOUR_HELMET = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HELMET));
        GLASS_ARMOUR_CHESTPLATE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CHESTPLATE));
        GLASS_ARMOUR_LEGGINGS = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.LEGGINGS));
        GLASS_ARMOUR_BOOTS = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.BOOTS));
        GLASS_OFFHAND = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.YELLOW_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.OFFHAND));
        GLASS_CURSOR = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.WHITE_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CURSOR));
        GLASS_CRAFTING = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.ORANGE_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CRAFTING));
        GLASS_ANVIL = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.GRAY_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ANVIL));
        GLASS_MERCHANT = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.LIME_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.MERCHANT));
        GLASS_CARTOGRAPHY = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.BROWN_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CARTOGRAPHY));
        GLASS_ENCHANTING_ITEM = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.BLUE_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ENCHANTING_ITEM));
        GLASS_ENCHANTING_FUEL = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.BLUE_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ENCHANTING_FUEL));
        GLASS_GRINDSTONE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.MAGENTA_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.GRINDSTONE));
        GLASS_LOOM = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.PINK_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.LOOM));
        GLASS_SMITHING_BASE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.GRAY_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.SMITHING_BASE));
        GLASS_SMITHING_TEMPLATE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.GRAY_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.SMITHING_TEMPLATE));
        GLASS_SMITHING_ADDITION = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.GRAY_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.SMITHING_ADDITION));
        GLASS_STONECUTTER = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.LIGHT_GRAY_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.STONECUTTER));
        GLASS_GENERIC = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CYAN_STAINED_GLASS_PANE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.GENERIC));
        ICON_INACCESSIBLE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.BARRIER, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.INACCESSIBLE));
        ICON_ARMOUR_HELMET = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHAINMAIL_HELMET, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.and(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HELMET), com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HIDE_ATTRIBUTES));
        ICON_ARMOUR_CHESTPLATE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHAINMAIL_CHESTPLATE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.and(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CHESTPLATE), com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HIDE_ATTRIBUTES));
        ICON_ARMOUR_LEGGINGS = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHAINMAIL_LEGGINGS, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.and(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.LEGGINGS), com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HIDE_ATTRIBUTES));
        ICON_ARMOUR_BOOTS = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHAINMAIL_BOOTS, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.and(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.BOOTS), com.janboerman.invsee.spigot.internal.placeholder.Placeholders.HIDE_ATTRIBUTES));
        ICON_OFFHAND = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.SHIELD, meta -> {
            meta.setDisplayName(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.OFFHAND);
            final Banner banner = (Banner)meta.getBlockState();
            banner.setBaseColor(DyeColor.WHITE);
            banner.setPatterns((List)List.of(new Pattern(DyeColor.RED, PatternType.STRIPE_TOP), new Pattern(DyeColor.BLUE, PatternType.STRIPE_BOTTOM)));
            meta.setBlockState((BlockState)banner);
            meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_DYE });
            return;
        });
        ICON_CURSOR = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STRUCTURE_VOID, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CURSOR));
        ICON_CRAFTING = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CRAFTING_TABLE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CRAFTING));
        ICON_ANVIL = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.ANVIL, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ANVIL));
        ICON_MERCHANT = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.EMERALD, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.MERCHANT));
        ICON_CARTOGRAPHY = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CARTOGRAPHY_TABLE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.CARTOGRAPHY));
        ICON_ENCHANTING_ITEM = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.ENCHANTING_TABLE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ENCHANTING_ITEM));
        ICON_ENCHANTING_FUEL = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.LAPIS_LAZULI, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.ENCHANTING_FUEL));
        ICON_GRINDSTONE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.GRINDSTONE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.GRINDSTONE));
        ICON_LOOM = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.LOOM, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.LOOM));
        ICON_SMITHING_BASE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.SMITHING_TABLE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.SMITHING_BASE));
        ICON_SMITHING_TEMPLATE = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.NETHERITE_UPGRADE_SMITHING_TEMPLATE, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.SMITHING_TEMPLATE));
        ICON_SMITHING_ADDITION = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.NETHERITE_INGOT, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.SMITHING_ADDITION));
        ICON_STONECUTTER = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.STONECUTTER, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.STONECUTTER));
        ICON_GENERIC = com.janboerman.invsee.spigot.internal.placeholder.Placeholders.makeStack(Material.CHEST, com.janboerman.invsee.spigot.internal.placeholder.Placeholders.name(com.janboerman.invsee.spigot.internal.placeholder.Placeholders.GENERIC));
        PALETTE_GLASS = new PlaceholderPalette("glass panes", Placeholders.GLASS_INACCESSIBLE, Placeholders.GLASS_ARMOUR_HELMET, Placeholders.GLASS_ARMOUR_CHESTPLATE, Placeholders.GLASS_ARMOUR_LEGGINGS, Placeholders.GLASS_ARMOUR_BOOTS, Placeholders.GLASS_OFFHAND, Placeholders.GLASS_CURSOR, Placeholders.GLASS_CRAFTING, Placeholders.GLASS_ANVIL, Placeholders.GLASS_MERCHANT, Placeholders.GLASS_CARTOGRAPHY, Placeholders.GLASS_ENCHANTING_ITEM, Placeholders.GLASS_ENCHANTING_FUEL, Placeholders.GLASS_GRINDSTONE, Placeholders.GLASS_LOOM, Placeholders.GLASS_SMITHING_BASE, Placeholders.GLASS_SMITHING_TEMPLATE, Placeholders.GLASS_SMITHING_ADDITION, Placeholders.GLASS_STONECUTTER, Placeholders.GLASS_GENERIC);
        PALETTE_ICONS = new PlaceholderPalette("icons", Placeholders.ICON_INACCESSIBLE, Placeholders.ICON_ARMOUR_HELMET, Placeholders.ICON_ARMOUR_CHESTPLATE, Placeholders.ICON_ARMOUR_LEGGINGS, Placeholders.ICON_ARMOUR_BOOTS, Placeholders.ICON_OFFHAND, Placeholders.ICON_CURSOR, Placeholders.ICON_CRAFTING, Placeholders.ICON_ANVIL, Placeholders.ICON_MERCHANT, Placeholders.ICON_CARTOGRAPHY, Placeholders.ICON_ENCHANTING_ITEM, Placeholders.ICON_ENCHANTING_FUEL, Placeholders.ICON_GRINDSTONE, Placeholders.ICON_LOOM, Placeholders.ICON_SMITHING_BASE, Placeholders.ICON_SMITHING_TEMPLATE, Placeholders.ICON_SMITHING_ADDITION, Placeholders.ICON_STONECUTTER, Placeholders.ICON_GENERIC);
    }
}
