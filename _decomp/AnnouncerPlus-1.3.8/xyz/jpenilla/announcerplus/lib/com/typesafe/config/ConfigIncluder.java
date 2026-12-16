// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config;

public interface ConfigIncluder
{
    ConfigIncluder withFallback(final ConfigIncluder p0);
    
    ConfigObject include(final ConfigIncludeContext p0, final String p1);
}
