// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.configuration;

import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Factory;

@FunctionalInterface
public interface FactoryCreator
{
     <T> Factory<T> factoryOf(final String p0);
}
