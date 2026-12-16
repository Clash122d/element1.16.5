// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config;

public interface ConfigIncludeContext
{
    ConfigParseable relativeTo(final String p0);
    
    ConfigParseOptions parseOptions();
    
    ConfigIncludeContext setParseOptions(final ConfigParseOptions p0);
}
