// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.leangen.geantyref;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Objects;
import java.lang.annotation.Annotation;
import java.util.Map;
import java.lang.reflect.Type;
import java.lang.reflect.AnnotatedType;

class AnnotatedTypeImpl implements AnnotatedType
{
    protected Type type;
    protected Map<Class<? extends Annotation>, Annotation> annotations;
    
    AnnotatedTypeImpl(final Type type) {
        this(type, new Annotation[0]);
    }
    
    AnnotatedTypeImpl(final Type type, final Annotation[] annotations) {
        this.type = Objects.requireNonNull(type);
        this.annotations = this.toMap(annotations);
    }
    
    @Override
    public Type getType() {
        return this.type;
    }
    
    @Override
    public <T extends Annotation> T getAnnotation(final Class<T> annotationClass) {
        return (T)this.annotations.get(annotationClass);
    }
    
    @Override
    public Annotation[] getAnnotations() {
        return this.annotations.values().toArray(new Annotation[0]);
    }
    
    @Override
    public Annotation[] getDeclaredAnnotations() {
        return this.getAnnotations();
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnotatedType)) {
            return false;
        }
        final AnnotatedType that = (AnnotatedType)other;
        return this.getType().equals(that.getType()) && Arrays.equals(this.getAnnotations(), that.getAnnotations());
    }
    
    @Override
    public int hashCode() {
        return 127 * this.getType().hashCode() ^ Arrays.hashCode(this.getAnnotations());
    }
    
    @Override
    public String toString() {
        return this.annotationsString() + GenericTypeReflector.getTypeName(this.type);
    }
    
    String annotationsString() {
        return this.annotations.isEmpty() ? "" : (this.annotations.values().stream().map((Function<? super Annotation, ?>)Annotation::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(", ")) + " ");
    }
    
    String typesString(final AnnotatedType[] types) {
        return Arrays.stream(types).map((Function<? super AnnotatedType, ?>)Object::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
    }
    
    protected Map<Class<? extends Annotation>, Annotation> toMap(final Annotation[] annotations) {
        final Map<Class<? extends Annotation>, Annotation> map = new LinkedHashMap<Class<? extends Annotation>, Annotation>();
        for (final Annotation annotation : annotations) {
            map.put(annotation.annotationType(), annotation);
        }
        return Collections.unmodifiableMap((Map<? extends Class<? extends Annotation>, ? extends Annotation>)map);
    }
}
