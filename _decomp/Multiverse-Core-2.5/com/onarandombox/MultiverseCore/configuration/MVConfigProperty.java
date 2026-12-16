// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.configuration;

@Deprecated
public interface MVConfigProperty<T>
{
    String getName();
    
    T getValue();
    
    String toString();
    
    String getHelp();
    
    boolean setValue(final T p0);
    
    boolean parseValue(final String p0);
    
    String getConfigNode();
}
