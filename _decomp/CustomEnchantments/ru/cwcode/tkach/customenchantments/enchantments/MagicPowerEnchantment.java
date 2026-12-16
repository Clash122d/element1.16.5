// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.MagicPowerAbilityDamageHandler;

public class MagicPowerEnchantment extends CustomEnchantment
{
    public MagicPowerEnchantment() {
        super("magic_power");
        this.registerEventHandler(new MagicPowerAbilityDamageHandler(this));
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.WEAPON;
    }
}
