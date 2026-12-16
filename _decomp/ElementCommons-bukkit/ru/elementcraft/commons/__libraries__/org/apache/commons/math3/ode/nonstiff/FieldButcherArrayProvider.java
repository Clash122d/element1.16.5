// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode.nonstiff;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.RealFieldElement;

public interface FieldButcherArrayProvider<T extends RealFieldElement<T>>
{
    T[] getC();
    
    T[][] getA();
    
    T[] getB();
}
