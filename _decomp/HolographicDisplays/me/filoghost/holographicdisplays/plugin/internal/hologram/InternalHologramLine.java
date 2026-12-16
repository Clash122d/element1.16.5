// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.hologram;

import me.filoghost.holographicdisplays.api.hologram.Hologram;

public abstract class InternalHologramLine
{
    private final String serializedString;
    
    public InternalHologramLine(final String serializedString) {
        this.serializedString = serializedString;
    }
    
    public String getSerializedString() {
        return this.serializedString;
    }
    
    public abstract void appendTo(final Hologram p0);
}
