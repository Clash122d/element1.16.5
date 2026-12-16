// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ExperienceBonusHandler;

public class ExperienceBonusEnchantment extends CustomEnchantment
{
    public ExperienceBonusEnchantment() {
        super("experience_bonus");
        this.registerEventHandler(new ExperienceBonusHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.TOOL;
    }
}
