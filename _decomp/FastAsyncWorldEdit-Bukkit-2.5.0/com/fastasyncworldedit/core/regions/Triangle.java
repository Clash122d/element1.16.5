// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions;

import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.util.StringMan;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.regions.polyhedron.Edge;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.BlockVector3;

public class Triangle
{
    public static double RADIUS;
    private final double[][] verts;
    private final double[] center;
    private final double[] radius;
    private final double[] v0;
    private final double[] v1;
    private final double[] v2;
    private final double[] normal;
    private final double[] e0;
    private final double[] e1;
    private final double[] e2;
    private final double[] vmin;
    private final double[] vmax;
    private final BlockVector3 normalVec;
    private final double b;
    
    public Triangle(final BlockVector3 pos1, final BlockVector3 pos2, final BlockVector3 pos3) {
        this.verts = new double[3][3];
        this.center = new double[3];
        this.radius = new double[3];
        this.v0 = new double[3];
        this.v1 = new double[3];
        this.v2 = new double[3];
        this.normal = new double[3];
        this.e0 = new double[3];
        this.e1 = new double[3];
        this.e2 = new double[3];
        this.vmin = new double[3];
        this.vmax = new double[3];
        this.verts[0] = new double[] { pos1.getBlockX(), pos1.getBlockY(), pos1.getBlockZ() };
        this.verts[1] = new double[] { pos2.getBlockX(), pos2.getBlockY(), pos2.getBlockZ() };
        this.verts[2] = new double[] { pos3.getBlockX(), pos3.getBlockY(), pos3.getBlockZ() };
        this.radius[0] = Triangle.RADIUS;
        this.radius[1] = Triangle.RADIUS;
        this.radius[2] = Triangle.RADIUS;
        this.normalVec = pos2.subtract(pos1).cross(pos3.subtract(pos1)).normalize();
        this.b = Math.max(Math.max(this.normalVec.dot(pos1), this.normalVec.dot(pos2)), this.normalVec.dot(pos3));
    }
    
    public boolean above(final BlockVector3 pt) {
        Preconditions.checkNotNull((Object)pt);
        return this.normalVec.dot(pt) > this.b;
    }
    
    public Edge getEdge(final int index) {
        if (index == this.verts.length - 1) {
            return new Edge(Vector3.at(this.verts[index][0], this.verts[index][1], this.verts[index][2]), Vector3.at(this.verts[0][0], this.verts[0][1], this.verts[0][2]));
        }
        return new Edge(Vector3.at(this.verts[index][0], this.verts[index][1], this.verts[index][2]), Vector3.at(this.verts[index + 1][0], this.verts[index + 1][1], this.verts[index + 1][2]));
    }
    
    @Override
    public String toString() {
        return StringMan.getString(this.verts);
    }
    
    public BlockVector3 getVertex(final int index) {
        return BlockVector3.at(this.verts[index][0], this.verts[index][1], this.verts[index][2]);
    }
    
    public boolean contains(final BlockVector3 pos) {
        this.center[0] = pos.getBlockX() + Triangle.RADIUS;
        this.center[1] = pos.getBlockY() + Triangle.RADIUS;
        this.center[2] = pos.getBlockZ() + Triangle.RADIUS;
        return this.overlaps(this.center, this.radius, this.verts);
    }
    
    private void sub(final double[] dest, final double[] v1, final double[] v2) {
        dest[0] = v1[0] - v2[0];
        dest[1] = v1[1] - v2[1];
        dest[2] = v1[2] - v2[2];
    }
    
    private void cross(final double[] dest, final double[] v1, final double[] v2) {
        dest[0] = v1[1] * v2[2] - v1[2] * v2[1];
        dest[1] = v1[2] * v2[0] - v1[0] * v2[2];
        dest[2] = v1[0] * v2[1] - v1[1] * v2[0];
    }
    
    private double dot(final double[] v1, final double[] v2) {
        return v1[0] * v2[0] + v1[1] * v2[1] + v1[2] * v2[2];
    }
    
    private boolean axisTestX01(final double a, final double b, final double fa, final double fb) {
        final double p0 = a * this.v0[1] - b * this.v0[2];
        final double p2 = a * this.v2[1] - b * this.v2[2];
        double min;
        double max;
        if (p0 < p2) {
            min = p0;
            max = p2;
        }
        else {
            min = p2;
            max = p0;
        }
        final double rad = fa * this.radius[1] + fb * this.radius[2];
        return min <= rad && max >= -rad;
    }
    
    private boolean axisTestX2(final double a, final double b, final double fa, final double fb) {
        final double p0 = a * this.v0[1] - b * this.v0[2];
        final double p2 = a * this.v1[1] - b * this.v1[2];
        double min;
        double max;
        if (p0 < p2) {
            min = p0;
            max = p2;
        }
        else {
            min = p2;
            max = p0;
        }
        final double rad = fa * this.radius[1] + fb * this.radius[2];
        return min <= rad && max >= -rad;
    }
    
    private boolean axisTestY02(final double a, final double b, final double fa, final double fb) {
        final double p0 = -a * this.v0[0] + b * this.v0[2];
        final double p2 = -a * this.v2[0] + b * this.v2[2];
        double min;
        double max;
        if (p0 < p2) {
            min = p0;
            max = p2;
        }
        else {
            min = p2;
            max = p0;
        }
        final double rad = fa * this.radius[0] + fb * this.radius[2];
        return min <= rad && max >= -rad;
    }
    
