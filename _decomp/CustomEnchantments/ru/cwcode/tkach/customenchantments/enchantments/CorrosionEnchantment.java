// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.CorrosionHandler;

public class CorrosionEnchantment extends CustomEnchantment
{
    public CorrosionEnchantment() {
        super("corrosion");
        this.registerEventHandler(new CorrosionHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.WEAPON;
    }
}
