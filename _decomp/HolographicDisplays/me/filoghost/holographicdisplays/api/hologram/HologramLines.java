// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.hologram;

import me.filoghost.holographicdisplays.api.hologram.line.HologramLine;
import me.filoghost.holographicdisplays.api.hologram.line.ItemHologramLine;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.api.hologram.line.TextHologramLine;
import org.jetbrains.annotations.Nullable;

public interface HologramLines
{
    @NotNull
    TextHologramLine appendText(@Nullable final String p0);
    
    @NotNull
    ItemHologramLine appendItem(@Nullable final ItemStack p0);
    
    @NotNull
    TextHologramLine insertText(final int p0, @Nullable final String p1);
    
    @NotNull
    ItemHologramLine insertItem(final int p0, @NotNull final ItemStack p1);
    
    @NotNull
    HologramLine get(final int p0);
    
    void remove(final int p0);
    
    boolean remove(@NotNull final HologramLine p0);
    
    void clear();
    
    int size();
    
    double getHeight();
}
