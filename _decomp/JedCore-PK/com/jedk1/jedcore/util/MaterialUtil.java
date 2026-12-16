// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import java.util.EnumSet;
import org.bukkit.block.Block;
import org.bukkit.Material;
import java.util.Set;

public class MaterialUtil
{
    private static final Set<Material> TRANSPARENT_MATERIALS;
    
    public static boolean isTransparent(final Block block) {
        return isTransparent(block.getType());
    }
    
    public static boolean isTransparent(final Material material) {
        return MaterialUtil.TRANSPARENT_MATERIALS.contains(material);
    }
    
    static {
        TRANSPARENT_MATERIALS = EnumSet.of(Material.AIR, Material.CAVE_AIR, Material.VOID_AIR, Material.OAK_SAPLING, Material.SPRUCE_SAPLING, Material.BIRCH_SAPLING, Material.JUNGLE_SAPLING, Material.ACACIA_SAPLING, Material.DARK_OAK_SAPLING, Material.WATER, Material.LAVA, Material.COBWEB, Material.TALL_GRASS, Material.DEAD_BUSH, Material.DANDELION, Material.POPPY, Material.BROWN_MUSHROOM, Material.RED_MUSHROOM, Material.TORCH, Material.FIRE, Material.WHEAT, Material.SUGAR_CANE, Material.VINE, Material.SUNFLOWER, Material.LILAC, Material.ROSE_BUSH, Material.PEONY);
    }
}
