// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.interpolation;

import com.sk89q.worldedit.math.Vector3;
import com.google.common.base.Preconditions;
import java.util.List;

public class LinearInterpolation implements Interpolation
{
    private List<Node> nodes;
    
    @Override
    public void setNodes(final List<Node> nodes) {
        Preconditions.checkNotNull((Object)nodes);
        this.nodes = nodes;
    }
    
    @Override
    public Vector3 getPosition(double position) {
        if (this.nodes == null) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (position > 1.0) {
            return null;
        }
        position *= this.nodes.size() - 1;
        final int index1 = (int)Math.floor(position);
        final double remainder = position - index1;
        final Vector3 position2 = this.nodes.get(index1).getPosition();
        final Vector3 position3 = this.nodes.get(index1 + 1).getPosition();
        return position2.multiply(1.0 - remainder).add(position3.multiply(remainder));
    }
    
    @Override
    public Vector3 get1stDerivative(double position) {
        if (this.nodes == null) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (position > 1.0) {
            return null;
        }
        position *= this.nodes.size() - 1;
        final int index1 = (int)Math.floor(position);
        final Vector3 position2 = this.nodes.get(index1).getPosition();
        final Vector3 position3 = this.nodes.get(index1 + 1).getPosition();
        return position3.subtract(position2);
    }
    
    @Override
    public double arcLength(double positionA, double positionB) {
        if (this.nodes == null) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (positionA > positionB) {
            return this.arcLength(positionB, positionA);
        }
        positionA *= this.nodes.size() - 1;
        positionB *= this.nodes.size() - 1;
        final int indexA = (int)Math.floor(positionA);
        final double remainderA = positionA - indexA;
        final int indexB = (int)Math.floor(positionB);
        final double remainderB = positionB - indexB;
        return this.arcLengthRecursive(indexA, remainderA, indexB, remainderB);
    }
    
    private double arcLengthRecursive(final int indexA, final double remainderA, final int indexB, final double remainderB) {
        switch (indexB - indexA) {
            case 0: {
                return this.arcLengthRecursive(indexA, remainderA, remainderB);
            }
            case 1: {
                return this.arcLengthRecursive(indexA, remainderA, 1.0) + this.arcLengthRecursive(indexB, 0.0, remainderB);
            }
            default: {
                return this.arcLengthRecursive(indexA, remainderA, indexB - 1, 1.0) + this.arcLengthRecursive(indexB, 0.0, remainderB);
            }
        }
    }
    
    private double arcLengthRecursive(final int index, final double remainderA, final double remainderB) {
        final Vector3 position1 = this.nodes.get(index).getPosition();
        final Vector3 position2 = this.nodes.get(index + 1).getPosition();
        return position1.distance(position2) * (remainderB - remainderA);
    }
    
    @Override
    public int getSegment(double position) {
        if (this.nodes == null) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (position > 1.0) {
            return Integer.MAX_VALUE;
        }
        position *= this.nodes.size() - 1;
        return (int)Math.floor(position);
    }
}
