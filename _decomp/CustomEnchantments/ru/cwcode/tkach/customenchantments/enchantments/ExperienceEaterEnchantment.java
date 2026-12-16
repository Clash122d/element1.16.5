// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ExperienceEaterPlayerKillHandler;

public class ExperienceEaterEnchantment extends CustomEnchantment
{
    public ExperienceEaterEnchantment() {
        super("experience_eater");
        this.registerEventHandler(new ExperienceEaterPlayerKillHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ALL;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return true;
    }
}
