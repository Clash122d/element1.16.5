// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.dupe.marker.impl;

import com.extendedclip.deluxemenus.nbt.NbtProvider;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.dupe.marker.ItemMarker;

public class NMSMenuItemMarker implements ItemMarker
{
    private final String mark;
    
    public NMSMenuItemMarker(@NotNull final String mark) {
        this.mark = mark;
    }
    
    @NotNull
    @Override
    public ItemStack mark(@NotNull final ItemStack itemStack) {
        return NbtProvider.setBoolean(itemStack, this.mark, true);
    }
    
    @NotNull
    @Override
    public ItemStack unmark(@NotNull final ItemStack itemStack) {
        return NbtProvider.removeKey(itemStack, this.mark);
    }
    
    @Override
    public boolean isMarked(@NotNull final ItemStack itemStack) {
        return NbtProvider.hasKey(itemStack, this.mark);
    }
}
