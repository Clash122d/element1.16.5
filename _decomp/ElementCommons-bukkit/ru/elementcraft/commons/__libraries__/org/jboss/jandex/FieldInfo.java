// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.function.Function;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public final class FieldInfo implements Declaration, Descriptor, GenericSignature
{
    private ClassInfo clazz;
    private FieldInternal internal;
    
    FieldInfo() {
    }
    
    FieldInfo(final ClassInfo clazz, final FieldInternal internal) {
        this.clazz = clazz;
        this.internal = internal;
    }
    
    FieldInfo(final ClassInfo clazz, final byte[] name, final Type type, final short flags) {
        this(clazz, new FieldInternal(name, type, flags));
    }
    
    public static FieldInfo create(final ClassInfo clazz, final String name, final Type type, final short flags) {
        if (clazz == null) {
            throw new IllegalArgumentException("Clazz can't be null");
        }
        if (name == null) {
            throw new IllegalArgumentException("Name can't be null");
        }
        return new FieldInfo(clazz, Utils.toUTF8(name), type, flags);
    }
    
    public final String name() {
        return this.internal.name();
    }
    
    public final ClassInfo declaringClass() {
        return this.clazz;
    }
    
    public final Type type() {
        return this.internal.type();
    }
    
    @Override
    public final AnnotationTarget.Kind kind() {
        return AnnotationTarget.Kind.FIELD;
    }
    
    @Override
    public final boolean hasAnnotation(final DotName name) {
        return this.internal.hasAnnotation(name);
    }
    
    @Override
    public final AnnotationInstance annotation(final DotName name) {
        return this.internal.annotation(name);
    }
    
    @Override
    public final List<AnnotationInstance> annotations(final DotName name) {
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        for (final AnnotationInstance instance : this.internal.annotationArray()) {
            if (instance.name().equals(name)) {
                instances.add(instance);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    @Override
    public final List<AnnotationInstance> annotationsWithRepeatable(final DotName name, final IndexView index) {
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
    public final List<AnnotationInstance> annotations() {
        return this.internal.annotations();
    }
    
    @Override
    public final boolean hasDeclaredAnnotation(final DotName name) {
        return this.declaredAnnotation(name) != null;
    }
    
    @Override
    public final AnnotationInstance declaredAnnotation(final DotName name) {
        for (final AnnotationInstance instance : this.internal.annotationArray()) {
            if (instance.target().kind() == AnnotationTarget.Kind.FIELD && instance.name().equals(name)) {
                return instance;
            }
        }
        return null;
    }
    
    @Override
    public final List<AnnotationInstance> declaredAnnotationsWithRepeatable(final DotName name, final IndexView index) {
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
    public final List<AnnotationInstance> declaredAnnotations() {
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        for (final AnnotationInstance instance : this.internal.annotationArray()) {
            if (instance.target().kind() == AnnotationTarget.Kind.FIELD) {
                instances.add(instance);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    public final boolean isEnumConstant() {
        return this.internal.isEnumConstant();
    }
    
    public final short flags() {
        return this.internal.flags();
    }
    
    public final boolean isSynthetic() {
        return Modifiers.isSynthetic(this.internal.flags());
    }
    
    public int enumConstantOrdinal() {
        return this.clazz.enumConstantOrdinal(this.internal);
    }
    
    @Override
    public boolean requiresGenericSignature() {
        return GenericSignatureReconstruction.requiresGenericSignature(this);
    }
    
    @Override
    public String genericSignature(final Function<String, Type> typeVariableSubstitution) {
        return GenericSignatureReconstruction.reconstructGenericSignature(this, typeVariableSubstitution);
    }
    
    @Override
    public String descriptor(final Function<String, Type> typeVariableSubstitution) {
        return DescriptorReconstruction.fieldDescriptor(this, typeVariableSubstitution);
    }
    
    @Override
    public String toString() {
        return this.internal.toString(this.clazz);
    }
    
    @Override
    public final ClassInfo asClass() {
        throw new IllegalArgumentException("Not a class");
    }
    
    @Override
    public final FieldInfo asField() {
        return this;
    }
    
    @Override
    public final MethodInfo asMethod() {
        throw new IllegalArgumentException("Not a method");
    }
    
    @Override
    public final MethodParameterInfo asMethodParameter() {
        throw new IllegalArgumentException("Not a method parameter");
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
    public int hashCode() {
        int result = 1;
        result = 31 * result + this.clazz.hashCode();
        result = 31 * result + this.internal.hashCode();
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
        final FieldInfo other = (FieldInfo)o;
        return this.clazz.equals(other.clazz) && this.internal.equals(other.internal);
    }
    
    void setType(final Type type) {
        this.internal.setType(type);
    }
    
    void setAnnotations(final List<AnnotationInstance> annotations) {
        this.internal.setAnnotations(annotations);
    }
    
    FieldInternal fieldInternal() {
        return this.internal;
    }
    
    void setFieldInternal(final FieldInternal internal) {
        this.internal = internal;
    }
    
    void setClassInfo(final ClassInfo clazz) {
        this.clazz = clazz;
    }
}
