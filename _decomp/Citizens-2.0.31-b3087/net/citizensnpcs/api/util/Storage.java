// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

public interface Storage
{
    DataKey getKey(final String p0);
    
    boolean load();
    
    void save();
}
