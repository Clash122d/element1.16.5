// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.util.HashSet;
import java.util.Set;
import java.awt.Point;

class Line
{
    private final Point point0;
    private final Point point1;
    private final float[] color0;
    private final float[] color1;
    protected final Set<Point> linePoints;
    
    Line(final Point p0, final Point p1, final float[] c0, final float[] c1) {
        this.point0 = p0;
        this.point1 = p1;
        this.color0 = c0.clone();
        this.color1 = c1.clone();
        this.linePoints = this.calcLine(this.point0.x, this.point0.y, this.point1.x, this.point1.y);
    }
    
    private Set<Point> calcLine(int x0, int y0, final int x1, final int y1) {
        final Set<Point> points = new HashSet<Point>(3);
        final int dx = Math.abs(x1 - x0);
        final int dy = Math.abs(y1 - y0);
        final int sx = (x0 < x1) ? 1 : -1;
        final int sy = (y0 < y1) ? 1 : -1;
        int err = dx - dy;
        while (true) {
            points.add(new IntPoint(x0, y0));
            if (x0 == x1 && y0 == y1) {
                break;
            }
            final int e2 = 2 * err;
            if (e2 > -dy) {
                err -= dy;
                x0 += sx;
            }
            if (e2 >= dx) {
                continue;
            }
            err += dx;
            y0 += sy;
        }
        return points;
    }
    
    protected float[] calcColor(final Point p) {
        final int numberOfColorComponents = this.color0.length;
        final float[] pc = new float[numberOfColorComponents];
        if (this.point0.x == this.point1.x && this.point0.y == this.point1.y) {
            return this.color0;
        }
        if (this.point0.x == this.point1.x) {
            final float l = (float)(this.point1.y - this.point0.y);
            for (int i = 0; i < numberOfColorComponents; ++i) {
                pc[i] = this.color0[i] * (this.point1.y - p.y) / l + this.color1[i] * (p.y - this.point0.y) / l;
            }
        }
        else {
            final float l = (float)(this.point1.x - this.point0.x);
            for (int i = 0; i < numberOfColorComponents; ++i) {
                pc[i] = this.color0[i] * (this.point1.x - p.x) / l + this.color1[i] * (p.x - this.point0.x) / l;
            }
        }
        return pc;
    }
}
