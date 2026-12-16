// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.fitting.leastsquares;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealMatrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.Pair;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealVector;

public interface MultivariateJacobianFunction
{
    Pair<RealVector, RealMatrix> value(final RealVector p0);
}
