// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.placeholder;

import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import org.bukkit.inventory.ItemStack;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;

public abstract class SimplePlaceholderPalette implements PlaceholderPalette
{
    private final String name;
    private final ItemStack inaccessible;
    private final ItemStack armourHelmet;
    private final ItemStack armourChestplate;
    private final ItemStack armourLeggings;
    private final ItemStack armourBoots;
    private final ItemStack offHand;
    private final ItemStack cursor;
    private final ItemStack crafting;
    private final ItemStack anvil;
    private final ItemStack merchant;
    private final ItemStack cartography;
    private final ItemStack enchantingItem;
    private final ItemStack enchantingFuel;
    private final ItemStack grindstone;
    private final ItemStack loom;
    private final ItemStack smithingBase;
    private final ItemStack smithingTemplate;
    private final ItemStack smithingAddition;
    private final ItemStack stonecutter;
    private final ItemStack generic;
    
    public SimplePlaceholderPalette(final String name, final ItemStack inaccessible, final ItemStack armourHelmet, final ItemStack armourChestplate, final ItemStack armourLeggings, final ItemStack armourBoots, final ItemStack offHand, final ItemStack cursor, final ItemStack crafting, final ItemStack anvil, final ItemStack merchant, final ItemStack cartography, final ItemStack enchantingItem, final ItemStack enchantingFuel, final ItemStack grindstone, final ItemStack loom, final ItemStack smithingBase, final ItemStack smithingTemplate, final ItemStack smithingAddition, final ItemStack stonecutter, final ItemStack generic) {
        this.name = name;
        this.inaccessible = inaccessible;
        this.armourHelmet = armourHelmet;
        this.armourChestplate = armourChestplate;
        this.armourLeggings = armourLeggings;
        this.armourBoots = armourBoots;
        this.offHand = offHand;
        this.cursor = cursor;
        this.crafting = crafting;
        this.anvil = anvil;
        this.merchant = merchant;
        this.cartography = cartography;
        this.enchantingItem = enchantingItem;
        this.enchantingFuel = enchantingFuel;
        this.grindstone = grindstone;
        this.loom = loom;
        this.smithingBase = smithingBase;
        this.smithingTemplate = smithingTemplate;
        this.smithingAddition = smithingAddition;
        this.stonecutter = stonecutter;
        this.generic = generic;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    @Override
    public ItemStack inaccessible() {
        return clone(this.inaccessible);
    }
    
    @Override
    public ItemStack armourHelmet() {
        return clone(this.armourHelmet);
    }
    
    @Override
    public ItemStack armourChestplate() {
        return clone(this.armourChestplate);
    }
    
    @Override
    public ItemStack armourLeggings() {
        return clone(this.armourLeggings);
    }
    
    @Override
    public ItemStack armourBoots() {
        return clone(this.armourBoots);
    }
    
    @Override
    public ItemStack offHand() {
        return clone(this.offHand);
    }
    
    @Override
    public ItemStack cursor() {
        return clone(this.cursor);
    }
    
    @Override
    public ItemStack crafting() {
        return clone(this.crafting);
    }
    
    @Override
    public ItemStack anvil() {
        return clone(this.anvil);
    }
    
    @Override
    public ItemStack merchant() {
        return clone(this.merchant);
    }
    
    @Override
    public ItemStack cartography() {
        return clone(this.cartography);
    }
    
    @Override
    public ItemStack enchantingItem() {
        return clone(this.enchantingItem);
    }
    
    @Override
    public ItemStack enchantingFuel() {
        return clone(this.enchantingFuel);
    }
    
    @Override
    public ItemStack grindstone() {
        return clone(this.grindstone);
    }
    
    @Override
    public ItemStack loom() {
        return clone(this.loom);
    }
    
    @Override
    public ItemStack smithingBase() {
        return clone(this.smithingBase);
    }
    
    @Override
    public ItemStack smithingTemplate() {
        return clone(this.smithingTemplate);
    }
    
    @Override
    public ItemStack smithingAddition() {
        return clone(this.smithingAddition);
    }
    
    @Override
    public ItemStack stonecutter() {
        return clone(this.stonecutter);
    }
    
    @Override
    public ItemStack generic() {
        return clone(this.generic);
    }
    
    @Override
    public abstract ItemStack getPersonalSlotPlaceholder(final PlayerInventorySlot slot, final PlaceholderGroup placeholderGroup);
    
    private static ItemStack clone(final ItemStack itemStack) {
        return (itemStack == null) ? null : itemStack.clone();
    }
}
