// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.entity;

import org.bukkit.inventory.ItemStack;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.PlayerInventory;

public class DamageCalculator
{
    public static double calculateDamageApplied(final double damage, final double armorPoints, final double toughness, final int resistance, final int epf) {
        final double withArmorAndToughness = damage * (1.0 - Math.min(20.0, Math.max(armorPoints / 5.0, armorPoints - damage / (2.0 + toughness / 4.0))) / 25.0);
        final double withResistance = withArmorAndToughness * (1.0 - resistance * 0.2);
        final double withEnchants = withResistance * (1.0 - Math.min(20.0, epf) / 25.0);
        return withEnchants;
    }
    
    public static int getEPF(final PlayerInventory inv) {
        final ItemStack helm = inv.getHelmet();
        final ItemStack chest = inv.getChestplate();
        final ItemStack legs = inv.getLeggings();
        final ItemStack boot = inv.getBoots();
        return ((helm != null) ? helm.getEnchantmentLevel(Enchantment.PROTECTION_ENVIRONMENTAL) : 0) + ((chest != null) ? chest.getEnchantmentLevel(Enchantment.PROTECTION_ENVIRONMENTAL) : 0) + ((legs != null) ? legs.getEnchantmentLevel(Enchantment.PROTECTION_ENVIRONMENTAL) : 0) + ((boot != null) ? boot.getEnchantmentLevel(Enchantment.PROTECTION_ENVIRONMENTAL) : 0);
    }
}
