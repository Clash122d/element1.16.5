// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.stat.regression;

public interface MultipleLinearRegression
{
    double[] estimateRegressionParameters();
    
    double[][] estimateRegressionParametersVariance();
    
    double[] estimateResiduals();
    
    double estimateRegressandVariance();
    
    double[] estimateRegressionParametersStandardErrors();
}
