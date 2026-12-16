// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import javax.annotation.Nonnull;
import java.lang.annotation.Annotation;
import com.google.auto.value.AutoValue;

@AutoValue
abstract class InstanceAnnotationWrapper implements AnnotationWrapper
{
    static InstanceAnnotationWrapper from(final Annotation annotationInstance) {
        return new AutoValue_InstanceAnnotationWrapper(annotationInstance);
    }
    
    @Nonnull
    @Override
    public abstract Annotation getAnnotation();
    
    @Override
    public final Class<? extends Annotation> getAnnotationType() {
        return this.getAnnotation().annotationType();
    }
}