    private boolean axisTestY1(final double a, final double b, final double fa, final double fb) {
        final double p0 = -a * this.v0[0] + b * this.v0[2];
        final double p2 = -a * this.v1[0] + b * this.v1[2];
        double min;
        double max;
        if (p0 < p2) {
            min = p0;
            max = p2;
        }
        else {
            min = p2;
            max = p0;
        }
        final double rad = fa * this.radius[0] + fb * this.radius[2];
        return min <= rad && max >= -rad;
    }
    
    private boolean axisTestZ12(final double a, final double b, final double fa, final double fb) {
        final double p1 = a * this.v1[0] - b * this.v1[1];
        final double p2 = a * this.v2[0] - b * this.v2[1];
        double min;
        double max;
        if (p2 < p1) {
            min = p2;
            max = p1;
        }
        else {
            min = p1;
            max = p2;
        }
        final double rad = fa * this.radius[0] + fb * this.radius[1];
        return min <= rad && max >= -rad;
    }
    
    private boolean axisTestZ0(final double a, final double b, final double fa, final double fb) {
        final double p0 = a * this.v0[0] - b * this.v0[1];
        final double p2 = a * this.v1[0] - b * this.v1[1];
        double min;
        double max;
        if (p0 < p2) {
            min = p0;
            max = p2;
        }
        else {
            min = p2;
            max = p0;
        }
        final double rad = fa * this.radius[0] + fb * this.radius[1];
        return min <= rad && max >= -rad;
    }
    
    private boolean overlaps(final double[] boxcenter, final double[] boxhalfsize, final double[][] triverts) {
        this.sub(this.v0, triverts[0], boxcenter);
        this.sub(this.v1, triverts[1], boxcenter);
        this.sub(this.v2, triverts[2], boxcenter);
        this.sub(this.e0, this.v1, this.v0);
        this.sub(this.e1, this.v2, this.v1);
        this.sub(this.e2, this.v0, this.v2);
        double fex = Math.abs(this.e0[0]);
        double fey = Math.abs(this.e0[1]);
        double fez = Math.abs(this.e0[2]);
        if (!this.axisTestX01(this.e0[2], this.e0[1], fez, fey)) {
            return false;
        }
        if (!this.axisTestY02(this.e0[2], this.e0[0], fez, fex)) {
            return false;
        }
        if (!this.axisTestZ12(this.e0[1], this.e0[0], fey, fex)) {
            return false;
        }
        fex = Math.abs(this.e1[0]);
        fey = Math.abs(this.e1[1]);
        fez = Math.abs(this.e1[2]);
        if (!this.axisTestX01(this.e1[2], this.e1[1], fez, fey)) {
            return false;
        }
        if (!this.axisTestY02(this.e1[2], this.e1[0], fez, fex)) {
            return false;
        }
        if (!this.axisTestZ0(this.e1[1], this.e1[0], fey, fex)) {
            return false;
        }
        fex = Math.abs(this.e2[0]);
        fey = Math.abs(this.e2[1]);
        fez = Math.abs(this.e2[2]);
        if (!this.axisTestX2(this.e2[2], this.e2[1], fez, fey)) {
            return false;
        }
        if (!this.axisTestY1(this.e2[2], this.e2[0], fez, fex)) {
            return false;
        }
        if (!this.axisTestZ12(this.e2[1], this.e2[0], fey, fex)) {
            return false;
        }
        double max = MathMan.max(this.v0[0], this.v1[0], this.v2[0]);
        double min = MathMan.min(this.v0[0], this.v1[0], this.v2[0]);
        if (min > boxhalfsize[0] || max < -boxhalfsize[0]) {
            return false;
        }
        max = MathMan.max(this.v0[1], this.v1[1], this.v2[1]);
        min = MathMan.min(this.v0[1], this.v1[1], this.v2[1]);
        if (min > boxhalfsize[1] || max < -boxhalfsize[1]) {
            return false;
        }
        max = MathMan.max(this.v0[2], this.v1[2], this.v2[2]);
        min = MathMan.min(this.v0[2], this.v1[2], this.v2[2]);
        if (min > boxhalfsize[2] || max < -boxhalfsize[2]) {
            return false;
        }
        this.cross(this.normal, this.e0, this.e1);
        return this.planeBoxOverlap(this.normal, this.v0, boxhalfsize);
    }
    
    private boolean planeBoxOverlap(final double[] normal, final double[] vert, final double[] maxbox) {
        for (int q = 0; q <= 2; ++q) {
            final double v = vert[q];
            if (normal[q] > 0.0) {
                this.vmin[q] = -maxbox[q] - v;
                this.vmax[q] = maxbox[q] - v;
            }
            else {
                this.vmin[q] = maxbox[q] - v;
                this.vmax[q] = -maxbox[q] - v;
            }
        }
        return this.dot(normal, this.vmin) <= 0.0 && this.dot(normal, this.vmax) >= 0.0;
    }
    
    static {
        Triangle.RADIUS = 0.5;
    }
}
