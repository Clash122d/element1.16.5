// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.lang.reflect.Method;

public interface ProvidesMethodBinding<T> extends HasDependencies
{
    Method getMethod();
    
    Object getEnclosingInstance();
    
    Key<T> getKey();
    
    Annotation getAnnotation();
}
