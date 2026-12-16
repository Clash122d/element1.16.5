// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.logging;

import java.util.Objects;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Material;

public class ItemType
{
    private final Material material;
    private final ItemMeta meta;
    
    public ItemType(final Material material, final ItemMeta meta) {
        this.material = material;
        this.meta = meta;
    }
    
    public static ItemType of(final ItemStack stack) {
        if (isEmptyStack(stack)) {
            return null;
        }
        return new ItemType(stack.getType(), stack.hasItemMeta() ? stack.getItemMeta() : null);
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public ItemMeta getItemMeta() {
        return this.meta;
    }
    
    @Override
    public String toString() {
        return "ItemType(material=" + this.getMaterial() + ",meta=" + this.getItemMeta() + ")";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ItemType)) {
            return false;
        }
        final ItemType that = (ItemType)o;
        return this.getMaterial() == that.getMaterial() && Objects.equals(this.getItemMeta(), that.getItemMeta());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getMaterial(), this.getItemMeta());
    }
    
    private static boolean isEmptyStack(final ItemStack stack) {
        return stack == null || stack.getType() == Material.AIR || stack.getAmount() == 0;
    }
}
