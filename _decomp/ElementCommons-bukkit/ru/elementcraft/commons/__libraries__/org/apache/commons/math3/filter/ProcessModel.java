// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealVector;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealMatrix;

public interface ProcessModel
{
    RealMatrix getStateTransitionMatrix();
    
    RealMatrix getControlMatrix();
    
    RealMatrix getProcessNoise();
    
    RealVector getInitialStateEstimate();
    
    RealMatrix getInitialErrorCovariance();
}
