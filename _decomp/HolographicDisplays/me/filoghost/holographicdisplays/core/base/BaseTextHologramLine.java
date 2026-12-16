// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import me.filoghost.holographicdisplays.core.CorePreconditions;
import org.jetbrains.annotations.Nullable;

public abstract class BaseTextHologramLine extends BaseClickableHologramLine
{
    private String text;
    
    public BaseTextHologramLine(final BaseHologram hologram, final String text) {
        super(hologram);
        this.setText(text);
    }
    
    public abstract boolean isAllowPlaceholders();
    
    @Nullable
    public String getText() {
        return this.text;
    }
    
    public void setText(@Nullable final String text) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        this.text = text;
        this.setChanged();
    }
    
    @Override
    public double getHeight() {
        return 0.23;
    }
    
    @Override
    public String toString() {
        return "TextLine{text=" + this.text + "}";
    }
}
