// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.bukkit.inventory.ItemStack;

public interface ActionEnchantmentBook
{
    int applyCost(final int level);
    
    boolean canApply(final ItemStack item, final int enchantmentLevel);
    
    void onApply(final ItemStack item, final int enchantmentLevel);
}
