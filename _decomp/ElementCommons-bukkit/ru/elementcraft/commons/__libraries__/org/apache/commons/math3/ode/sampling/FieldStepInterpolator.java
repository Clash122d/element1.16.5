// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode.sampling;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode.FieldODEStateAndDerivative;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.RealFieldElement;

public interface FieldStepInterpolator<T extends RealFieldElement<T>>
{
    FieldODEStateAndDerivative<T> getPreviousState();
    
    FieldODEStateAndDerivative<T> getCurrentState();
    
    FieldODEStateAndDerivative<T> getInterpolatedState(final T p0);
    
    boolean isForward();
}
