// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.hologram.line;

import org.jetbrains.annotations.Nullable;

public interface ClickableHologramLine extends HologramLine
{
    @Nullable
    HologramLineClickListener getClickListener();
    
    void setClickListener(@Nullable final HologramLineClickListener p0);
}
