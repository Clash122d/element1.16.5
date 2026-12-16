// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.ExtraUnbreakingHandler;

public class ExtraUnbreakingEnchantment extends CustomEnchantment
{
    public ExtraUnbreakingEnchantment() {
        super("extra_unbreaking");
        this.registerEventHandler(new ExtraUnbreakingHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ARMOR;
    }
}
