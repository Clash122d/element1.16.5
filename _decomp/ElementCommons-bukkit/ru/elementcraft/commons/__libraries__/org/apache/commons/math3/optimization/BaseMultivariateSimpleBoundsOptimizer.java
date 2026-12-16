// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateFunction;

@Deprecated
public interface BaseMultivariateSimpleBoundsOptimizer<FUNC extends MultivariateFunction> extends BaseMultivariateOptimizer<FUNC>
{
    PointValuePair optimize(final int p0, final FUNC p1, final GoalType p2, final double[] p3, final double[] p4, final double[] p5);
}
