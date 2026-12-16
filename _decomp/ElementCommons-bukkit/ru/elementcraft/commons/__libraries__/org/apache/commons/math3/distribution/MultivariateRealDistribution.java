// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.distribution;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NotStrictlyPositiveException;

public interface MultivariateRealDistribution
{
    double density(final double[] p0);
    
    void reseedRandomGenerator(final long p0);
    
    int getDimension();
    
    double[] sample();
    
    double[][] sample(final int p0) throws NotStrictlyPositiveException;
}
