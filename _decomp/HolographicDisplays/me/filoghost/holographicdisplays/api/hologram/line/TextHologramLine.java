// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.hologram.line;

import org.jetbrains.annotations.Nullable;

public interface TextHologramLine extends ClickableHologramLine
{
    @Nullable
    String getText();
    
    void setText(@Nullable final String p0);
}
