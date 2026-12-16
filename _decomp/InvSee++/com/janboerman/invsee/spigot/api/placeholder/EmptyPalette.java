// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.placeholder;

import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import org.bukkit.inventory.ItemStack;

class EmptyPalette implements PlaceholderPalette
{
    static final EmptyPalette INSTANCE;
    private static final ItemStack EMPTY_STACK;
    
    private EmptyPalette() {
    }
    
    @Override
    public String toString() {
        return "empty";
    }
    
    @Override
    public ItemStack inaccessible() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack armourHelmet() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack armourChestplate() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack armourLeggings() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack armourBoots() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack offHand() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack cursor() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack crafting() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack anvil() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack merchant() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack cartography() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack enchantingItem() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack enchantingFuel() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack grindstone() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack loom() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack smithingBase() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack smithingTemplate() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack smithingAddition() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack stonecutter() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack generic() {
        return EmptyPalette.EMPTY_STACK;
    }
    
    @Override
    public ItemStack getPersonalSlotPlaceholder(final PlayerInventorySlot slot, final PlaceholderGroup placeholderGroup) {
        return EmptyPalette.EMPTY_STACK;
    }
    
    static {
        INSTANCE = new EmptyPalette();
        EMPTY_STACK = null;
    }
}
