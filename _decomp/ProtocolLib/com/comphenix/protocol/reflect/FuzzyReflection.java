// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.Iterator;
import java.util.List;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.google.common.base.Joiner;

public class FuzzyReflection
{
    private static final Joiner COMMA_JOINER;
    private final Class<?> source;
    private final boolean forceAccess;
    
    public FuzzyReflection(final Class<?> source, final boolean forceAccess) {
        this.source = source;
        this.forceAccess = forceAccess;
    }
    
    public static FuzzyReflection fromClass(final Class<?> source) {
        return fromClass(source, false);
    }
    
    public static FuzzyReflection fromClass(final Class<?> source, final boolean forceAccess) {
        return new FuzzyReflection(source, forceAccess);
    }
    
    public static FuzzyReflection fromObject(final Object reference) {
        return new FuzzyReflection(reference.getClass(), false);
    }
    
    public static FuzzyReflection fromObject(final Object reference, final boolean forceAccess) {
        return new FuzzyReflection(reference.getClass(), forceAccess);
    }
    
    public static <T> T getFieldValue(final Object instance, final Class<T> fieldClass, final boolean forceAccess) {
        return (T)Accessors.getFieldAccessor(instance.getClass(), fieldClass, forceAccess).get(instance);
    }
    
    @SafeVarargs
    public static <T> Set<T> combineArrays(final T[]... arrays) {
        final Set<T> result = new LinkedHashSet<T>();
        for (final T[] elements : arrays) {
            if (elements != null) {
                Collections.addAll(result, elements);
            }
        }
        return result;
    }
    
    public Class<?> getSource() {
        return this.source;
    }
    
    public boolean isForceAccess() {
        return this.forceAccess;
    }
    
    public Object getSingleton() {
        try {
            final Method method = this.getMethod(FuzzyMethodContract.newBuilder().parameterCount(0).returnDerivedOf(this.source).requireModifier(8).build());
            return Accessors.getMethodAccessor(method).invoke(null, new Object[0]);
        }
        catch (final IllegalArgumentException ex) {
            try {
                final Field field = this.getField(FuzzyFieldContract.newBuilder().typeDerivedOf(this.source).requireModifier(8).build());
                return Accessors.getFieldAccessor(field).get(null);
            }
            catch (final IllegalArgumentException ex2) {
                throw new IllegalStateException("Unable to retrieve singleton instance of " + this.source);
            }
        }
    }
    
    public Method getMethod(final AbstractFuzzyMatcher<MethodInfo> matcher) {
        final List<Method> result = this.getMethodList(matcher);
        if (result.size() > 0) {
            return result.get(0);
        }
        throw new IllegalArgumentException("Unable to find a method that matches " + matcher);
    }
    
    public Method getMethod(final AbstractFuzzyMatcher<MethodInfo> matcher, final String preferred) {
        final List<Method> result = this.getMethodList(matcher);
        if (result.size() > 1 && preferred != null) {
            for (final Method method : result) {
                if (method.getName().equals(preferred)) {
                    return method;
                }
            }
        }
        if (result.size() > 0) {
            return result.get(0);
        }
        throw new IllegalArgumentException("Unable to find a method that matches " + matcher);
    }
    
    public Method getMethodByName(final String nameRegex) {
        final Pattern match = Pattern.compile(nameRegex);
        for (final Method method : this.getMethods()) {
            if (match.matcher(method.getName()).matches()) {
                return method;
            }
        }
        throw new IllegalArgumentException(String.format("Unable to find a method in %s that matches \"%s\"", this.source, nameRegex));
    }
    
    public Method getMethodByParameters(final String name, final Class<?>... args) {
        for (final Method method : this.getMethods()) {
            if (Arrays.equals(method.getParameterTypes(), args)) {
                return method;
            }
        }
        throw new IllegalArgumentException(String.format("Unable to find %s(%s) in %s", name, FuzzyReflection.COMMA_JOINER.join((Object[])args), this.source));
    }
    
    public Method getMethodByReturnTypeAndParameters(final String name, final Class<?> returnType, final Class<?>... args) {
        final List<Method> methods = this.getMethodListByParameters(returnType, args);
        if (methods.size() > 0) {
            return methods.get(0);
        }
        throw new IllegalArgumentException(String.format("Unable to find %s(%s): %s in %s", name, FuzzyReflection.COMMA_JOINER.join((Object[])args), returnType, this.source));
    }
    
    public List<Method> getMethodList(final AbstractFuzzyMatcher<MethodInfo> matcher) {
        final List<Method> methods = new ArrayList<Method>();
        for (final Method method : this.getMethods()) {
            if (matcher.isMatch(MethodInfo.fromMethod(method), this.source)) {
                methods.add(method);
            }
        }
        return methods;
    }
    
