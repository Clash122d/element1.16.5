// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data;

import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

public interface ProtoItemStack
{
    Material material();
    
    boolean hasExtraData();
    
    ItemStack createItemStack(final int stackSize, final boolean respectMaximumStackSize) throws IllegalArgumentException;
}
