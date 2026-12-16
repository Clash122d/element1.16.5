// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import java.util.Objects;
import java.awt.geom.Path2D;

public final class MoveToCommand implements PathCommand
{
    private final AdjustPoint pt;
    
    public MoveToCommand() {
        this.pt = new AdjustPoint();
    }
    
    public AdjustPoint getPt() {
        return this.pt;
    }
    
    public void setPt(final AdjustPoint pt) {
        if (pt != null) {
            this.pt.setX(pt.getX());
            this.pt.setY(pt.getY());
        }
    }
    
    @Override
    public void execute(final Path2D.Double path, final Context ctx) {
        final double x = ctx.getValue(this.pt.getX());
        final double y = ctx.getValue(this.pt.getY());
        path.moveTo(x, y);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MoveToCommand)) {
            return false;
        }
        final MoveToCommand that = (MoveToCommand)o;
        return Objects.equals(this.pt, that.pt);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.pt);
    }
}
