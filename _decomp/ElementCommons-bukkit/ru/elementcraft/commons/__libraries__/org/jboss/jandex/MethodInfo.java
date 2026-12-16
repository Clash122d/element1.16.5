// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.function.Function;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.io.UnsupportedEncodingException;

public final class MethodInfo implements Declaration, Descriptor, GenericSignature
{
    static final String[] EMPTY_PARAMETER_NAMES;
    private MethodInternal methodInternal;
    private ClassInfo clazz;
    
    MethodInfo() {
    }
    
    MethodInfo(final ClassInfo clazz, final MethodInternal methodInternal) {
        this.methodInternal = methodInternal;
        this.clazz = clazz;
    }
    
    MethodInfo(final ClassInfo clazz, final byte[] name, final byte[][] parameterNames, final Type[] parameterTypes, final Type returnType, final short flags) {
        this(clazz, new MethodInternal(name, parameterNames, parameterTypes, returnType, flags));
    }
    
    MethodInfo(final ClassInfo clazz, final byte[] name, final byte[][] parameterNames, final Type[] parameterTypes, final Type returnType, final short flags, final Type[] typeParameters, final Type[] exceptions) {
        this(clazz, new MethodInternal(name, parameterNames, parameterTypes, returnType, flags, typeParameters, exceptions));
    }
    
    public static MethodInfo create(final ClassInfo clazz, final String name, final Type[] parameterTypes, final Type returnType, final short flags) {
        return create(clazz, name, parameterTypes, returnType, flags, null, null);
    }
    
    public static MethodInfo create(final ClassInfo clazz, final String name, final Type[] parameterTypes, final Type returnType, final short flags, final TypeVariable[] typeParameters, final Type[] exceptions) {
        return create(clazz, name, MethodInfo.EMPTY_PARAMETER_NAMES, parameterTypes, returnType, flags, typeParameters, exceptions);
    }
    
