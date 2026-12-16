// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import java.util.Objects;
import java.awt.geom.Path2D;

public final class CurveToCommand implements PathCommand
{
    private final AdjustPoint pt1;
    private final AdjustPoint pt2;
    private final AdjustPoint pt3;
    
    public CurveToCommand() {
        this.pt1 = new AdjustPoint();
        this.pt2 = new AdjustPoint();
        this.pt3 = new AdjustPoint();
    }
    
    public void setPt1(final AdjustPoint pt1) {
        if (pt1 != null) {
            this.pt1.setX(pt1.getX());
            this.pt1.setY(pt1.getY());
        }
    }
    
    public void setPt2(final AdjustPoint pt2) {
        if (pt2 != null) {
            this.pt2.setX(pt2.getX());
            this.pt2.setY(pt2.getY());
        }
    }
    
    public void setPt3(final AdjustPoint pt3) {
        if (pt3 != null) {
            this.pt3.setX(pt3.getX());
            this.pt3.setY(pt3.getY());
        }
    }
    
    @Override
    public void execute(final Path2D.Double path, final Context ctx) {
        final double x1 = ctx.getValue(this.pt1.getX());
        final double y1 = ctx.getValue(this.pt1.getY());
        final double x2 = ctx.getValue(this.pt2.getX());
        final double y2 = ctx.getValue(this.pt2.getY());
        final double x3 = ctx.getValue(this.pt3.getX());
        final double y3 = ctx.getValue(this.pt3.getY());
        path.curveTo(x1, y1, x2, y2, x3, y3);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CurveToCommand)) {
            return false;
        }
        final CurveToCommand that = (CurveToCommand)o;
        return Objects.equals(this.pt1, that.pt1) && Objects.equals(this.pt2, that.pt2) && Objects.equals(this.pt3, that.pt3);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.pt1, this.pt2, this.pt3);
    }
}
