// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode.events;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode.FieldODEState;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode.FieldODEStateAndDerivative;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.RealFieldElement;

public interface FieldEventHandler<T extends RealFieldElement<T>>
{
    void init(final FieldODEStateAndDerivative<T> p0, final T p1);
    
    T g(final FieldODEStateAndDerivative<T> p0);
    
    Action eventOccurred(final FieldODEStateAndDerivative<T> p0, final boolean p1);
    
    FieldODEState<T> resetState(final FieldODEStateAndDerivative<T> p0);
}
