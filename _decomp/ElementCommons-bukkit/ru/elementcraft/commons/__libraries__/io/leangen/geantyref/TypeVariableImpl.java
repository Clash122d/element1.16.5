// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Objects;
import java.lang.reflect.AnnotatedType;
import java.lang.annotation.Annotation;
import java.util.Map;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.GenericDeclaration;

public class TypeVariableImpl<D extends GenericDeclaration> implements TypeVariable<D>
{
    private final Map<Class<? extends Annotation>, Annotation> annotations;
    private final D genericDeclaration;
    private final String name;
    private final AnnotatedType[] bounds;
    
    TypeVariableImpl(final TypeVariable<D> variable, final AnnotatedType[] bounds) {
        this(variable, variable.getAnnotations(), bounds);
    }
    
    TypeVariableImpl(final TypeVariable<D> variable, final Annotation[] annotations, final AnnotatedType[] bounds) {
        Objects.requireNonNull(variable);
        this.genericDeclaration = variable.getGenericDeclaration();
        this.name = variable.getName();
        this.annotations = new HashMap<Class<? extends Annotation>, Annotation>();
        for (final Annotation annotation : annotations) {
            this.annotations.put(annotation.annotationType(), annotation);
        }
        if (bounds == null || bounds.length == 0) {
            throw new IllegalArgumentException("There must be at least one bound. For an unbound variable, the bound must be Object");
        }
        this.bounds = bounds;
    }
    
    private static AnnotatedType[] annotateBounds(final Type[] bounds) {
        if (bounds == null || bounds.length == 0) {
            throw new IllegalArgumentException("There must be at least one bound. For an unbound variable, the bound must be Object");
        }
        return Arrays.stream(bounds).map((Function<? super Type, ?>)GenericTypeReflector::annotate).toArray(AnnotatedType[]::new);
    }
    
    @Override
    public Type[] getBounds() {
        return Arrays.stream(this.bounds).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new);
    }
    
    @Override
    public D getGenericDeclaration() {
        return this.genericDeclaration;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public AnnotatedType[] getAnnotatedBounds() {
        return this.bounds;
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
        if (other instanceof TypeVariable) {
            final TypeVariable that = (TypeVariable)other;
            return Objects.equals(this.genericDeclaration, that.getGenericDeclaration()) && Objects.equals(this.name, that.getName());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.genericDeclaration.hashCode() ^ this.name.hashCode();
    }
    
    @Override
    public String toString() {
        return this.annotationsString() + this.getName();
    }
    
    private String annotationsString() {
        return this.annotations.isEmpty() ? "" : (this.annotations.values().stream().map((Function<? super Annotation, ?>)Annotation::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(", ")) + " ");
    }
}
