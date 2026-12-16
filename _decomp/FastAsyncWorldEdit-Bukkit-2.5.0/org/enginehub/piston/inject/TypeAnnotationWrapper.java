// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.lang.annotation.Annotation;
import com.google.auto.value.AutoValue;

@AutoValue
abstract class TypeAnnotationWrapper implements AnnotationWrapper
{
    static TypeAnnotationWrapper from(final Class<? extends Annotation> annotationType) {
        return new AutoValue_TypeAnnotationWrapper(annotationType);
    }
    
    @Nonnull
    @Override
    public abstract Class<? extends Annotation> getAnnotationType();
    
    @Nullable
    @Override
    public final Annotation getAnnotation() {
        return null;
    }
}
