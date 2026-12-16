// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.dupe.marker.impl;

import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import com.extendedclip.deluxemenus.dupe.marker.ItemMarker;

public class UnavailableMenuItemMarker implements ItemMarker
{
    @NotNull
    @Override
    public ItemStack mark(@NotNull final ItemStack itemStack) {
        return itemStack;
    }
    
    @NotNull
    @Override
    public ItemStack unmark(@NotNull final ItemStack itemStack) {
        return itemStack;
    }
    
    @Override
    public boolean isMarked(@NotNull final ItemStack itemStack) {
        return false;
    }
}
