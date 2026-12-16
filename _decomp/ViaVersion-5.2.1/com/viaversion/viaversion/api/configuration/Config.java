// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.configuration;

import java.util.Map;

public interface Config
{
    void reload();
    
    void save();
    
    void set(final String p0, final Object p1);
    
    Map<String, Object> getValues();
}
