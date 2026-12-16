// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon;

public interface ConfigResolver
{
    ConfigValue lookup(final String p0);
    
    ConfigResolver withFallback(final ConfigResolver p0);
}
