// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.CriticalDamageEntityDamageHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.CriticalDamageAbilityDamageHandler;

public class CriticalDamageEnchantment extends CustomEnchantment
{
    public CriticalDamageEnchantment() {
        super("critical_damage");
        this.registerEventHandler(new CriticalDamageAbilityDamageHandler(this));
        this.registerEventHandler(new CriticalDamageEntityDamageHandler(this));
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.WEAPON;
    }
}
