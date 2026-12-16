// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.util.ArrayList;
import java.util.List;
import java.awt.geom.Point2D;

abstract class Patch
{
    protected Point2D[][] controlPoints;
    protected float[][] cornerColor;
    protected int[] level;
    protected List<ShadedTriangle> listOfTriangles;
    
    Patch(final Point2D[] ctl, final float[][] color) {
        this.cornerColor = color.clone();
    }
    
    protected abstract Point2D[] getFlag1Edge();
    
    protected abstract Point2D[] getFlag2Edge();
    
    protected abstract Point2D[] getFlag3Edge();
    
    protected float[][] getFlag1Color() {
        final int numberOfColorComponents = this.cornerColor[0].length;
        final float[][] implicitCornerColor = new float[2][numberOfColorComponents];
        for (int i = 0; i < numberOfColorComponents; ++i) {
            implicitCornerColor[0][i] = this.cornerColor[1][i];
            implicitCornerColor[1][i] = this.cornerColor[2][i];
        }
        return implicitCornerColor;
    }
    
    protected float[][] getFlag2Color() {
        final int numberOfColorComponents = this.cornerColor[0].length;
        final float[][] implicitCornerColor = new float[2][numberOfColorComponents];
        for (int i = 0; i < numberOfColorComponents; ++i) {
            implicitCornerColor[0][i] = this.cornerColor[2][i];
            implicitCornerColor[1][i] = this.cornerColor[3][i];
        }
        return implicitCornerColor;
    }
    
    protected float[][] getFlag3Color() {
        final int numberOfColorComponents = this.cornerColor[0].length;
        final float[][] implicitCornerColor = new float[2][numberOfColorComponents];
        for (int i = 0; i < numberOfColorComponents; ++i) {
            implicitCornerColor[0][i] = this.cornerColor[3][i];
            implicitCornerColor[1][i] = this.cornerColor[0][i];
        }
        return implicitCornerColor;
    }
    
    protected double getLen(final Point2D ps, final Point2D pe) {
        final double x = pe.getX() - ps.getX();
        final double y = pe.getY() - ps.getY();
        return Math.sqrt(x * x + y * y);
    }
    
    protected boolean isEdgeALine(final Point2D[] ctl) {
        final double ctl2 = Math.abs(this.edgeEquationValue(ctl[1], ctl[0], ctl[3]));
        final double ctl3 = Math.abs(this.edgeEquationValue(ctl[2], ctl[0], ctl[3]));
        final double x = Math.abs(ctl[0].getX() - ctl[3].getX());
        final double y = Math.abs(ctl[0].getY() - ctl[3].getY());
        return (ctl2 <= x && ctl3 <= x) || (ctl2 <= y && ctl3 <= y);
    }
    
    protected double edgeEquationValue(final Point2D p, final Point2D p1, final Point2D p2) {
        return (p2.getY() - p1.getY()) * (p.getX() - p1.getX()) - (p2.getX() - p1.getX()) * (p.getY() - p1.getY());
    }
    
    protected List<ShadedTriangle> getShadedTriangles(final CoordinateColorPair[][] patchCC) {
        final List<ShadedTriangle> list = new ArrayList<ShadedTriangle>();
        final int szV = patchCC.length;
        final int szU = patchCC[0].length;
        for (int i = 1; i < szV; ++i) {
            for (int j = 1; j < szU; ++j) {
                final Point2D p0 = patchCC[i - 1][j - 1].coordinate;
                final Point2D p2 = patchCC[i - 1][j].coordinate;
                final Point2D p3 = patchCC[i][j].coordinate;
                final Point2D p4 = patchCC[i][j - 1].coordinate;
                boolean ll = true;
                if (this.overlaps(p0, p2) || this.overlaps(p0, p4)) {
                    ll = false;
                }
                else {
                    final Point2D[] llCorner = { p0, p2, p4 };
                    final float[][] llColor = { patchCC[i - 1][j - 1].color, patchCC[i - 1][j].color, patchCC[i][j - 1].color };
                    final ShadedTriangle tmpll = new ShadedTriangle(llCorner, llColor);
                    list.add(tmpll);
                }
                if (ll) {
                    if (this.overlaps(p3, p2)) {
                        continue;
                    }
                    if (this.overlaps(p3, p4)) {
                        continue;
                    }
                }
                final Point2D[] urCorner = { p4, p2, p3 };
                final float[][] urColor = { patchCC[i][j - 1].color, patchCC[i - 1][j].color, patchCC[i][j].color };
                final ShadedTriangle tmpur = new ShadedTriangle(urCorner, urColor);
                list.add(tmpur);
            }
        }
        return list;
    }
    
    private boolean overlaps(final Point2D p0, final Point2D p1) {
        return Math.abs(p0.getX() - p1.getX()) < 0.001 && Math.abs(p0.getY() - p1.getY()) < 0.001;
    }
}
