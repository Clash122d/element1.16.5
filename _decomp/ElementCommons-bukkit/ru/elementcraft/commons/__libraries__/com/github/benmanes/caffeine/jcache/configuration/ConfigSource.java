// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.configuration;

import ru.elementcraft.commons.__libraries__.com.typesafe.config.Config;
import java.net.URI;

@FunctionalInterface
public interface ConfigSource
{
    Config get(final URI p0, final ClassLoader p1);
}
