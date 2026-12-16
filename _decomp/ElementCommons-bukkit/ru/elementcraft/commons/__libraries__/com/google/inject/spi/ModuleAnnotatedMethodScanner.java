// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import java.lang.annotation.Annotation;
import java.util.Set;

public abstract class ModuleAnnotatedMethodScanner
{
    public abstract Set<? extends Class<? extends Annotation>> annotationClasses();
    
    public abstract <T> Key<T> prepareMethod(final Binder binder, final Annotation annotation, final Key<T> key, final InjectionPoint injectionPoint);
}
