// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.function;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.FastMath;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;

public class Sinh implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{
    public double value(final double x) {
        return FastMath.sinh(x);
    }
    
    @Deprecated
    public DifferentiableUnivariateFunction derivative() {
        return new Cosh();
    }
    
    public DerivativeStructure value(final DerivativeStructure t) {
        return t.sinh();
    }
}
