// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.nonlinear.vector;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateVectorFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

@Deprecated
public class ModelFunction implements OptimizationData
{
    private final MultivariateVectorFunction model;
    
    public ModelFunction(final MultivariateVectorFunction m) {
        this.model = m;
    }
    
    public MultivariateVectorFunction getModelFunction() {
        return this.model;
    }
}
