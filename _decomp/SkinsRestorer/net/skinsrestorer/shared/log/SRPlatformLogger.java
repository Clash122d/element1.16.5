// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.log;

public interface SRPlatformLogger
{
    void log(final SRLogLevel level, final String message);
    
    void log(final SRLogLevel level, final String message, final Throwable throwable);
}
