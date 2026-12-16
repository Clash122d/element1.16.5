// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.FastCastingAbilityCooldownHandler;

public class FastCastingEnchantment extends CustomEnchantment
{
    public FastCastingEnchantment() {
        super("fast_casting");
        this.registerEventHandler(new FastCastingAbilityCooldownHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ARMOR;
    }
}
