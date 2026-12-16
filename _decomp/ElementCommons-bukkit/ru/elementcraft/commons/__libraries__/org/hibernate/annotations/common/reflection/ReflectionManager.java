// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection;

import java.util.Map;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public interface ReflectionManager
{
     <T> XClass toXClass(final Class<T> p0);
    
    Class toClass(final XClass p0);
    
    Type toType(final XClass p0);
    
    Method toMethod(final XMethod p0);
    
    XPackage toXPackage(final Package p0);
    
     <T> boolean equals(final XClass p0, final Class<T> p1);
    
    AnnotationReader buildAnnotationReader(final AnnotatedElement p0);
    
    Map getDefaults();
    
    default void reset() {
    }
}
