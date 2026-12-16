// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.common;

import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.EnumSet;

public class ItemUtil
{
    private static final EnumSet<Material> SHULKERS;
    
    public static boolean isShulker(@Nullable final ItemStack itemStack) {
        return itemStack != null && isShulker(itemStack.getType());
    }
    
    public static boolean isShulker(@Nullable final Material material) {
        return material != null && ItemUtil.SHULKERS.contains(material);
    }
    
    static {
        SHULKERS = EnumSet.noneOf(Material.class);
        for (final Material value : Material.values()) {
            if (value.isBlock() && value.name().endsWith("SHULKER_BOX")) {
                ItemUtil.SHULKERS.add(value);
            }
        }
    }
}
