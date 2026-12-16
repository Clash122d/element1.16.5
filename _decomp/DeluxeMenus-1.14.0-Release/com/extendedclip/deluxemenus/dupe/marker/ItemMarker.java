// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.dupe.marker;

import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;

public interface ItemMarker
{
    @NotNull
    ItemStack mark(@NotNull final ItemStack p0);
    
    @NotNull
    ItemStack unmark(@NotNull final ItemStack p0);
    
    boolean isMarked(@NotNull final ItemStack p0);
}
