// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.lang.reflect.Field;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Modifier;
import java.util.function.Supplier;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandle;

final class ShadowDefinition
{
    private final ShadowFactory shadowFactory;
    private final Class<? extends Shadow> shadowClass;
    private final Class<?> targetClass;
    private final LoadingMap<MethodInfo, TargetMethod> methods;
    private final LoadingMap<FieldInfo, TargetField> fields;
    private final LoadingMap<ConstructorInfo, MethodHandle> constructors;
    
    ShadowDefinition(final ShadowFactory shadowFactory, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
        this.methods = LoadingMap.of(this::loadTargetMethod);
        this.fields = LoadingMap.of(this::loadTargetField);
        this.constructors = LoadingMap.of(this::loadTargetConstructor);
        this.shadowFactory = shadowFactory;
        this.shadowClass = shadowClass;
        this.targetClass = targetClass;
    }
    
    public Class<? extends Shadow> getShadowClass() {
        return this.shadowClass;
    }
    
    public Class<?> getTargetClass() {
        return this.targetClass;
    }
    
    public TargetMethod findTargetMethod(final Method shadowMethod, final Class<?>[] argumentTypes) {
        return this.methods.get(new MethodInfo(shadowMethod, argumentTypes, shadowMethod.isAnnotationPresent(Static.class)));
    }
    
    public TargetField findTargetField(final Method shadowMethod) {
        return this.fields.get(new FieldInfo(shadowMethod, shadowMethod.isAnnotationPresent(Static.class)));
    }
    
    public MethodHandle findTargetConstructor(final Class<?>[] argumentTypes) {
        return this.constructors.get(new ConstructorInfo(argumentTypes));
    }
    
    private TargetMethod loadTargetMethod(final MethodInfo methodInfo) {
        final Method shadowMethod = methodInfo.shadowMethod;
        final String methodName = this.shadowFactory.getTargetLookup().lookupMethod(shadowMethod, this.shadowClass, this.targetClass).orElseGet(shadowMethod::getName);
        final Method method = BeanUtils.getMatchingMethod(this.targetClass, methodName, methodInfo.argumentTypes);
        if (method == null) {
            throw new RuntimeException(new NoSuchMethodException(this.targetClass.getName() + "." + methodName));
        }
        if (methodInfo.isStatic && !Modifier.isStatic(method.getModifiers())) {
            throw new RuntimeException("Shadow method " + shadowMethod + " is marked as static, but the target method " + method + " is not.");
        }
        if (!methodInfo.isStatic && Modifier.isStatic(method.getModifiers())) {
            throw new RuntimeException("Shadow method " + shadowMethod + " is not marked as static, but the target method " + method + " is.");
        }
        Reflection.ensureAccessible(method);
        try {
            return new TargetMethod(method);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    private TargetField loadTargetField(final FieldInfo fieldInfo) {
        final Method shadowMethod = fieldInfo.shadowMethod;
        final String fieldName = this.shadowFactory.getTargetLookup().lookupField(shadowMethod, this.shadowClass, this.targetClass).orElseGet(shadowMethod::getName);
        final Field field = Reflection.findField(this.targetClass, fieldName);
        if (field == null) {
            throw new RuntimeException(new NoSuchFieldException(this.targetClass.getName() + "#" + fieldName));
        }
        if (fieldInfo.isStatic && !Modifier.isStatic(field.getModifiers())) {
            throw new RuntimeException("Shadow method " + shadowMethod + " is marked as static, but the target field " + field + " is not.");
        }
        if (!fieldInfo.isStatic && Modifier.isStatic(field.getModifiers())) {
            throw new RuntimeException("Shadow method " + shadowMethod + " is not marked as static, but the target field " + field + " is.");
        }
        Reflection.ensureAccessible(field);
        Reflection.ensureModifiable(field);
        try {
            return new TargetField(field);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    private MethodHandle loadTargetConstructor(final ConstructorInfo constructorInfo) {
        final Constructor<?> constructor = BeanUtils.getMatchingConstructor(this.targetClass, constructorInfo.argumentTypes);
        if (constructor == null) {
            throw new RuntimeException(new NoSuchMethodException(this.targetClass.getName() + ".<init> - " + Arrays.toString(constructorInfo.argumentTypes)));
        }
        Reflection.ensureAccessible(constructor);
        try {
            return PrivateMethodHandles.forClass(constructor.getDeclaringClass()).unreflectConstructor(constructor);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    private static final class MethodInfo
    {
        private final Method shadowMethod;
        private final Class<?>[] argumentTypes;
        private final boolean isStatic;
        
        MethodInfo(final Method shadowMethod, final Class<?>[] argumentTypes, final boolean isStatic) {
            this.shadowMethod = shadowMethod;
            this.argumentTypes = argumentTypes;
            this.isStatic = isStatic;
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
            return this.shadowMethod.equals(that.shadowMethod);
        }
        
        @Override
        public int hashCode() {
            return this.shadowMethod.hashCode();
        }
    }
    
    private static final class FieldInfo
    {
        private final Method shadowMethod;
        private final boolean isStatic;
        
        FieldInfo(final Method shadowMethod, final boolean isStatic) {
            this.shadowMethod = shadowMethod;
            this.isStatic = isStatic;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final FieldInfo that = (FieldInfo)o;
            return this.shadowMethod.equals(that.shadowMethod);
        }
        
        @Override
        public int hashCode() {
            return this.shadowMethod.hashCode();
        }
    }
    
    private static final class ConstructorInfo
    {
        private final Class<?>[] argumentTypes;
        
        ConstructorInfo(final Class<?>[] argumentTypes) {
            this.argumentTypes = argumentTypes;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ConstructorInfo that = (ConstructorInfo)o;
            return Arrays.equals(this.argumentTypes, that.argumentTypes);
        }
        
        @Override
        public int hashCode() {
            return Arrays.hashCode(this.argumentTypes);
        }
    }
    
    static final class TargetField
    {
        private final Field field;
        private final MethodHandle getter;
        private final MethodHandle setter;
        
        TargetField(final Field field) throws IllegalAccessException {
            this.field = field;
            final MethodHandles.Lookup lookup = PrivateMethodHandles.forClass(field.getDeclaringClass());
            this.getter = lookup.unreflectGetter(field);
            this.setter = lookup.unreflectSetter(field);
        }
        
        public Field underlyingField() {
            return this.field;
        }
        
        public MethodHandle getterHandle() {
            return this.getter;
        }
        
        public MethodHandle setterHandle() {
            return this.setter;
        }
    }
    
    static final class TargetMethod
    {
        private final Method method;
        private final MethodHandle handle;
        
        TargetMethod(final Method method) throws IllegalAccessException {
            this.method = method;
            this.handle = PrivateMethodHandles.forClass(method.getDeclaringClass()).unreflect(method);
        }
        
        public Method underlyingMethod() {
            return this.method;
        }
        
        public MethodHandle handle() {
            return this.handle;
        }
    }
}
