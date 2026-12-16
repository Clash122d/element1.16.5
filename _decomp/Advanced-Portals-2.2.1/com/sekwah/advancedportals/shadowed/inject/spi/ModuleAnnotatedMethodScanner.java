// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import java.lang.annotation.Annotation;
import java.util.Set;

public abstract class ModuleAnnotatedMethodScanner
{
    public abstract Set<? extends Class<? extends Annotation>> annotationClasses();
    
    public abstract <T> Key<T> prepareMethod(final Binder p0, final Annotation p1, final Key<T> p2, final InjectionPoint p3);
}
