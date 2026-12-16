// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.util.List;
import java.awt.geom.Point2D;

class CoonsPatch extends Patch
{
    protected CoonsPatch(final Point2D[] points, final float[][] color) {
        super(points, color);
        this.controlPoints = this.reshapeControlPoints(points);
        this.level = this.calcLevel();
        this.listOfTriangles = this.getTriangles();
    }
    
    private Point2D[][] reshapeControlPoints(final Point2D[] points) {
        final Point2D[][] fourRows = new Point2D[4][4];
        fourRows[2] = new Point2D[] { points[0], points[1], points[2], points[3] };
        fourRows[1] = new Point2D[] { points[3], points[4], points[5], points[6] };
        fourRows[3] = new Point2D[] { points[9], points[8], points[7], points[6] };
        fourRows[0] = new Point2D[] { points[0], points[11], points[10], points[9] };
        return fourRows;
    }
    
    private int[] calcLevel() {
        final int[] l = { 4, 4 };
        if (this.isEdgeALine(this.controlPoints[0]) && this.isEdgeALine(this.controlPoints[1])) {
            final double lc1 = this.getLen(this.controlPoints[0][0], this.controlPoints[0][3]);
            final double lc2 = this.getLen(this.controlPoints[1][0], this.controlPoints[1][3]);
            if (lc1 <= 800.0) {
                if (lc2 <= 800.0) {
                    if (lc1 > 400.0 || lc2 > 400.0) {
                        l[0] = 3;
                    }
                    else if (lc1 > 200.0 || lc2 > 200.0) {
                        l[0] = 2;
                    }
                    else {
                        l[0] = 1;
                    }
                }
            }
        }
        if (this.isEdgeALine(this.controlPoints[2]) && this.isEdgeALine(this.controlPoints[3])) {
            final double ld1 = this.getLen(this.controlPoints[2][0], this.controlPoints[2][3]);
            final double ld2 = this.getLen(this.controlPoints[3][0], this.controlPoints[3][3]);
            if (ld1 <= 800.0) {
                if (ld2 <= 800.0) {
                    if (ld1 > 400.0 || ld2 > 400.0) {
                        l[1] = 3;
                    }
                    else if (ld1 > 200.0 || ld2 > 200.0) {
                        l[1] = 2;
                    }
                    else {
                        l[1] = 1;
                    }
                }
            }
        }
        return l;
    }
    
    private List<ShadedTriangle> getTriangles() {
        final CubicBezierCurve eC1 = new CubicBezierCurve(this.controlPoints[0], this.level[0]);
        final CubicBezierCurve eC2 = new CubicBezierCurve(this.controlPoints[1], this.level[0]);
        final CubicBezierCurve eD1 = new CubicBezierCurve(this.controlPoints[2], this.level[1]);
        final CubicBezierCurve eD2 = new CubicBezierCurve(this.controlPoints[3], this.level[1]);
        final CoordinateColorPair[][] patchCC = this.getPatchCoordinatesColor(eC1, eC2, eD1, eD2);
        return this.getShadedTriangles(patchCC);
    }
    
    @Override
    protected Point2D[] getFlag1Edge() {
        return this.controlPoints[1].clone();
    }
    
    @Override
    protected Point2D[] getFlag2Edge() {
        final Point2D[] implicitEdge = { this.controlPoints[3][3], this.controlPoints[3][2], this.controlPoints[3][1], this.controlPoints[3][0] };
        return implicitEdge;
    }
    
    @Override
    protected Point2D[] getFlag3Edge() {
        final Point2D[] implicitEdge = { this.controlPoints[0][3], this.controlPoints[0][2], this.controlPoints[0][1], this.controlPoints[0][0] };
        return implicitEdge;
    }
    
    private CoordinateColorPair[][] getPatchCoordinatesColor(final CubicBezierCurve c1, final CubicBezierCurve c2, final CubicBezierCurve d1, final CubicBezierCurve d2) {
        final Point2D[] curveC1 = c1.getCubicBezierCurve();
        final Point2D[] curveC2 = c2.getCubicBezierCurve();
        final Point2D[] curveD1 = d1.getCubicBezierCurve();
        final Point2D[] curveD2 = d2.getCubicBezierCurve();
        final int numberOfColorComponents = this.cornerColor[0].length;
        final int szV = curveD1.length;
        final int szU = curveC1.length;
        final CoordinateColorPair[][] patchCC = new CoordinateColorPair[szV][szU];
        final double stepV = 1.0 / (szV - 1);
        final double stepU = 1.0 / (szU - 1);
        double v = -stepV;
        for (int i = 0; i < szV; ++i) {
            v += stepV;
            double u = -stepU;
            for (int j = 0; j < szU; ++j) {
                u += stepU;
                final double scx = (1.0 - v) * curveC1[j].getX() + v * curveC2[j].getX();
                final double scy = (1.0 - v) * curveC1[j].getY() + v * curveC2[j].getY();
                final double sdx = (1.0 - u) * curveD1[i].getX() + u * curveD2[i].getX();
                final double sdy = (1.0 - u) * curveD1[i].getY() + u * curveD2[i].getY();
                final double sbx = (1.0 - v) * ((1.0 - u) * this.controlPoints[0][0].getX() + u * this.controlPoints[0][3].getX()) + v * ((1.0 - u) * this.controlPoints[1][0].getX() + u * this.controlPoints[1][3].getX());
                final double sby = (1.0 - v) * ((1.0 - u) * this.controlPoints[0][0].getY() + u * this.controlPoints[0][3].getY()) + v * ((1.0 - u) * this.controlPoints[1][0].getY() + u * this.controlPoints[1][3].getY());
                final double sx = scx + sdx - sbx;
                final double sy = scy + sdy - sby;
                final Point2D tmpC = new Point2D.Double(sx, sy);
                final float[] paramSC = new float[numberOfColorComponents];
                for (int ci = 0; ci < numberOfColorComponents; ++ci) {
                    paramSC[ci] = (float)((1.0 - v) * ((1.0 - u) * this.cornerColor[0][ci] + u * this.cornerColor[3][ci]) + v * ((1.0 - u) * this.cornerColor[1][ci] + u * this.cornerColor[2][ci]));
                }
                patchCC[i][j] = new CoordinateColorPair(tmpC, paramSC);
            }
        }
        return patchCC;
    }
}
