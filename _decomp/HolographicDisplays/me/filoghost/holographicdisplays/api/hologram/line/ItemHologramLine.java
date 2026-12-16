// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.hologram.line;

import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;

public interface ItemHologramLine extends ClickableHologramLine
{
    @Nullable
    ItemStack getItemStack();
    
    void setItemStack(@Nullable final ItemStack p0);
    
    @Nullable
    HologramLinePickupListener getPickupListener();
    
    void setPickupListener(@Nullable final HologramLinePickupListener p0);
}
