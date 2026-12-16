// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.geom.Point2D;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.awt.Point;

class IntPoint extends Point
{
    private static final Log LOG;
    
    IntPoint(final int x, final int y) {
        super(x, y);
    }
    
    @Override
    public int hashCode() {
        return 89 * (623 + this.x) + this.y;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            if (obj instanceof Point2D) {
                IntPoint.LOG.error("IntPoint should not be used together with its base class");
            }
            return false;
        }
        final IntPoint other = (IntPoint)obj;
        return this.x == other.x && this.y == other.y;
    }
    
    static {
        LOG = LogFactory.getLog(IntPoint.class);
    }
}
