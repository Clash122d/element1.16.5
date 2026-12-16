// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config;

public interface ConfigResolver
{
    ConfigValue lookup(final String p0);
    
    ConfigResolver withFallback(final ConfigResolver p0);
}