    public static MethodInfo create(final ClassInfo clazz, final String name, final String[] parameterNames, final Type[] parameterTypes, final Type returnType, final short flags, final TypeVariable[] typeParameters, final Type[] exceptions) {
        if (clazz == null) {
            throw new IllegalArgumentException("Clazz can't be null");
        }
        if (name == null) {
            throw new IllegalArgumentException("Name can't be null");
        }
        if (parameterTypes == null) {
            throw new IllegalArgumentException("Parameter types can't be null");
        }
        if (parameterNames == null) {
            throw new IllegalArgumentException("Parameter names can't be null");
        }
        if (returnType == null) {
            throw new IllegalArgumentException("Return type can't be null");
        }
        byte[] bytes;
        byte[][] parameterNameBytes;
        try {
            bytes = name.getBytes("UTF-8");
            parameterNameBytes = new byte[parameterNames.length][];
            for (int i = 0; i < parameterNames.length; ++i) {
                parameterNameBytes[i] = parameterNames[i].getBytes("UTF-8");
            }
        }
        catch (final UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
        return new MethodInfo(clazz, bytes, parameterNameBytes, parameterTypes, returnType, flags, typeParameters, exceptions);
    }
    
    public final String name() {
        return this.methodInternal.name();
    }
    
    public final String parameterName(final int i) {
        return this.methodInternal.parameterName(i);
    }
    
    public final Type parameterType(final int i) {
        return this.methodInternal.parameterTypesArray()[i];
    }
    
    @Override
    public final AnnotationTarget.Kind kind() {
        return AnnotationTarget.Kind.METHOD;
    }
    
    public final ClassInfo declaringClass() {
        return this.clazz;
    }
    
    @Deprecated
    public final Type[] args() {
        return this.methodInternal.copyParameterTypes();
    }
    
    final Type[] copyParameters() {
        return this.methodInternal.copyParameterTypes();
    }
    
    public final int parametersCount() {
        return this.methodInternal.parametersCount();
    }
    
    public final List<Type> parameterTypes() {
        return this.methodInternal.parameterTypes();
    }
    
    public final List<MethodParameterInfo> parameters() {
        final int parametersCount = this.methodInternal.parametersCount();
        final List<MethodParameterInfo> parameters = new ArrayList<MethodParameterInfo>(parametersCount);
        for (short i = 0; i < parametersCount; ++i) {
            parameters.add(new MethodParameterInfo(this, i));
        }
        return Collections.unmodifiableList((List<? extends MethodParameterInfo>)parameters);
    }
    
    public final int descriptorParametersCount() {
        return this.methodInternal.descriptorParameterTypesArray().length;
    }
    
    public final List<Type> descriptorParameterTypes() {
        return this.methodInternal.descriptorParameterTypes();
    }
    
    public final Type returnType() {
        return this.methodInternal.returnType();
    }
    
    public final Type receiverType() {
        return this.methodInternal.receiverType(this.clazz);
    }
    
    public final List<Type> exceptions() {
        return this.methodInternal.exceptions();
    }
    
    final Type[] copyExceptions() {
        return this.methodInternal.copyExceptions();
    }
    
    public final List<TypeVariable> typeParameters() {
        return this.methodInternal.typeParameters();
    }
    
    @Override
    public final boolean hasAnnotation(final DotName name) {
        return this.methodInternal.hasAnnotation(name);
    }
    
    @Override
    public final AnnotationInstance annotation(final DotName name) {
        return this.methodInternal.annotation(name);
    }
    
    @Override
    public final List<AnnotationInstance> annotations(final DotName name) {
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        for (final AnnotationInstance instance : this.methodInternal.annotationArray()) {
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
        return this.methodInternal.annotations();
    }
    
    @Override
    public boolean hasDeclaredAnnotation(final DotName name) {
        return this.declaredAnnotation(name) != null;
    }
    
    @Override
    public AnnotationInstance declaredAnnotation(final DotName name) {
        for (final AnnotationInstance instance : this.methodInternal.annotationArray()) {
            if (instance.target().kind() == AnnotationTarget.Kind.METHOD && instance.name().equals(name)) {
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
        for (final AnnotationInstance instance : this.methodInternal.annotationArray()) {
            if (instance.target().kind() == AnnotationTarget.Kind.METHOD) {
                instances.add(instance);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    public AnnotationValue defaultValue() {
        return this.methodInternal.defaultValue();
    }
    
    public final short flags() {
        return this.methodInternal.flags();
    }
    
    public boolean isSynthetic() {
        return Modifiers.isSynthetic(this.methodInternal.flags());
    }
    
    public boolean isBridge() {
        return Modifiers.isBridge(this.methodInternal.flags());
    }
    
    public boolean isConstructor() {
        return Arrays.equals(Utils.INIT_METHOD_NAME, this.methodInternal.nameBytes());
    }
    
    public boolean isStaticInitializer() {
        return Arrays.equals(Utils.CLINIT_METHOD_NAME, this.methodInternal.nameBytes());
    }
    
    public boolean isDefault() {
        if (!this.clazz.isInterface()) {
            return false;
        }
        final short flags = this.methodInternal.flags();
        return Modifier.isPublic(flags) && !Modifier.isStatic(flags) && !Modifier.isAbstract(flags);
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
        return DescriptorReconstruction.methodDescriptor(this, typeVariableSubstitution);
    }
    
    @Override
    public String toString() {
        return this.methodInternal.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MethodInfo that = (MethodInfo)o;
        return this.clazz.equals(that.clazz) && this.methodInternal.equals(that.methodInternal);
    }
    
    @Override
    public int hashCode() {
        return 31 * this.clazz.hashCode() + this.methodInternal.hashCode();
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
        return this;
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
    
    final MethodInternal methodInternal() {
        return this.methodInternal;
    }
    
    final void setMethodInternal(final MethodInternal methodInternal) {
        this.methodInternal = methodInternal;
    }
    
    final void setClassInfo(final ClassInfo clazz) {
        this.clazz = clazz;
    }
    
    final Type[] typeParameterArray() {
        return this.methodInternal.typeParameterArray();
    }
    
    void setTypeParameters(final Type[] typeParameters) {
        this.methodInternal.setTypeParameters(typeParameters);
    }
    
    void setParameters(final Type[] parameters) {
        this.methodInternal.setParameterTypes(parameters);
    }
    
    void setReturnType(final Type returnType) {
        this.methodInternal.setReturnType(returnType);
    }
    
    void setExceptions(final Type[] exceptions) {
        this.methodInternal.setExceptions(exceptions);
    }
    
    void setReceiverType(final Type receiverType) {
        this.methodInternal.setReceiverType(receiverType);
    }
    
    void setAnnotations(final List<AnnotationInstance> annotations) {
        this.methodInternal.setAnnotations(annotations);
    }
    
    void setDefaultValue(final AnnotationValue defaultValue) {
        this.methodInternal.setDefaultValue(defaultValue);
    }
    
    static {
        EMPTY_PARAMETER_NAMES = new String[0];
    }
}
