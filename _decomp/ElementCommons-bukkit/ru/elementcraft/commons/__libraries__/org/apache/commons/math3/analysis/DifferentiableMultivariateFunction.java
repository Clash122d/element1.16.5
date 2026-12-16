// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis;

@Deprecated
public interface DifferentiableMultivariateFunction extends MultivariateFunction
{
    MultivariateFunction partialDerivative(final int p0);
    
    MultivariateVectorFunction gradient();
}
