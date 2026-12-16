// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.util.Set;
import java.util.HashSet;
import java.awt.Point;
import java.awt.geom.Point2D;

class ShadedTriangle
{
    protected final Point2D[] corner;
    protected final float[][] color;
    private final double area;
    private final int degree;
    private final Line line;
    private final double v0;
    private final double v1;
    private final double v2;
    
    ShadedTriangle(final Point2D[] p, final float[][] c) {
        this.corner = p.clone();
        this.color = c.clone();
        this.area = this.getArea(p[0], p[1], p[2]);
        this.degree = this.calcDeg(p);
        if (this.degree == 2) {
            if (this.overlaps(this.corner[1], this.corner[2]) && !this.overlaps(this.corner[0], this.corner[2])) {
                final Point p2 = new Point((int)Math.round(this.corner[0].getX()), (int)Math.round(this.corner[0].getY()));
                final Point p3 = new Point((int)Math.round(this.corner[2].getX()), (int)Math.round(this.corner[2].getY()));
                this.line = new Line(p2, p3, this.color[0], this.color[2]);
            }
            else {
                final Point p2 = new Point((int)Math.round(this.corner[1].getX()), (int)Math.round(this.corner[1].getY()));
                final Point p3 = new Point((int)Math.round(this.corner[2].getX()), (int)Math.round(this.corner[2].getY()));
                this.line = new Line(p2, p3, this.color[1], this.color[2]);
            }
        }
        else {
            this.line = null;
        }
        this.v0 = this.edgeEquationValue(p[0], p[1], p[2]);
        this.v1 = this.edgeEquationValue(p[1], p[2], p[0]);
        this.v2 = this.edgeEquationValue(p[2], p[0], p[1]);
    }
    
    private int calcDeg(final Point2D[] p) {
        final Set<Point> set = new HashSet<Point>();
        for (final Point2D itp : p) {
            final Point np = new Point((int)Math.round(itp.getX() * 1000.0), (int)Math.round(itp.getY() * 1000.0));
            set.add(np);
        }
        return set.size();
    }
    
    public int getDeg() {
        return this.degree;
    }
    
    public int[] getBoundary() {
        final int[] boundary = new int[4];
        final int x0 = (int)Math.round(this.corner[0].getX());
        final int x2 = (int)Math.round(this.corner[1].getX());
        final int x3 = (int)Math.round(this.corner[2].getX());
        final int y0 = (int)Math.round(this.corner[0].getY());
        final int y2 = (int)Math.round(this.corner[1].getY());
        final int y3 = (int)Math.round(this.corner[2].getY());
        boundary[0] = Math.min(Math.min(x0, x2), x3);
        boundary[1] = Math.max(Math.max(x0, x2), x3);
        boundary[2] = Math.min(Math.min(y0, y2), y3);
        boundary[3] = Math.max(Math.max(y0, y2), y3);
        return boundary;
    }
    
    public Line getLine() {
        return this.line;
    }
    
    public boolean contains(final Point2D p) {
        if (this.degree == 1) {
            return this.overlaps(this.corner[0], p) || this.overlaps(this.corner[1], p) || this.overlaps(this.corner[2], p);
        }
        if (this.degree == 2) {
            final Point tp = new Point((int)Math.round(p.getX()), (int)Math.round(p.getY()));
            return this.line.linePoints.contains(tp);
        }
        final double pv0 = this.edgeEquationValue(p, this.corner[1], this.corner[2]);
        if (pv0 * this.v0 < 0.0) {
            return false;
        }
        final double pv2 = this.edgeEquationValue(p, this.corner[2], this.corner[0]);
        if (pv2 * this.v1 < 0.0) {
            return false;
        }
        final double pv3 = this.edgeEquationValue(p, this.corner[0], this.corner[1]);
        return pv3 * this.v2 >= 0.0;
    }
    
    private boolean overlaps(final Point2D p0, final Point2D p1) {
        return Math.abs(p0.getX() - p1.getX()) < 0.001 && Math.abs(p0.getY() - p1.getY()) < 0.001;
    }
    
    private double edgeEquationValue(final Point2D p, final Point2D p1, final Point2D p2) {
        return (p2.getY() - p1.getY()) * (p.getX() - p1.getX()) - (p2.getX() - p1.getX()) * (p.getY() - p1.getY());
    }
    
    private double getArea(final Point2D a, final Point2D b, final Point2D c) {
        return Math.abs((c.getX() - b.getX()) * (c.getY() - a.getY()) - (c.getX() - a.getX()) * (c.getY() - b.getY())) / 2.0;
    }
    
    public float[] calcColor(final Point2D p) {
        final int numberOfColorComponents = this.color[0].length;
        final float[] pCol = new float[numberOfColorComponents];
        switch (this.degree) {
            case 1: {
                for (int i = 0; i < numberOfColorComponents; ++i) {
                    pCol[i] = (this.color[0][i] + this.color[1][i] + this.color[2][i]) / 3.0f;
                }
                break;
            }
            case 2: {
                final Point tp = new Point((int)Math.round(p.getX()), (int)Math.round(p.getY()));
                return this.line.calcColor(tp);
            }
            default: {
                final float aw = (float)(this.getArea(p, this.corner[1], this.corner[2]) / this.area);
                final float bw = (float)(this.getArea(p, this.corner[2], this.corner[0]) / this.area);
                final float cw = (float)(this.getArea(p, this.corner[0], this.corner[1]) / this.area);
                for (int j = 0; j < numberOfColorComponents; ++j) {
                    pCol[j] = this.color[0][j] * aw + this.color[1][j] * bw + this.color[2][j] * cw;
                }
                break;
            }
        }
        return pCol;
    }
    
    @Override
    public String toString() {
        return this.corner[0] + " " + this.corner[1] + " " + this.corner[2];
    }
}
