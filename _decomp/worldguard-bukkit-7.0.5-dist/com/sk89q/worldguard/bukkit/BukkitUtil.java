// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import com.sk89q.worldguard.blacklist.target.ItemTarget;
import com.sk89q.worldguard.blacklist.target.BlockTarget;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.blacklist.target.Target;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

public class BukkitUtil
{
    private BukkitUtil() {
    }
    
    public static boolean isWaterPotion(final ItemStack item) {
        return (item.getDurability() & 0x3F) == 0x0;
    }
    
    public static int getPotionEffectBits(final ItemStack item) {
        return item.getDurability() & 0x3F;
    }
    
    public static Target createTarget(final Block block, final Material effectiveMaterial) {
        Preconditions.checkNotNull((Object)block);
        Preconditions.checkNotNull((Object)block.getType());
        if (block.getType() == effectiveMaterial) {
            return createTarget(block.getType());
        }
        return createTarget(effectiveMaterial);
    }
    
    public static Target createTarget(final Block block) {
        Preconditions.checkNotNull((Object)block);
        Preconditions.checkNotNull((Object)block.getType());
        return createTarget(block.getType());
    }
    
    public static Target createTarget(final ItemStack item) {
        Preconditions.checkNotNull((Object)item);
        Preconditions.checkNotNull((Object)item.getType());
        return createTarget(item.getType());
    }
    
    public static Target createTarget(final Material material) {
        Preconditions.checkNotNull((Object)material);
        if (material.isBlock()) {
            return new BlockTarget(BukkitAdapter.asBlockType(material));
        }
        return new ItemTarget(BukkitAdapter.asItemType(material));
    }
}
