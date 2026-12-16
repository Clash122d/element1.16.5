// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holographicdisplays.api.line;

import org.bukkit.inventory.ItemStack;

@Deprecated
public interface ItemLine extends CollectableLine, TouchableLine
{
    @Deprecated
    ItemStack getItemStack();
    
    @Deprecated
    void setItemStack(final ItemStack p0);
}
