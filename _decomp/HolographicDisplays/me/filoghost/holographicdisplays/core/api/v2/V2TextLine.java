// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.v2;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.core.base.BaseHologram;
import com.gmail.filoghost.holographicdisplays.api.handler.TouchHandler;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import me.filoghost.holographicdisplays.core.base.BaseTextHologramLine;

class V2TextLine extends BaseTextHologramLine implements TextLine, V2HologramLine
{
    private final V2Hologram hologram;
    private TouchHandler touchHandler;
    
    V2TextLine(final V2Hologram hologram, final String text) {
        super(hologram, text);
        this.hologram = hologram;
    }
    
    @Override
    public V2Hologram getParent() {
        return this.hologram;
    }
    
    @Override
    public boolean isAllowPlaceholders() {
        return this.hologram.isAllowPlaceholders();
    }
    
    @Override
    public void setTouchHandler(final TouchHandler touchHandler) {
        this.touchHandler = touchHandler;
    }
    
    @Override
    public TouchHandler getTouchHandler() {
        return this.touchHandler;
    }
    
    @Override
    public boolean hasClickCallback() {
        return this.touchHandler != null;
    }
    
    @Override
    protected void invokeExternalClickCallback(final Player player) {
        if (this.touchHandler != null) {
            this.touchHandler.onTouch(player);
        }
    }
}
