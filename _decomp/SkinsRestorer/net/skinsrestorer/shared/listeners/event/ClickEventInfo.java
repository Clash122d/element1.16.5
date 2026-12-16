// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.listeners.event;

import java.util.Objects;
import net.skinsrestorer.shared.subjects.SRServerPlayer;

public final class ClickEventInfo
{
    final MaterialType material;
    final String displayName;
    final SRServerPlayer player;
    final int currentPage;
    
    public ClickEventInfo(final MaterialType material, final String displayName, final SRServerPlayer player, final int currentPage) {
        this.material = material;
        this.displayName = displayName;
        this.player = player;
        this.currentPage = currentPage;
    }
    
    public MaterialType material() {
        return this.material;
    }
    
    public String displayName() {
        return this.displayName;
    }
    
    public SRServerPlayer player() {
        return this.player;
    }
    
    public int currentPage() {
        return this.currentPage;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ClickEventInfo)) {
            return false;
        }
        final ClickEventInfo clickEventInfo = (ClickEventInfo)o;
        return Objects.equals(this.material, clickEventInfo.material) && Objects.equals(this.displayName, clickEventInfo.displayName) && Objects.equals(this.player, clickEventInfo.player) && this.currentPage == clickEventInfo.currentPage;
    }
    
    @Override
    public int hashCode() {
        return (((0 * 31 + Objects.hashCode(this.material)) * 31 + Objects.hashCode(this.displayName)) * 31 + Objects.hashCode(this.player)) * 31 + Integer.hashCode(this.currentPage);
    }
    
    @Override
    public String toString() {
        return String.format("%s[material=%s, displayName=%s, player=%s, currentPage=%s]", this.getClass().getSimpleName(), Objects.toString(this.material), Objects.toString(this.displayName), Objects.toString(this.player), Integer.toString(this.currentPage));
    }
    
    public enum MaterialType
    {
        HEAD, 
        YELLOW_PANE, 
        GREEN_PANE, 
        RED_PANE, 
        UNKNOWN;
        
        static {
            $VALUES = new MaterialType[] { MaterialType.HEAD, MaterialType.YELLOW_PANE, MaterialType.GREEN_PANE, MaterialType.RED_PANE, MaterialType.UNKNOWN };
        }
    }
}
