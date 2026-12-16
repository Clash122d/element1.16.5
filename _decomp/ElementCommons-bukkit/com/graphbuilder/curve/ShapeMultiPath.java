// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

import java.awt.geom.Point2D;
import com.graphbuilder.org.apache.harmony.awt.gl.Crossing;
import java.awt.geom.Rectangle2D;
import java.awt.Rectangle;
import java.awt.geom.PathIterator;
import java.awt.geom.AffineTransform;
import com.graphbuilder.geom.Geom;
import java.awt.Shape;

public class ShapeMultiPath extends MultiPath implements Shape
{
    private int windingRule;
    private int ai0;
    private int ai1;
    
    public ShapeMultiPath() {
        super(2);
        this.windingRule = 0;
        this.ai0 = 0;
        this.ai1 = 1;
    }
    
    public ShapeMultiPath(final int dimension) {
        super(dimension);
        this.windingRule = 0;
        this.ai0 = 0;
        this.ai1 = 1;
        if (dimension < 2) {
            throw new IllegalArgumentException("dimension >= 2 required");
        }
    }
    
    public void setBasisVectors(final int[] b) {
        final int b2 = b[0];
        final int b3 = b[1];
        final int dimension = this.getDimension();
        if (b2 < 0 || b3 < 0 || b2 >= dimension || b3 >= dimension) {
            throw new IllegalArgumentException("basis vectors must be >= 0 and < dimension");
        }
        this.ai0 = b2;
        this.ai1 = b3;
    }
    
    public int[] getBasisVectors() {
        return new int[] { this.ai0, this.ai1 };
    }
    
    public double getDistSq(final double x, final double y) {
        final int n = this.getNumPoints();
        if (n == 0) {
            return Double.MAX_VALUE;
        }
        double[] p = this.get(0);
        double x2 = p[this.ai0];
        double y2 = p[this.ai1];
        double dist = Double.MAX_VALUE;
        for (int i = 1; i < n; ++i) {
            p = this.get(i);
            final double x3 = p[this.ai0];
            final double y3 = p[this.ai1];
            if (this.getType(i) == MultiPath.LINE_TO) {
                final double d = Geom.ptSegDistSq(x3, y3, x2, y2, x, y, null);
                if (d < dist) {
                    dist = d;
                }
            }
            x2 = x3;
            y2 = y3;
        }
        return dist;
    }
    
    public int getWindingRule() {
        return this.windingRule;
    }
    
    public void setWindingRule(final int rule) {
        if (rule != 0 && rule != 1) {
            throw new IllegalArgumentException("winding rule must be WIND_EVEN_ODD or WIND_NON_ZERO");
        }
        this.windingRule = rule;
    }
    
    public PathIterator getPathIterator(final AffineTransform at) {
        return new ShapeMultiPathIterator(this, at);
    }
    
    public PathIterator getPathIterator(final AffineTransform at, final double flatness) {
        return new ShapeMultiPathIterator(this, at);
    }
    
    public Rectangle getBounds() {
        final Rectangle2D r = this.getBounds2D();
        if (r == null) {
            return null;
        }
        return r.getBounds();
    }
    
    public Rectangle2D getBounds2D() {
        final int n = this.getNumPoints();
        double x1 = Double.MAX_VALUE;
        double y1 = Double.MAX_VALUE;
        double x2 = -1.7976931348623157E308;
        double y2 = -1.7976931348623157E308;
        boolean defined = false;
        for (int i = 0; i < n; ++i) {
            final double[] p = this.get(i);
            boolean b = false;
            if (this.getType(i) == MultiPath.MOVE_TO) {
                if (i < n - 1 && this.getType(i + 1) == MultiPath.LINE_TO) {
                    b = true;
                }
            }
            else {
                b = true;
            }
            if (b) {
                defined = true;
                if (p[this.ai0] < x1) {
                    x1 = p[this.ai0];
                }
                if (p[this.ai1] < y1) {
                    y1 = p[this.ai1];
                }
                if (p[this.ai0] > x2) {
                    x2 = p[this.ai0];
                }
                if (p[this.ai1] > y2) {
                    y2 = p[this.ai1];
                }
            }
        }
        if (!defined) {
            return null;
        }
        return new Rectangle2D.Double(x1, y1, x2 - x1, y2 - y1);
    }
    
