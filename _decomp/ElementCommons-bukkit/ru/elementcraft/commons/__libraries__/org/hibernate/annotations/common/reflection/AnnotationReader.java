// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection;

import java.lang.annotation.Annotation;

public interface AnnotationReader
{
     <T extends Annotation> T getAnnotation(final Class<T> p0);
    
     <T extends Annotation> boolean isAnnotationPresent(final Class<T> p0);
    
    Annotation[] getAnnotations();
}
