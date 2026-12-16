// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.enchantments.EnchantmentTarget;

public class AntiThornsEnchantment extends CustomEnchantment implements ActionEnchantmentBook
{
    public AntiThornsEnchantment() {
        super("anti_thorns");
    }
    
    public EnchantmentTarget getItemTarget() {
        return null;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return item.getType() == Material.ENCHANTED_BOOK;
    }
    
    @Override
    public int applyCost(final int level) {
        return 30;
    }
    
    @Override
    public boolean canApply(final ItemStack item, final int enchantmentLevel) {
        return item.getEnchantments().getOrDefault(AntiThornsEnchantment.THORNS, -1) <= enchantmentLevel;
    }
    
    @Override
    public void onApply(final ItemStack item, final int enchantmentLevel) {
        item.removeEnchantment(AntiThornsEnchantment.THORNS);
    }
}
