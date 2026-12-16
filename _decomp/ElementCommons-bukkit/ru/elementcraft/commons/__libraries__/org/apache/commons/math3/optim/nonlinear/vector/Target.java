// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.nonlinear.vector;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

@Deprecated
public class Target implements OptimizationData
{
    private final double[] target;
    
    public Target(final double[] observations) {
        this.target = observations.clone();
    }
    
    public double[] getTarget() {
        return this.target.clone();
    }
}
