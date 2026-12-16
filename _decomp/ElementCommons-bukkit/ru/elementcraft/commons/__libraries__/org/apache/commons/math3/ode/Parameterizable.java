// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ode;

import java.util.Collection;

public interface Parameterizable
{
    Collection<String> getParametersNames();
    
    boolean isSupported(final String p0);
}
