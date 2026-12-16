// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.interpolation;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.Map;
import com.sk89q.worldedit.math.Vector3;
import java.util.List;
import com.google.common.base.Preconditions;
import java.util.TreeMap;
import org.apache.logging.log4j.Logger;

public class ReparametrisingInterpolation implements Interpolation
{
    private static final Logger LOGGER;
    private final Interpolation baseInterpolation;
    private double totalArcLength;
    private final TreeMap<Double, Double> cache;
    
    public ReparametrisingInterpolation(final Interpolation baseInterpolation) {
        this.cache = new TreeMap<Double, Double>();
        Preconditions.checkNotNull((Object)baseInterpolation);
        this.baseInterpolation = baseInterpolation;
    }
    
    @Override
    public void setNodes(final List<Node> nodes) {
        Preconditions.checkNotNull((Object)nodes);
        this.baseInterpolation.setNodes(nodes);
        this.cache.clear();
        this.cache.put(0.0, 0.0);
        final TreeMap<Double, Double> cache = this.cache;
        final double arcLength = this.baseInterpolation.arcLength(0.0, 1.0);
        this.totalArcLength = arcLength;
        cache.put(arcLength, 1.0);
    }
    
    public Interpolation getBaseInterpolation() {
        return this.baseInterpolation;
    }
    
    @Override
    public Vector3 getPosition(final double position) {
        if (position > 1.0) {
            return null;
        }
        return this.baseInterpolation.getPosition(this.arcToParameter(position));
    }
    
    @Override
    public Vector3 get1stDerivative(final double position) {
        if (position > 1.0) {
            return null;
        }
        return this.baseInterpolation.get1stDerivative(this.arcToParameter(position)).normalize().multiply(this.totalArcLength);
    }
    
    @Override
    public double arcLength(final double positionA, final double positionB) {
        return this.baseInterpolation.arcLength(this.arcToParameter(positionA), this.arcToParameter(positionB));
    }
    
    private double arcToParameter(double arc) {
        if (this.cache.isEmpty()) {
            throw new IllegalStateException("Must call setNodes first.");
        }
        if (arc > 1.0) {
            arc = 1.0;
        }
        arc *= this.totalArcLength;
        final Map.Entry<Double, Double> floorEntry = this.cache.floorEntry(arc);
        final double leftArc = floorEntry.getKey();
        final double leftParameter = floorEntry.getValue();
        if (leftArc == arc) {
            return leftParameter;
        }
        final Map.Entry<Double, Double> ceilingEntry = this.cache.ceilingEntry(arc);
        if (ceilingEntry == null) {
            ReparametrisingInterpolation.LOGGER.warn("Error in arcToParameter: no ceiling entry for " + arc + " found!");
            return 0.0;
        }
        final double rightArc = ceilingEntry.getKey();
        final double rightParameter = ceilingEntry.getValue();
        if (rightArc == arc) {
            return rightParameter;
        }
        return this.evaluate(arc, leftArc, leftParameter, rightArc, rightParameter);
    }
    
    private double evaluate(final double arc, double leftArc, double leftParameter, double rightArc, double rightParameter) {
        double midParameter = 0.0;
        for (int i = 0; i < 10; ++i) {
            midParameter = (leftParameter + rightParameter) * 0.5;
            final double midArc = this.baseInterpolation.arcLength(0.0, midParameter);
            this.cache.put(midArc, midParameter);
            if (midArc < leftArc) {
                return leftParameter;
            }
            if (midArc > rightArc) {
                return rightParameter;
            }
            if (Math.abs(midArc - arc) < 0.01) {
                return midParameter;
            }
            if (arc < midArc) {
                rightArc = midArc;
                rightParameter = midParameter;
            }
            else {
                leftArc = midArc;
                leftParameter = midParameter;
            }
        }
        return midParameter;
    }
    
    @Override
    public int getSegment(final double position) {
        if (position > 1.0) {
            return Integer.MAX_VALUE;
        }
        return this.baseInterpolation.getSegment(this.arcToParameter(position));
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
