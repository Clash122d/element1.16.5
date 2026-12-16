// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.general;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.TooManyEvaluationsException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.differentiation.GradientFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.InitialGuess;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.OptimizationData;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.GoalType;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.PointValuePair;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.ConvergenceChecker;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateVectorFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.differentiation.MultivariateDifferentiableFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.direct.BaseAbstractMultivariateOptimizer;

@Deprecated
public abstract class AbstractDifferentiableOptimizer extends BaseAbstractMultivariateOptimizer<MultivariateDifferentiableFunction>
{
    private MultivariateVectorFunction gradient;
    
    protected AbstractDifferentiableOptimizer(final ConvergenceChecker<PointValuePair> checker) {
        super(checker);
    }
    
    protected double[] computeObjectiveGradient(final double[] evaluationPoint) {
        return this.gradient.value(evaluationPoint);
    }
    
    @Deprecated
    @Override
    protected PointValuePair optimizeInternal(final int maxEval, final MultivariateDifferentiableFunction f, final GoalType goalType, final double[] startPoint) {
        return this.optimizeInternal(maxEval, f, goalType, new InitialGuess(startPoint));
    }
    
    @Override
    protected PointValuePair optimizeInternal(final int maxEval, final MultivariateDifferentiableFunction f, final GoalType goalType, final OptimizationData... optData) {
        this.gradient = new GradientFunction(f);
        return super.optimizeInternal(maxEval, f, goalType, optData);
    }
}
