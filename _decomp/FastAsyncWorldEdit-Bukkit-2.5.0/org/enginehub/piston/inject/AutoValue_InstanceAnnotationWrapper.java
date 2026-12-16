// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import javax.annotation.Nonnull;
import java.lang.annotation.Annotation;

final class AutoValue_InstanceAnnotationWrapper extends InstanceAnnotationWrapper
{
    private final Annotation annotation;
    
    AutoValue_InstanceAnnotationWrapper(final Annotation annotation) {
        if (annotation == null) {
            throw new NullPointerException("Null annotation");
        }
        this.annotation = annotation;
    }
    
    @Nonnull
    @Override
    public Annotation getAnnotation() {
        return this.annotation;
    }
    
    @Override
    public String toString() {
        return "InstanceAnnotationWrapper{annotation=" + this.annotation + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof InstanceAnnotationWrapper) {
            final InstanceAnnotationWrapper that = (InstanceAnnotationWrapper)o;
            return this.annotation.equals(that.getAnnotation());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.annotation.hashCode();
        return h$;
    }
}
