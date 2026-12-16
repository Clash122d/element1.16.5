// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;

public final class InternalClassesToSkipSources
{
    private InternalClassesToSkipSources() {
    }
    
    public static ImmutableSet<Class<?>> classesToSkipSources() {
        return (ImmutableSet<Class<?>>)ImmutableSet.of(RealMapBinder.class, (Class<RealMapBinder>)RealMapBinder.MultimapBinder.class, (Class<RealMapBinder>)RealMultibinder.class, (Class<RealMapBinder>)RealOptionalBinder.class, (Class<RealMapBinder>)ProviderMethodsModule.class);
    }
}
