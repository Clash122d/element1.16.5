// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.AnnotationReader;
import java.lang.reflect.AnnotatedElement;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.MetadataProvider;

public final class JavaMetadataProvider implements MetadataProvider
{
    @Override
    public Map<Object, Object> getDefaults() {
        return Collections.emptyMap();
    }
    
    @Override
    public AnnotationReader getAnnotationReader(final AnnotatedElement annotatedElement) {
        return new JavaAnnotationReader(annotatedElement);
    }
    
    @Override
    public void reset() {
    }
}
