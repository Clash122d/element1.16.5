// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging;

public interface Log
{
    void debug(final String p0);
    
    void info(final String p0);
    
    void warn(final String p0);
    
    void error(final String p0);
    
    void error(final String p0, final Exception p1);
}
