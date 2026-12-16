// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.scripting;

public interface Script
{
     <T> T convertToInterface(final Object p0, final Class<T> p1);
    
    Object getAttribute(final String p0);
    
    Object invoke(final Object p0, final String p1, final Object... p2);
    
    Object invoke(final String p0, final Object... p1);
    
    void setAttribute(final String p0, final Object p1);
}
