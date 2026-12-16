// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.DrillToggleHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.DrillBlockBreakHandler;

public class DrillEnchantment extends CustomEnchantment
{
    public DrillEnchantment() {
        super("drill");
        this.registerEventHandler(new DrillBlockBreakHandler());
        this.registerEventHandler(new DrillToggleHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.TOOL;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return super.canEnchantItem(item) && !item.getType().toString().contains("_HOE");
    }
}
