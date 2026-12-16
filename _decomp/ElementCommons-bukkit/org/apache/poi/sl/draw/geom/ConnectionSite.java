// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import java.util.Objects;

public final class ConnectionSite
{
    private final AdjustPoint pos;
    private String ang;
    
    public ConnectionSite() {
        this.pos = new AdjustPoint();
    }
    
    public AdjustPoint getPos() {
        return this.pos;
    }
    
    public void setPos(final AdjustPoint pos) {
        if (pos != null) {
            this.pos.setX(pos.getX());
            this.pos.setY(pos.getY());
        }
    }
    
    public String getAng() {
        return this.ang;
    }
    
    public void setAng(final String value) {
        this.ang = value;
    }
    
    public boolean isSetAng() {
        return this.ang != null;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConnectionSite)) {
            return false;
        }
        final ConnectionSite that = (ConnectionSite)o;
        return Objects.equals(this.pos, that.pos) && Objects.equals(this.ang, that.ang);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.pos, this.ang);
    }
}
