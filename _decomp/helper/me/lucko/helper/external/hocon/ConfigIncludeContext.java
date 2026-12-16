// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon;

public interface ConfigIncludeContext
{
    ConfigParseable relativeTo(final String p0);
    
    ConfigParseOptions parseOptions();
    
    ConfigIncludeContext setParseOptions(final ConfigParseOptions p0);
}
