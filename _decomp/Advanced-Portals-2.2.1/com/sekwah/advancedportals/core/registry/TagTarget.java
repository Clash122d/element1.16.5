// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.registry;

public interface TagTarget
{
    String[] getArgValues(final String p0);
    
    void setArgValues(final String p0, final String[] p1);
    
    void addArg(final String p0, final String p1);
    
    void removeArg(final String p0);
}
