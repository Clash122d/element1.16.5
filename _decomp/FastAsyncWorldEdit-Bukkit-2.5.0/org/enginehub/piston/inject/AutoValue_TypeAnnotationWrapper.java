// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import javax.annotation.Nonnull;
import java.lang.annotation.Annotation;

final class AutoValue_TypeAnnotationWrapper extends TypeAnnotationWrapper
{
    private final Class<? extends Annotation> annotationType;
    
    AutoValue_TypeAnnotationWrapper(final Class<? extends Annotation> annotationType) {
        if (annotationType == null) {
            throw new NullPointerException("Null annotationType");
        }
        this.annotationType = annotationType;
    }
    
    @Nonnull
    @Override
    public Class<? extends Annotation> getAnnotationType() {
        return this.annotationType;
    }
    
    @Override
    public String toString() {
        return "TypeAnnotationWrapper{annotationType=" + this.annotationType + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TypeAnnotationWrapper) {
            final TypeAnnotationWrapper that = (TypeAnnotationWrapper)o;
            return this.annotationType.equals(that.getAnnotationType());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.annotationType.hashCode();
        return h$;
    }
}
