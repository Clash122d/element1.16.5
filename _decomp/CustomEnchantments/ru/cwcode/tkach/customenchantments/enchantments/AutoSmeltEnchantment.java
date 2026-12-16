// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.AutoSmeltHandler;

public class AutoSmeltEnchantment extends CustomEnchantment
{
    public AutoSmeltEnchantment() {
        super("autosmelt");
        this.registerEventHandler(new AutoSmeltHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.TOOL;
    }
}
