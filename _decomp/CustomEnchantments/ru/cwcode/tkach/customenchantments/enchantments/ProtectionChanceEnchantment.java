// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ProtectionChanceEntityDamageHandler;

public class ProtectionChanceEnchantment extends CustomEnchantment
{
    public ProtectionChanceEnchantment() {
        super("protection_chance");
        this.registerEventHandler(new ProtectionChanceEntityDamageHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ARMOR;
    }
}