    public boolean contains(final double x, final double y) {
        final int cross = Crossing.crossPath(this.getPathIterator(null), x, y);
        if (this.windingRule == 1) {
            return cross != 0;
        }
        return (cross & 0x1) != 0x0;
    }
    
    public boolean contains(final Point2D p) {
        return this.contains(p.getX(), p.getY());
    }
    
    public boolean contains(final double x1, final double y1, final double w, final double h) {
        final double x2 = x1 + w;
        final double y2 = y1 + h;
        if (!this.contains(x1, y1)) {
            return false;
        }
        if (!this.contains(x1, y2)) {
            return false;
        }
        if (!this.contains(x2, y1)) {
            return false;
        }
        if (!this.contains(x2, y2)) {
            return false;
        }
        final int n = this.getNumPoints();
        if (n == 0) {
            return false;
        }
        double[] p = this.get(0);
        double xb = p[this.ai0];
        double yb = p[this.ai1];
        for (int i = 1; i < n; ++i) {
            p = this.get(i);
            final double xa = p[this.ai0];
            final double ya = p[this.ai1];
            if (this.getType(i) == MultiPath.LINE_TO) {
                if (Geom.getSegSegIntersection(xa, ya, xb, yb, x1, y1, x2, y1, null) == Geom.INTERSECT) {
                    return false;
                }
                if (Geom.getSegSegIntersection(xa, ya, xb, yb, x1, y1, x1, y2, null) == Geom.INTERSECT) {
                    return false;
                }
                if (Geom.getSegSegIntersection(xa, ya, xb, yb, x1, y2, x2, y2, null) == Geom.INTERSECT) {
                    return false;
                }
                if (Geom.getSegSegIntersection(xa, ya, xb, yb, x2, y1, x2, y2, null) == Geom.INTERSECT) {
                    return false;
                }
            }
            xb = xa;
            yb = ya;
        }
        return true;
    }
    
    public boolean contains(final Rectangle2D r) {
        return this.contains(r.getX(), r.getY(), r.getWidth(), r.getHeight());
    }
    
    public boolean intersects(final double x1, final double y1, final double w, final double h) {
        final double x2 = x1 + w;
        final double y2 = y1 + h;
        if (this.contains(x1, y1)) {
            return true;
        }
        if (this.contains(x1, y2)) {
            return true;
        }
        if (this.contains(x2, y1)) {
            return true;
        }
        if (this.contains(x2, y2)) {
            return true;
        }
        final int n = this.getNumPoints();
        if (n == 0) {
            return false;
        }
        double[] p = this.get(0);
        double xb = p[this.ai0];
        double yb = p[this.ai1];
        for (int i = 1; i < n; ++i) {
            p = this.get(i);
            final double xa = p[this.ai0];
            final double ya = p[this.ai1];
            if (this.getType(i) == MultiPath.LINE_TO) {
                if (Geom.getSegSegIntersection(xa, ya, xb, yb, x1, y1, x2, y1, null) == Geom.INTERSECT) {
                    return true;
                }
                if (Geom.getSegSegIntersection(xa, ya, xb, yb, x1, y1, x1, y2, null) == Geom.INTERSECT) {
                    return true;
                }
                if (Geom.getSegSegIntersection(xa, ya, xb, yb, x1, y2, x2, y2, null) == Geom.INTERSECT) {
                    return true;
                }
                if (Geom.getSegSegIntersection(xa, ya, xb, yb, x2, y1, x2, y2, null) == Geom.INTERSECT) {
                    return true;
                }
                if (xa >= x1 && ya >= y1 && xa <= x2 && ya <= y2) {
                    return true;
                }
                if (xb >= x1 && yb >= y1 && xb <= x2 && yb <= y2) {
                    return true;
                }
            }
            xb = xa;
            yb = ya;
        }
        return false;
    }
    
    public boolean intersects(final Rectangle2D r) {
        return this.intersects(r.getX(), r.getY(), r.getWidth(), r.getHeight());
    }
}
