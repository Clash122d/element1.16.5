// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode;

public interface ParameterizedODE extends Parameterizable
{
    double getParameter(final String p0) throws UnknownParameterException;
    
    void setParameter(final String p0, final double p1) throws UnknownParameterException;
}
