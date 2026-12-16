// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import java.util.Objects;

public class AdjustPoint
{
    private String x;
    private String y;
    
    public String getX() {
        return this.x;
    }
    
    public void setX(final String value) {
        this.x = value;
    }
    
    public boolean isSetX() {
        return this.x != null;
    }
    
    public String getY() {
        return this.y;
    }
    
    public void setY(final String value) {
        this.y = value;
    }
    
    public boolean isSetY() {
        return this.y != null;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdjustPoint)) {
            return false;
        }
        final AdjustPoint that = (AdjustPoint)o;
        return Objects.equals(this.x, that.x) && Objects.equals(this.y, that.y);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y);
    }
}
