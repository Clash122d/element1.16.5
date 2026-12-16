// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.nonlinear.vector;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateMatrixFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

@Deprecated
public class ModelFunctionJacobian implements OptimizationData
{
    private final MultivariateMatrixFunction jacobian;
    
    public ModelFunctionJacobian(final MultivariateMatrixFunction j) {
        this.jacobian = j;
    }
    
    public MultivariateMatrixFunction getModelFunctionJacobian() {
        return this.jacobian;
    }
}
