// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;

public interface BindingScopingVisitor<V>
{
    V visitEagerSingleton();
    
    V visitScope(final Scope scope);
    
    V visitScopeAnnotation(final Class<? extends Annotation> scopeAnnotation);
    
    V visitNoScoping();
}
