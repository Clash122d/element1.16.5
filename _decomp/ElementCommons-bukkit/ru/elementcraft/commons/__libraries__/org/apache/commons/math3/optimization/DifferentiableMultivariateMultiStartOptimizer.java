// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.random.RandomVectorGenerator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.DifferentiableMultivariateFunction;

@Deprecated
public class DifferentiableMultivariateMultiStartOptimizer extends BaseMultivariateMultiStartOptimizer<DifferentiableMultivariateFunction> implements DifferentiableMultivariateOptimizer
{
    public DifferentiableMultivariateMultiStartOptimizer(final DifferentiableMultivariateOptimizer optimizer, final int starts, final RandomVectorGenerator generator) {
        super(optimizer, starts, generator);
    }
}
