// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.nonlinear.vector;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.TooManyEvaluationsException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.ConvergenceChecker;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateVectorFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealMatrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.PointVectorValuePair;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.BaseMultivariateOptimizer;

@Deprecated
public abstract class MultivariateVectorOptimizer extends BaseMultivariateOptimizer<PointVectorValuePair>
{
    private double[] target;
    private RealMatrix weightMatrix;
    private MultivariateVectorFunction model;
    
    protected MultivariateVectorOptimizer(final ConvergenceChecker<PointVectorValuePair> checker) {
        super(checker);
    }
    
    protected double[] computeObjectiveValue(final double[] params) {
        super.incrementEvaluationCount();
        return this.model.value(params);
    }
    
    @Override
    public PointVectorValuePair optimize(final OptimizationData... optData) throws TooManyEvaluationsException, DimensionMismatchException {
        return super.optimize(optData);
    }
    
    public RealMatrix getWeight() {
        return this.weightMatrix.copy();
    }
    
    public double[] getTarget() {
        return this.target.clone();
    }
    
    public int getTargetSize() {
        return this.target.length;
    }
    
    @Override
    protected void parseOptimizationData(final OptimizationData... optData) {
        super.parseOptimizationData(optData);
        for (final OptimizationData data : optData) {
            if (data instanceof ModelFunction) {
                this.model = ((ModelFunction)data).getModelFunction();
            }
            else if (data instanceof Target) {
                this.target = ((Target)data).getTarget();
            }
            else if (data instanceof Weight) {
                this.weightMatrix = ((Weight)data).getWeight();
            }
        }
        this.checkParameters();
    }
    
    private void checkParameters() {
        if (this.target.length != this.weightMatrix.getColumnDimension()) {
            throw new DimensionMismatchException(this.target.length, this.weightMatrix.getColumnDimension());
        }
    }
}
