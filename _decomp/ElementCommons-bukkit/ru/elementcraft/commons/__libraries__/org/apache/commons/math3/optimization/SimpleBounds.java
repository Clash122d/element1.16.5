// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization;

@Deprecated
public class SimpleBounds implements OptimizationData
{
    private final double[] lower;
    private final double[] upper;
    
    public SimpleBounds(final double[] lB, final double[] uB) {
        this.lower = lB.clone();
        this.upper = uB.clone();
    }
    
    public double[] getLower() {
        return this.lower.clone();
    }
    
    public double[] getUpper() {
        return this.upper.clone();
    }
}
