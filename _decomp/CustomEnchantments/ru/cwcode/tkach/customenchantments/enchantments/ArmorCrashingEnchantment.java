// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ArmorCrashingAbilityDamageHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ArmorCrashingEntityDamageHandler;

public class ArmorCrashingEnchantment extends CustomEnchantment
{
    public ArmorCrashingEnchantment() {
        super("armor_crashing");
        this.registerEventHandler(new ArmorCrashingEntityDamageHandler(this));
        this.registerEventHandler(new ArmorCrashingAbilityDamageHandler(this));
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.WEAPON;
    }
}
