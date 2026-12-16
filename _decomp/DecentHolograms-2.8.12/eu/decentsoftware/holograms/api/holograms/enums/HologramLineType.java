// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.holograms.enums;

import lombok.Generated;

public enum HologramLineType
{
    UNKNOWN(0.0, 0.0), 
    TEXT(-0.5, -2.45), 
    HEAD(-2.0, -2.0), 
    SMALLHEAD(-1.1875, -1.1875), 
    ICON(-0.55, -1.325), 
    ENTITY(0.0, -1.5);
    
    private final double offsetY;
    private final double clickableOffsetY;
    
    private HologramLineType(final double offsetY, final double clickableOffsetY) {
        this.offsetY = offsetY;
        this.clickableOffsetY = clickableOffsetY;
    }
    
    @Generated
    public double getOffsetY() {
        return this.offsetY;
    }
    
    @Generated
    public double getClickableOffsetY() {
        return this.clickableOffsetY;
    }
}
