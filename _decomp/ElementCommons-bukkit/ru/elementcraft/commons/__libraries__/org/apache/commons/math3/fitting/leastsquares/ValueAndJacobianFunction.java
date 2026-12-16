// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.fitting.leastsquares;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealMatrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealVector;

public interface ValueAndJacobianFunction extends MultivariateJacobianFunction
{
    RealVector computeValue(final double[] p0);
    
    RealMatrix computeJacobian(final double[] p0);
}
