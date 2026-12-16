// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import javax.annotation.Nullable;
import java.lang.annotation.Annotation;

final class NullAnnotationWrapper implements AnnotationWrapper
{
    private static final NullAnnotationWrapper INSTANCE;
    
    static NullAnnotationWrapper getInstance() {
        return NullAnnotationWrapper.INSTANCE;
    }
    
    private NullAnnotationWrapper() {
    }
    
    @Nullable
    @Override
    public Annotation getAnnotation() {
        return null;
    }
    
    @Nullable
    @Override
    public Class<? extends Annotation> getAnnotationType() {
        return null;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
    
    static {
        INSTANCE = new NullAnnotationWrapper();
    }
}
