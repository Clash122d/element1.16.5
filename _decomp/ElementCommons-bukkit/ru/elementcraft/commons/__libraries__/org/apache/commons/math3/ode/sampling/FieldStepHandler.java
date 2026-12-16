// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode.sampling;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MaxCountExceededException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode.FieldODEStateAndDerivative;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.RealFieldElement;

public interface FieldStepHandler<T extends RealFieldElement<T>>
{
    void init(final FieldODEStateAndDerivative<T> p0, final T p1);
    
    void handleStep(final FieldStepInterpolator<T> p0, final boolean p1) throws MaxCountExceededException;
}
