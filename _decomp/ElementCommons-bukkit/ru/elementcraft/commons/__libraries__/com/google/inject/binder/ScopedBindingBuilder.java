// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.binder;

import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import java.lang.annotation.Annotation;

public interface ScopedBindingBuilder
{
    void in(final Class<? extends Annotation> scopeAnnotation);
    
    void in(final Scope scope);
    
    void asEagerSingleton();
}
