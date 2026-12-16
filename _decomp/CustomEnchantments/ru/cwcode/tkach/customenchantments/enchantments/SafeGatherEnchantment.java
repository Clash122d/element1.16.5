// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import lombok.Generated;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.SafeGatherBlockBreakHandler;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;

public class SafeGatherEnchantment extends CustomEnchantment
{
    WeakHashMap<Player, Block> lastBlockBreak;
    
    public SafeGatherEnchantment() {
        super("safe_gather");
        this.lastBlockBreak = new WeakHashMap<Player, Block>();
        this.registerEventHandler(new SafeGatherBlockBreakHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.TOOL;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return super.canEnchantItem(item) && item.getType().toString().contains("_HOE");
    }
    
    @Generated
    public WeakHashMap<Player, Block> getLastBlockBreak() {
        return this.lastBlockBreak;
    }
}
