// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NoBracketingException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MaxCountExceededException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NumberIsTooSmallException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;

public interface FirstOrderIntegrator extends ODEIntegrator
{
    double integrate(final FirstOrderDifferentialEquations p0, final double p1, final double[] p2, final double p3, final double[] p4) throws DimensionMismatchException, NumberIsTooSmallException, MaxCountExceededException, NoBracketingException;
}
