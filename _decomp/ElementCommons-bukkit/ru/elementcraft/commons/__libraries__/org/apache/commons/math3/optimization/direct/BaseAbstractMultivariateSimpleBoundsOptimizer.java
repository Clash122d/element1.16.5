// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.direct;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.SimpleBounds;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.InitialGuess;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.OptimizationData;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.GoalType;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.PointValuePair;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.ConvergenceChecker;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.BaseMultivariateSimpleBoundsOptimizer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.BaseMultivariateOptimizer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateFunction;

@Deprecated
public abstract class BaseAbstractMultivariateSimpleBoundsOptimizer<FUNC extends MultivariateFunction> extends BaseAbstractMultivariateOptimizer<FUNC> implements BaseMultivariateOptimizer<FUNC>, BaseMultivariateSimpleBoundsOptimizer<FUNC>
{
    @Deprecated
    protected BaseAbstractMultivariateSimpleBoundsOptimizer() {
    }
    
    protected BaseAbstractMultivariateSimpleBoundsOptimizer(final ConvergenceChecker<PointValuePair> checker) {
        super(checker);
    }
    
    @Override
    public PointValuePair optimize(final int maxEval, final FUNC f, final GoalType goalType, final double[] startPoint) {
        return super.optimizeInternal(maxEval, f, goalType, new InitialGuess(startPoint));
    }
    
    public PointValuePair optimize(final int maxEval, final FUNC f, final GoalType goalType, final double[] startPoint, final double[] lower, final double[] upper) {
        return super.optimizeInternal(maxEval, f, goalType, new InitialGuess(startPoint), new SimpleBounds(lower, upper));
    }
}
