// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection;

import java.lang.reflect.AnnotatedElement;
import java.util.Map;

public interface MetadataProvider
{
    Map<Object, Object> getDefaults();
    
    AnnotationReader getAnnotationReader(final AnnotatedElement p0);
    
    default void reset() {
    }
}
