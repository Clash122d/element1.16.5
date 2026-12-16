// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner;

public interface Resource
{
    String getLocation();
    
    String getLocationOnDisk();
    
    String loadAsString(final String p0);
    
    byte[] loadAsBytes();
    
    String getFilename();
}
