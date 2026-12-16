// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon;

public interface ConfigParseable
{
    ConfigObject parse(final ConfigParseOptions p0);
    
    ConfigOrigin origin();
    
    ConfigParseOptions options();
}
