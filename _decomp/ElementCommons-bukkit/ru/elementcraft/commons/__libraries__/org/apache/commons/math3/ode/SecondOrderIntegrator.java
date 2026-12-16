// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalStateException;

public interface SecondOrderIntegrator extends ODEIntegrator
{
    void integrate(final SecondOrderDifferentialEquations p0, final double p1, final double[] p2, final double[] p3, final double p4, final double[] p5, final double[] p6) throws MathIllegalStateException, MathIllegalArgumentException;
}
