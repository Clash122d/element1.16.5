// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.function;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.FunctionUtils;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.FastMath;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;

public class Power implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{
    private final double p;
    
    public Power(final double p) {
        this.p = p;
    }
    
    public double value(final double x) {
        return FastMath.pow(x, this.p);
    }
    
    @Deprecated
    public UnivariateFunction derivative() {
        return FunctionUtils.toDifferentiableUnivariateFunction(this).derivative();
    }
    
    public DerivativeStructure value(final DerivativeStructure t) {
        return t.pow(this.p);
    }
}
