// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.MagicProtectionAbilityDamageHandler;

public class MagicProtectionEnchantment extends CustomEnchantment
{
    public MagicProtectionEnchantment() {
        super("magic_protection");
        this.registerEventHandler(new MagicProtectionAbilityDamageHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ARMOR;
    }
}
