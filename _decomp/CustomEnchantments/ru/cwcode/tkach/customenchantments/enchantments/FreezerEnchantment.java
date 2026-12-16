// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.FreezerAbilityDamageHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.FreezerEntityDamageByEntityHandler;

public class FreezerEnchantment extends CustomEnchantment
{
    public FreezerEnchantment() {
        super("freezer");
        this.registerEventHandler(new FreezerEntityDamageByEntityHandler());
        this.registerEventHandler(new FreezerAbilityDamageHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ALL;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return true;
    }
}
