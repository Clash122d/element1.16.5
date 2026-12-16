// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items;

import org.bukkit.inventory.ItemStack;
import ru.cwcode.cwutils.server.PaperServerUtils;
import org.bukkit.Material;

public class ItemBuilderFactory
{
    public static ItemBuilder of(final Material material) {
        if (PaperServerUtils.isVersionBefore1_16_5()) {
            return new ItemBuilderLegacy(material);
        }
        return new ItemBuilder(material);
    }
    
    public static ItemBuilder of(final ItemStack itemStack) {
        if (PaperServerUtils.isVersionBefore1_16_5()) {
            return new ItemBuilderLegacy(itemStack);
        }
        return new ItemBuilder(itemStack);
    }
}
