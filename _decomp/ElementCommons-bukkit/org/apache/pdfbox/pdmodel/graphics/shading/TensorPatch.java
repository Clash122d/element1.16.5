// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.util.List;
import java.awt.geom.Point2D;

class TensorPatch extends Patch
{
    protected TensorPatch(final Point2D[] tcp, final float[][] color) {
        super(tcp, color);
        this.controlPoints = this.reshapeControlPoints(tcp);
        this.level = this.calcLevel();
        this.listOfTriangles = this.getTriangles();
    }
    
    private Point2D[][] reshapeControlPoints(final Point2D[] tcp) {
        final Point2D[][] square = new Point2D[4][4];
        for (int i = 0; i <= 3; ++i) {
            square[0][i] = tcp[i];
            square[3][i] = tcp[9 - i];
        }
        for (int i = 1; i <= 2; ++i) {
            square[i][0] = tcp[12 - i];
            square[i][2] = tcp[12 + i];
            square[i][3] = tcp[3 + i];
        }
        square[1][1] = tcp[12];
        square[2][1] = tcp[15];
        return square;
    }
    
    private int[] calcLevel() {
        final int[] l = { 4, 4 };
        final Point2D[] ctlC1 = new Point2D[4];
        final Point2D[] ctlC2 = new Point2D[4];
        for (int j = 0; j < 4; ++j) {
            ctlC1[j] = this.controlPoints[j][0];
            ctlC2[j] = this.controlPoints[j][3];
        }
        if (this.isEdgeALine(ctlC1) && this.isEdgeALine(ctlC2) && !this.isOnSameSideCC(this.controlPoints[1][1]) && !this.isOnSameSideCC(this.controlPoints[1][2]) && !this.isOnSameSideCC(this.controlPoints[2][1])) {
            if (!this.isOnSameSideCC(this.controlPoints[2][2])) {
                final double lc1 = this.getLen(ctlC1[0], ctlC1[3]);
                final double lc2 = this.getLen(ctlC2[0], ctlC2[3]);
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
        }
        if (this.isEdgeALine(this.controlPoints[0]) && this.isEdgeALine(this.controlPoints[3]) && !this.isOnSameSideDD(this.controlPoints[1][1]) && !this.isOnSameSideDD(this.controlPoints[1][2]) && !this.isOnSameSideDD(this.controlPoints[2][1])) {
            if (!this.isOnSameSideDD(this.controlPoints[2][2])) {
                final double ld1 = this.getLen(this.controlPoints[0][0], this.controlPoints[0][3]);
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
        }
        return l;
    }
    
    private boolean isOnSameSideCC(final Point2D p) {
        final double cc = this.edgeEquationValue(p, this.controlPoints[0][0], this.controlPoints[3][0]) * this.edgeEquationValue(p, this.controlPoints[0][3], this.controlPoints[3][3]);
        return cc > 0.0;
    }
    
    private boolean isOnSameSideDD(final Point2D p) {
        final double dd = this.edgeEquationValue(p, this.controlPoints[0][0], this.controlPoints[0][3]) * this.edgeEquationValue(p, this.controlPoints[3][0], this.controlPoints[3][3]);
        return dd > 0.0;
    }
    
    private List<ShadedTriangle> getTriangles() {
        final CoordinateColorPair[][] patchCC = this.getPatchCoordinatesColor();
        return this.getShadedTriangles(patchCC);
    }
    
    @Override
    protected Point2D[] getFlag1Edge() {
        final Point2D[] implicitEdge = new Point2D[4];
        for (int i = 0; i < 4; ++i) {
            implicitEdge[i] = this.controlPoints[i][3];
        }
        return implicitEdge;
    }
    
    @Override
    protected Point2D[] getFlag2Edge() {
        final Point2D[] implicitEdge = new Point2D[4];
        for (int i = 0; i < 4; ++i) {
            implicitEdge[i] = this.controlPoints[3][3 - i];
        }
        return implicitEdge;
    }
    
    @Override
    protected Point2D[] getFlag3Edge() {
        final Point2D[] implicitEdge = new Point2D[4];
        for (int i = 0; i < 4; ++i) {
            implicitEdge[i] = this.controlPoints[3 - i][0];
        }
        return implicitEdge;
    }
    
    private CoordinateColorPair[][] getPatchCoordinatesColor() {
        final int numberOfColorComponents = this.cornerColor[0].length;
        final double[][] bernsteinPolyU = this.getBernsteinPolynomials(this.level[0]);
        final int szU = bernsteinPolyU[0].length;
        final double[][] bernsteinPolyV = this.getBernsteinPolynomials(this.level[1]);
        final int szV = bernsteinPolyV[0].length;
        final CoordinateColorPair[][] patchCC = new CoordinateColorPair[szV][szU];
        final double stepU = 1.0 / (szU - 1);
        final double stepV = 1.0 / (szV - 1);
        double v = -stepV;
        for (int k = 0; k < szV; ++k) {
            v += stepV;
            double u = -stepU;
            for (int l = 0; l < szU; ++l) {
                double tmpx = 0.0;
                double tmpy = 0.0;
                for (int i = 0; i < 4; ++i) {
                    for (int j = 0; j < 4; ++j) {
                        tmpx += this.controlPoints[i][j].getX() * bernsteinPolyU[i][l] * bernsteinPolyV[j][k];
                        tmpy += this.controlPoints[i][j].getY() * bernsteinPolyU[i][l] * bernsteinPolyV[j][k];
                    }
                }
                final Point2D tmpC = new Point2D.Double(tmpx, tmpy);
                u += stepU;
                final float[] paramSC = new float[numberOfColorComponents];
                for (int ci = 0; ci < numberOfColorComponents; ++ci) {
                    paramSC[ci] = (float)((1.0 - v) * ((1.0 - u) * this.cornerColor[0][ci] + u * this.cornerColor[3][ci]) + v * ((1.0 - u) * this.cornerColor[1][ci] + u * this.cornerColor[2][ci]));
                }
                patchCC[k][l] = new CoordinateColorPair(tmpC, paramSC);
            }
        }
        return patchCC;
    }
    
    private double[][] getBernsteinPolynomials(final int lvl) {
        final int sz = (1 << lvl) + 1;
        final double[][] poly = new double[4][sz];
        final double step = 1.0 / (sz - 1);
        double t = -step;
        for (int i = 0; i < sz; ++i) {
            t += step;
            poly[0][i] = (1.0 - t) * (1.0 - t) * (1.0 - t);
            poly[1][i] = 3.0 * t * (1.0 - t) * (1.0 - t);
            poly[2][i] = 3.0 * t * t * (1.0 - t);
            poly[3][i] = t * t * t;
        }
        return poly;
    }
}
