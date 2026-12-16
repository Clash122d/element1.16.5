// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public final class MethodParameterInfo implements Declaration
{
    private final MethodInfo method;
    private final short position;
    
    MethodParameterInfo(final MethodInfo method, final short position) {
        this.method = method;
        this.position = position;
    }
    
    public static MethodParameterInfo create(final MethodInfo method, final short parameter) {
        return new MethodParameterInfo(method, parameter);
    }
    
    public final MethodInfo method() {
        return this.method;
    }
    
    public final short position() {
        return this.position;
    }
    
    public final String name() {
        return this.method.parameterName(this.position);
    }
    
    public final Type type() {
        return this.method.parameterType(this.position);
    }
    
    private boolean targetsThis(final AnnotationInstance annotation) {
        return annotation.target().kind() == AnnotationTarget.Kind.METHOD_PARAMETER && annotation.target().asMethodParameter().position == this.position;
    }
    
    private boolean targetsThisOrNested(final AnnotationInstance annotation) {
        return this.targetsThis(annotation) || (annotation.target().kind() == AnnotationTarget.Kind.TYPE && annotation.target().asType().usage() == TypeTarget.Usage.METHOD_PARAMETER && annotation.target().asType().asMethodParameterType().position() == this.position);
    }
    
    @Override
    public boolean hasAnnotation(final DotName name) {
        return this.annotation(name) != null;
    }
    
    @Override
    public AnnotationInstance annotation(final DotName name) {
        for (final AnnotationInstance instance : this.method.methodInternal().annotationArray()) {
            if (this.targetsThisOrNested(instance) && instance.name().equals(name)) {
                return instance;
            }
        }
        return null;
    }
    
    @Override
    public List<AnnotationInstance> annotations(final DotName name) {
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        for (final AnnotationInstance instance : this.method.methodInternal().annotationArray()) {
            if (this.targetsThisOrNested(instance) && instance.name().equals(name)) {
                instances.add(instance);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    @Override
    public List<AnnotationInstance> annotationsWithRepeatable(final DotName name, final IndexView index) {
        if (index == null) {
            throw new IllegalArgumentException("Index must not be null");
        }
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>(this.annotations(name));
        final ClassInfo annotationClass = index.getClassByName(name);
        if (annotationClass == null) {
            throw new IllegalArgumentException("Index does not contain the annotation definition: " + name);
        }
        if (!annotationClass.isAnnotation()) {
            throw new IllegalArgumentException("Not an annotation type: " + annotationClass);
        }
        final AnnotationInstance repeatable = annotationClass.declaredAnnotation(DotName.REPEATABLE_NAME);
        if (repeatable != null) {
            final Type containingType = repeatable.value().asClass();
            for (final AnnotationInstance container : this.annotations(containingType.name())) {
                for (final AnnotationInstance nestedInstance : container.value().asNestedArray()) {
                    instances.add(AnnotationInstance.create(nestedInstance, container.target()));
                }
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    @Override
    public List<AnnotationInstance> annotations() {
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        for (final AnnotationInstance instance : this.method.methodInternal().annotationArray()) {
            if (this.targetsThisOrNested(instance)) {
                instances.add(instance);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    @Override
    public boolean hasDeclaredAnnotation(final DotName name) {
        return this.declaredAnnotation(name) != null;
    }
    
    @Override
    public AnnotationInstance declaredAnnotation(final DotName name) {
        for (final AnnotationInstance instance : this.method.methodInternal().annotationArray()) {
            if (this.targetsThis(instance) && instance.name().equals(name)) {
                return instance;
            }
        }
        return null;
    }
    
    @Override
    public List<AnnotationInstance> declaredAnnotationsWithRepeatable(final DotName name, final IndexView index) {
        if (index == null) {
            throw new IllegalArgumentException("Index must not be null");
        }
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        final AnnotationInstance declaredInstance = this.declaredAnnotation(name);
        if (declaredInstance != null) {
            instances.add(declaredInstance);
        }
        final ClassInfo annotationClass = index.getClassByName(name);
        if (annotationClass == null) {
            throw new IllegalArgumentException("Index does not contain the annotation definition: " + name);
        }
        if (!annotationClass.isAnnotation()) {
            throw new IllegalArgumentException("Not an annotation type: " + annotationClass);
        }
        final AnnotationInstance repeatable = annotationClass.declaredAnnotation(DotName.REPEATABLE_NAME);
        if (repeatable != null) {
            final Type containingType = repeatable.value().asClass();
            final AnnotationInstance container = this.declaredAnnotation(containingType.name());
            if (container != null) {
                for (final AnnotationInstance nestedInstance : container.value().asNestedArray()) {
                    instances.add(AnnotationInstance.create(nestedInstance, container.target()));
                }
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    @Override
    public List<AnnotationInstance> declaredAnnotations() {
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        for (final AnnotationInstance instance : this.method.methodInternal().annotationArray()) {
            if (this.targetsThis(instance)) {
                instances.add(instance);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    @Override
    public String toString() {
        return this.method + " #" + this.position;
    }
    
    @Override
    public final ClassInfo asClass() {
        throw new IllegalArgumentException("Not a class");
    }
    
    @Override
    public final FieldInfo asField() {
        throw new IllegalArgumentException("Not a field");
    }
    
    @Override
    public final MethodInfo asMethod() {
        throw new IllegalArgumentException("Not a method");
    }
    
    @Override
    public final MethodParameterInfo asMethodParameter() {
        return this;
    }
    
    @Override
    public final TypeTarget asType() {
        throw new IllegalArgumentException("Not a type");
    }
    
    @Override
    public final RecordComponentInfo asRecordComponent() {
        throw new IllegalArgumentException("Not a record component");
    }
    
    @Override
    public AnnotationTarget.Kind kind() {
        return AnnotationTarget.Kind.METHOD_PARAMETER;
    }
    
    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + this.method.hashCode();
        result = 31 * result + this.position;
        return result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MethodParameterInfo other = (MethodParameterInfo)o;
        return this.method.equals(other.method) && this.position == other.position;
    }
}
