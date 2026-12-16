// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import java.lang.annotation.Annotation;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ModuleAnnotatedMethodScanner;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;

@Deprecated
public class MultibindingsScanner
{
    private MultibindingsScanner() {
    }
    
    @Deprecated
    public static Module asModule() {
        return Modules.EMPTY_MODULE;
    }
    
    @Deprecated
    public static ModuleAnnotatedMethodScanner scanner() {
        return new ModuleAnnotatedMethodScanner() {
            @Override
            public Set<? extends Class<? extends Annotation>> annotationClasses() {
                return (Set<? extends Class<? extends Annotation>>)ImmutableSet.of();
            }
            
            @Override
            public <T> Key<T> prepareMethod(final Binder binder, final Annotation annotation, final Key<T> key, final InjectionPoint injectionPoint) {
                throw new IllegalStateException("Unexpected annotation: " + annotation);
            }
        };
    }
}
