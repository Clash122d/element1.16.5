// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.drops;

import org.bukkit.inventory.ItemStack;
import io.lumine.mythic.bukkit.adapters.BukkitItemStack;
import io.lumine.mythic.api.adapters.AbstractItemStack;
import io.lumine.mythic.api.drops.DropMetadata;
import io.lumine.mythic.api.config.MythicLineConfig;
import ia.m.eL;
import io.lumine.mythic.api.drops.IItemDrop;

public class CustomItemDrop implements IItemDrop
{
    private final eL customItem;
    
    public CustomItemDrop(final MythicLineConfig mythicLineConfig, final String s, final eL customItem) {
        this.customItem = customItem;
    }
    
    public AbstractItemStack getDrop(final DropMetadata dropMetadata, final double n) {
        final int amount = (int)n;
        if (amount > 0) {
            final ItemStack clone = this.customItem.clone();
            clone.setAmount(amount);
            return (AbstractItemStack)new BukkitItemStack(clone);
        }
        return null;
    }
}
