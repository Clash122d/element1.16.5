// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.interpolation;

import com.google.common.base.Preconditions;
import java.util.Collections;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.sk89q.worldedit.math.Vector3;
import java.util.List;

public class KochanekBartelsInterpolation implements Interpolation
{
    private List<Node> nodes;
    private Vector3[] coeffA;
    private Vector3[] coeffB;
    private Vector3[] coeffC;
    private Vector3[] coeffD;
    private double scaling;
    private final MutableVector3 mutable;
    
    public KochanekBartelsInterpolation() {
        this.mutable = new MutableVector3();
        this.setNodes(Collections.emptyList());
    }
    
    @Override
    public void setNodes(final List<Node> nodes) {
        Preconditions.checkNotNull((Object)nodes);
        this.nodes = nodes;
        this.recalc();
    }
    
    private void recalc() {
        final int nNodes = this.nodes.size();
        this.coeffA = new Vector3[nNodes];
        this.coeffB = new Vector3[nNodes];
        this.coeffC = new Vector3[nNodes];
        this.coeffD = new Vector3[nNodes];
        if (nNodes == 0) {
            return;
        }
        Node nodeB = this.nodes.get(0);
        double tensionB = nodeB.getTension();
        double biasB = nodeB.getBias();
        double continuityB = nodeB.getContinuity();
        for (int i = 0; i < nNodes; ++i) {
            final double tensionA = tensionB;
            final double biasA = biasB;
            final double continuityA = continuityB;
            if (i + 1 < nNodes) {
                nodeB = this.nodes.get(i + 1);
                tensionB = nodeB.getTension();
                biasB = nodeB.getBias();
                continuityB = nodeB.getContinuity();
            }
            final double ta = (1.0 - tensionA) * (1.0 + biasA) * (1.0 + continuityA) / 2.0;
            final double tb = (1.0 - tensionA) * (1.0 - biasA) * (1.0 - continuityA) / 2.0;
            final double tc = (1.0 - tensionB) * (1.0 + biasB) * (1.0 - continuityB) / 2.0;
            final double td = (1.0 - tensionB) * (1.0 - biasB) * (1.0 + continuityB) / 2.0;
            this.coeffA[i] = this.linearCombination(i, -ta, ta - tb - tc + 2.0, tb + tc - td - 2.0, td);
            this.coeffB[i] = this.linearCombination(i, 2.0 * ta, -2.0 * ta + 2.0 * tb + tc - 3.0, -2.0 * tb - tc + td + 3.0, -td);
            this.coeffC[i] = this.linearCombination(i, -ta, ta - tb, tb, 0.0);
            this.coeffD[i] = this.retrieve(i);
        }
        this.scaling = this.nodes.size() - 1;
    }
    
    private Vector3 linearCombination(final int baseIndex, final double f1, final double f2, final double f3, final double f4) {
        final Vector3 r1 = this.retrieve(baseIndex - 1).multiply(f1);
        final Vector3 r2 = this.retrieve(baseIndex).multiply(f2);
        final Vector3 r3 = this.retrieve(baseIndex + 1).multiply(f3);
        final Vector3 r4 = this.retrieve(baseIndex + 2).multiply(f4);
        return r1.add(r2).add(r3).add(r4);
    }
    
    private Vector3 retrieve(final int index) {
        if (index < 0) {
            return this.fastRetrieve(0);
        }
        if (index >= this.nodes.size()) {
            return this.fastRetrieve(this.nodes.size() - 1);
        }
        return this.fastRetrieve(index);
    }
    
    private Vector3 fastRetrieve(final int index) {
        return this.nodes.get(index).getPosition();
    }
    
    @Override
    public Vector3 getPosition(double position) {
        if (this.coeffA == null) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (position > 1.0) {
            return null;
        }
        position *= this.scaling;
        final int index = (int)Math.floor(position);
        final double remainder = position - index;
        final Vector3 a = this.coeffA[index];
        final Vector3 b = this.coeffB[index];
        final Vector3 c = this.coeffC[index];
        final Vector3 d = this.coeffD[index];
        final double r2 = remainder * remainder;
        final double r3 = r2 * remainder;
        this.mutable.mutX(a.getX() * r3 + b.getX() * r2 + c.getX() * remainder + d.getX());
        this.mutable.mutY(a.getY() * r3 + b.getY() * r2 + c.getY() * remainder + d.getY());
        this.mutable.mutZ(a.getZ() * r3 + b.getZ() * r2 + c.getZ() * remainder + d.getZ());
        return Vector3.at(this.mutable.getX(), this.mutable.getY(), this.mutable.getZ());
    }
    
    @Override
    public Vector3 get1stDerivative(double position) {
        if (this.coeffA == null) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (position > 1.0) {
            return null;
        }
        position *= this.scaling;
        final int index = (int)Math.floor(position);
        final Vector3 a = this.coeffA[index];
        final Vector3 b = this.coeffB[index];
        final Vector3 c = this.coeffC[index];
        return a.multiply(1.5 * position - 3.0 * index).add(b).multiply(2.0 * position).add(a.multiply(1.5 * index).subtract(b).multiply(2.0 * index)).add(c).multiply(this.scaling);
    }
    
    @Override
    public double arcLength(double positionA, double positionB) {
        if (this.coeffA == null) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (positionA > positionB) {
            return this.arcLength(positionB, positionA);
        }
        positionA *= this.scaling;
        positionB *= this.scaling;
        final int indexA = (int)Math.floor(positionA);
        final double remainderA = positionA - indexA;
        final int indexB = (int)Math.floor(positionB);
        final double remainderB = positionB - indexB;
        return this.arcLengthRecursive(indexA, remainderA, indexB, remainderB);
    }
    
    private double arcLengthRecursive(final int indexLeft, final double remainderLeft, final int indexRight, final double remainderRight) {
        switch (indexRight - indexLeft) {
            case 0: {
                return this.arcLengthRecursive(indexLeft, remainderLeft, remainderRight);
            }
            case 1: {
                return this.arcLengthRecursive(indexLeft, remainderLeft, 1.0) + this.arcLengthRecursive(indexRight, 0.0, remainderRight);
            }
            default: {
                return this.arcLengthRecursive(indexLeft, remainderLeft, indexRight - 1, 1.0) + this.arcLengthRecursive(indexRight, 0.0, remainderRight);
            }
        }
    }
    
    private double arcLengthRecursive(final int index, final double remainderLeft, final double remainderRight) {
        final Vector3 a = this.coeffA[index].multiply(3.0);
        final Vector3 b = this.coeffB[index].multiply(2.0);
        final Vector3 c = this.coeffC[index];
        final int nPoints = 8;
        double accum = a.multiply(remainderLeft).add(b).multiply(remainderLeft).add(c).length() / 2.0;
        for (int i = 1; i < 7; ++i) {
            double t = i / 8.0;
            t = (remainderRight - remainderLeft) * t + remainderLeft;
            accum += a.multiply(t).add(b).multiply(t).add(c).length();
        }
        accum += a.multiply(remainderRight).add(b).multiply(remainderRight).add(c).length() / 2.0;
        return accum * (remainderRight - remainderLeft) / 8.0;
    }
    
    @Override
    public int getSegment(double position) {
        if (this.coeffA == null) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (position > 1.0) {
            return Integer.MAX_VALUE;
        }
        position *= this.scaling;
        return (int)Math.floor(position);
    }
}
