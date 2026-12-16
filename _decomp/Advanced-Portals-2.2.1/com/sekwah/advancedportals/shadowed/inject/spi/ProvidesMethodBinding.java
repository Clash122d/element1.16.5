// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.inject.Key;
import java.lang.reflect.Method;

public interface ProvidesMethodBinding<T> extends HasDependencies
{
    Method getMethod();
    
    Object getEnclosingInstance();
    
    Key<T> getKey();
    
    Annotation getAnnotation();
}
