// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ExtraDamageInWaterHandler;

public class ExtraDamageInWaterEnchantment extends CustomEnchantment
{
    public ExtraDamageInWaterEnchantment() {
        super("extra_damage_in_water");
        this.registerEventHandler(new ExtraDamageInWaterHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.WEAPON;
    }
}
