// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.configuration;

@Deprecated
public interface MVActiveConfigProperty<T> extends MVConfigProperty<T>
{
    String getMethod();
    
    void setMethod(final String p0);
    
    Class<?> getPropertyClass();
}
