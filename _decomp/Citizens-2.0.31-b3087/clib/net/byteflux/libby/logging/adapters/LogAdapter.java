// 
// Decompiled by Procyon v0.6.0
// 

package clib.net.byteflux.libby.logging.adapters;

import clib.net.byteflux.libby.logging.LogLevel;

public interface LogAdapter
{
    void log(final LogLevel level, final String message);
    
    void log(final LogLevel level, final String message, final Throwable throwable);
}
