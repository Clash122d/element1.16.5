// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import java.lang.reflect.Method;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import java.lang.annotation.Annotation;
import com.google.common.reflect.TypeToken;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class Key<T>
{
    public static <T> Key<T> of(final Class<T> clazz) {
        return of((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz));
    }
    
    public static <T> Key<T> of(final TypeToken<T> typeToken) {
        return of(typeToken, NullAnnotationWrapper.getInstance());
    }
    
    public static <T> Key<T> of(final Class<T> clazz, @Nullable final Annotation annotation) {
        return of((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz), annotation);
    }
    
    public static <T> Key<T> of(final Class<T> clazz, @Nullable final Class<? extends Annotation> annotation) {
        return of((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz), annotation);
    }
    
    public static <T> Key<T> of(final TypeToken<T> typeToken, @Nullable final Annotation annotation) {
        return of(typeToken, strategyFor(annotation));
    }
    
    public static <T> Key<T> of(final TypeToken<T> typeToken, @Nullable final Class<? extends Annotation> annotation) {
        return of(typeToken, strategyFor(annotation));
    }
    
    private static <T> Key<T> of(final TypeToken<T> typeToken, final AnnotationWrapper annotationWrapper) {
        return new AutoValue_Key<T>((com.google.common.reflect.TypeToken<T>)typeToken.wrap(), annotationWrapper);
    }
    
    private static AnnotationWrapper strategyFor(@Nullable final Annotation annotation) {
        if (annotation == null) {
            return NullAnnotationWrapper.getInstance();
        }
        validateAnnotationType(annotation.annotationType());
        if (annotation.annotationType().getDeclaredMethods().length == 0) {
            return TypeAnnotationWrapper.from(annotation.annotationType());
        }
        return InstanceAnnotationWrapper.from(annotation);
    }
    
    private static AnnotationWrapper strategyFor(@Nullable final Class<? extends Annotation> annotationType) {
        if (annotationType == null) {
            return NullAnnotationWrapper.getInstance();
        }
        validateAnnotationType(annotationType);
        if (annotationType.getDeclaredMethods().length > 0 && Stream.of(annotationType.getDeclaredMethods()).map((Function<? super Method, ?>)Method::getDefaultValue).allMatch(Objects::nonNull)) {
            return strategyFor(Annotations.allDefaultsAnnotation(annotationType));
        }
        return TypeAnnotationWrapper.from(annotationType);
    }
    
    private static void validateAnnotationType(final Class<? extends Annotation> annotationType) {
        final Retention retention = annotationType.getAnnotation(Retention.class);
        Preconditions.checkArgument(retention != null && retention.value() == RetentionPolicy.RUNTIME, "Annotation type %s is not retained at runtime.", (Object)annotationType);
        final InjectAnnotation injectAnnotation = annotationType.getAnnotation(InjectAnnotation.class);
        Preconditions.checkArgument(injectAnnotation != null, "Annotation type %s is not an inject annotation", (Object)annotationType);
    }
    
    public abstract TypeToken<T> getTypeToken();
    
    abstract AnnotationWrapper getAnnotationWrapper();
    
    @Nullable
    public final Annotation getAnnotation() {
        return this.getAnnotationWrapper().getAnnotation();
    }
    
    @Nullable
    public final Class<? extends Annotation> getAnnotationType() {
        return this.getAnnotationWrapper().getAnnotationType();
    }
    
    @Override
    public final String toString() {
        return MoreObjects.toStringHelper((Class)Key.class).add("type", (Object)this.getTypeToken()).add("annotationWrapper", (Object)this.getAnnotationWrapper()).toString();
    }
}