    public List<Method> getMethodListByParameters(final Class<?> returnType, final Class<?>... args) {
        final List<Method> methods = new ArrayList<Method>();
        for (final Method method : this.getMethods()) {
            if (method.getReturnType().equals(returnType) && Arrays.equals(method.getParameterTypes(), args)) {
                methods.add(method);
            }
        }
        return methods;
    }
    
    public Field getField(final AbstractFuzzyMatcher<Field> matcher) {
        final List<Field> result = this.getFieldList(matcher);
        if (result.size() > 0) {
            return result.get(0);
        }
        throw new IllegalArgumentException("Unable to find a field that matches " + matcher);
    }
    
    public Field getFieldByName(final String nameRegex) {
        final Pattern match = Pattern.compile(nameRegex);
        for (final Field field : this.getFields()) {
            if (match.matcher(field.getName()).matches()) {
                return field;
            }
        }
        throw new IllegalArgumentException(String.format("Unable to find a field with a name matching \"%s\" in %s", nameRegex, this.source));
    }
    
    public Field getFieldByType(final String name, final Class<?> type) {
        final List<Field> fields = this.getFieldListByType(type);
        if (fields.size() > 0) {
            return fields.get(0);
        }
        throw new IllegalArgumentException(String.format("Unable to find a field \"%s\" with the type %s in %s", name, type, this.source));
    }
    
    public List<Field> getFieldListByType(final Class<?> type) {
        final List<Field> fields = new ArrayList<Field>();
        for (final Field field : this.getFields()) {
            if (type.isAssignableFrom(field.getType())) {
                fields.add(field);
            }
        }
        return fields;
    }
    
    public Field getParameterizedField(final Class<?> fieldType, final Class<?>... params) {
        for (final Field field : this.getFields()) {
            if (field.getType().equals(fieldType)) {
                final Type type = field.getGenericType();
                if (type instanceof ParameterizedType && Arrays.equals(((ParameterizedType)type).getActualTypeArguments(), params)) {
                    return field;
                }
                continue;
            }
        }
        throw new IllegalArgumentException(String.format("Unable to find a field of type %s<%s> in %s", fieldType, FuzzyReflection.COMMA_JOINER.join((Object[])params), this.source));
    }
    
    public List<Field> getFieldList(final AbstractFuzzyMatcher<Field> matcher) {
        final List<Field> fields = new ArrayList<Field>();
        for (final Field field : this.getFields()) {
            if (matcher.isMatch(field, this.source)) {
                fields.add(field);
            }
        }
        return fields;
    }
    
    public Field getFieldByType(final String typeRegex) {
        final Pattern match = Pattern.compile(typeRegex);
        for (final Field field : this.getFields()) {
            final String name = field.getType().getName();
            if (match.matcher(name).matches()) {
                return field;
            }
        }
        throw new IllegalArgumentException(String.format("Unable to find a field with a type that matches \"%s\" in %s", typeRegex, this.source));
    }
    
    public Constructor<?> getConstructor(final AbstractFuzzyMatcher<MethodInfo> matcher) {
        final List<Constructor<?>> result = this.getConstructorList(matcher);
        if (result.size() > 0) {
            return result.get(0);
        }
        throw new IllegalArgumentException("Unable to find a method that matches " + matcher);
    }
    
    public List<Constructor<?>> getConstructorList(final AbstractFuzzyMatcher<MethodInfo> matcher) {
        final List<Constructor<?>> constructors = new ArrayList<Constructor<?>>();
        for (final Constructor<?> constructor : this.getConstructors()) {
            if (matcher.isMatch(MethodInfo.fromConstructor(constructor), this.source)) {
                constructors.add(constructor);
            }
        }
        return constructors;
    }
    
    public Set<Field> getFields() {
        if (this.forceAccess) {
            return combineArrays(new Field[][] { this.source.getDeclaredFields(), this.source.getFields() });
        }
        return combineArrays(new Field[][] { this.source.getFields() });
    }
    
    public Set<Field> getDeclaredFields(final Class<?> excludeClass) {
        if (this.forceAccess) {
            Class<?> current = this.source;
            final Set<Field> fields = Sets.newLinkedHashSet();
            while (current != null && current != excludeClass) {
                fields.addAll(Arrays.asList(current.getDeclaredFields()));
                current = current.getSuperclass();
            }
            return fields;
        }
        return this.getFields();
    }
    
    public Set<Method> getMethods() {
        if (this.forceAccess) {
            return combineArrays(new Method[][] { this.source.getDeclaredMethods(), this.source.getMethods() });
        }
        return combineArrays(new Method[][] { this.source.getMethods() });
    }
    
    public Set<Constructor<?>> getConstructors() {
        return (Set<Constructor<?>>)combineArrays((Constructor[][])new Constructor[][] { this.forceAccess ? this.source.getDeclaredConstructors() : this.source.getConstructors() });
    }
    
    static {
        COMMA_JOINER = Joiner.on(", ");
    }
}
