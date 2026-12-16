// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.hologram;

import me.filoghost.holographicdisplays.api.hologram.Hologram;

public class TextInternalHologramLine extends InternalHologramLine
{
    private final String text;
    
    public TextInternalHologramLine(final String serializedString, final String text) {
        super(serializedString);
        this.text = text;
    }
    
    @Override
    public void appendTo(final Hologram hologram) {
        hologram.getLines().appendText(this.text);
    }
}
