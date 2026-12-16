// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.geom.Point2D;

class CubicBezierCurve
{
    private final Point2D[] controlPoints;
    private final int level;
    private final Point2D[] curve;
    
    CubicBezierCurve(final Point2D[] ctrlPnts, final int l) {
        this.controlPoints = ctrlPnts.clone();
        this.level = l;
        this.curve = this.getPoints(this.level);
    }
    
    int getLevel() {
        return this.level;
    }
    
    private Point2D[] getPoints(int l) {
        if (l < 0) {
            l = 0;
        }
        final int sz = (1 << l) + 1;
        final Point2D[] res = new Point2D[sz];
        final double step = 1.0 / (sz - 1);
        double t = -step;
        for (int i = 0; i < sz; ++i) {
            t += step;
            final double tmpX = (1.0 - t) * (1.0 - t) * (1.0 - t) * this.controlPoints[0].getX() + 3.0 * t * (1.0 - t) * (1.0 - t) * this.controlPoints[1].getX() + 3.0 * t * t * (1.0 - t) * this.controlPoints[2].getX() + t * t * t * this.controlPoints[3].getX();
            final double tmpY = (1.0 - t) * (1.0 - t) * (1.0 - t) * this.controlPoints[0].getY() + 3.0 * t * (1.0 - t) * (1.0 - t) * this.controlPoints[1].getY() + 3.0 * t * t * (1.0 - t) * this.controlPoints[2].getY() + t * t * t * this.controlPoints[3].getY();
            res[i] = new Point2D.Double(tmpX, tmpY);
        }
        return res;
    }
    
    Point2D[] getCubicBezierCurve() {
        return this.curve;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        for (final Point2D p : this.controlPoints) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(p);
        }
        return "Cubic Bezier curve{control points p0, p1, p2, p3: " + (Object)sb + "}";
    }
}
