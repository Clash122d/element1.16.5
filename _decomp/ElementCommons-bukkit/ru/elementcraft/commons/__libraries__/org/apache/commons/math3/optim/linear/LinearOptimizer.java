// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.linear;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.TooManyIterationsException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.PointValuePair;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.ConvergenceChecker;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.nonlinear.scalar.MultivariateOptimizer;

public abstract class LinearOptimizer extends MultivariateOptimizer
{
    private LinearObjectiveFunction function;
    private Collection<LinearConstraint> linearConstraints;
    private boolean nonNegative;
    
    protected LinearOptimizer() {
        super(null);
    }
    
    protected boolean isRestrictedToNonNegative() {
        return this.nonNegative;
    }
    
    protected LinearObjectiveFunction getFunction() {
        return this.function;
    }
    
    protected Collection<LinearConstraint> getConstraints() {
        return Collections.unmodifiableCollection((Collection<? extends LinearConstraint>)this.linearConstraints);
    }
    
    @Override
    public PointValuePair optimize(final OptimizationData... optData) throws TooManyIterationsException {
        return super.optimize(optData);
    }
    
    @Override
    protected void parseOptimizationData(final OptimizationData... optData) {
        super.parseOptimizationData(optData);
        for (final OptimizationData data : optData) {
            if (data instanceof LinearObjectiveFunction) {
                this.function = (LinearObjectiveFunction)data;
            }
            else if (data instanceof LinearConstraintSet) {
                this.linearConstraints = ((LinearConstraintSet)data).getConstraints();
            }
            else if (data instanceof NonNegativeConstraint) {
                this.nonNegative = ((NonNegativeConstraint)data).isRestrictedToNonNegative();
            }
        }
    }
}
