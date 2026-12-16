// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.util.Objects;
import java.util.function.Function;
import java.util.HashMap;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.lang.reflect.Constructor;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.util.Map;

public class ReflectionUtil
{
    static final Map<Class<?>, Class<?>> wrap2primitiveMap;
    
    ReflectionUtil() {
    }
    
    public static boolean classExists(final String clazz) {
        try {
            Class.forName(clazz);
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
    
    public static boolean classExists(final String... classNames) {
        for (final String className : classNames) {
            if (classExists(className)) {
                return true;
            }
        }
        return false;
    }
    
    public static Enum<?> getEnum(final Class<?> clazz, final String constant) throws ReflectiveOperationException {
        final Enum[] array;
        final Enum<?>[] enumConstants = array = (Enum[])clazz.getEnumConstants();
        for (final Enum<?> e : array) {
            if (e.name().equalsIgnoreCase(constant)) {
                return e;
            }
        }
        throw new ReflectiveOperationException(String.format("Enum constant not found %s", constant));
    }
    
    public static Enum<?> getEnum(final Class<?> clazz, final int ordinal) throws ReflectiveOperationException {
        try {
            return (Enum)clazz.getEnumConstants()[ordinal];
        }
        catch (final ArrayIndexOutOfBoundsException e) {
            throw new ReflectiveOperationException(String.format("Enum constant not found %s", ordinal));
        }
    }
    
    public static Enum<?> getEnum(final Class<?> clazz, final String enumName, final String constant) throws ReflectiveOperationException {
        return getEnum(getSubClass(clazz, enumName), constant);
    }
    
    static Class<?> getSubClass(final Class<?> clazz, final String className) throws ReflectiveOperationException {
        for (final Class<?> subClass : clazz.getDeclaredClasses()) {
            if (subClass.getSimpleName().equals(className)) {
                return subClass;
            }
        }
        for (final Class<?> subClass : clazz.getClasses()) {
            if (subClass.getSimpleName().equals(className)) {
                return subClass;
            }
        }
        throw new ClassNotFoundException("Sub class " + (Object)className + " of " + (Object)clazz.getSimpleName() + " not found!");
    }
    
    public static Field getField(final Class<?> clazz, final String fieldName) throws ReflectiveOperationException {
        Field f;
        try {
            f = clazz.getDeclaredField(fieldName);
        }
        catch (final Exception e) {
            f = clazz.getField(fieldName);
        }
        f.setAccessible(true);
        return f;
    }
    
    static Method getMethod(final Class<?> clazz, final String methodName, final Class<?>... args) throws ReflectiveOperationException {
        Method m;
        try {
            m = clazz.getDeclaredMethod(methodName, args);
        }
        catch (final Exception e) {
            m = clazz.getMethod(methodName, args);
        }
        m.setAccessible(true);
        return m;
    }
    
    public static <T> T getObject(final Object obj, final String fieldName) throws ReflectiveOperationException {
        return (T)getField(obj.getClass(), fieldName).get(obj);
    }
    
    public static Object getFieldByType(final Object obj, final String typeName) throws ReflectiveOperationException {
        return getFieldByType(obj, obj.getClass(), typeName);
    }
    
    static Object getFieldByType(final Object obj, final Class<?> superClass, final String typeName) throws ReflectiveOperationException {
        return getFieldByTypeList(obj, superClass, typeName).get(0);
    }
    
    public static List<Object> getFieldByTypeList(final Object obj, final String typeName) throws ReflectiveOperationException {
        return getFieldByTypeList(obj, obj.getClass(), typeName);
    }
    
    static List<Object> getFieldByTypeList(final Object obj, final Class<?> superClass, final String typeName) throws ReflectiveOperationException {
        final List<Object> fields = new ArrayList<Object>();
        for (final Field f : superClass.getDeclaredFields()) {
            if (f.getType().getSimpleName().equalsIgnoreCase(typeName)) {
                f.setAccessible(true);
                fields.add(f.get(obj));
            }
        }
        if (superClass.getSuperclass() != null) {
            fields.addAll(getFieldByTypeList(obj, superClass.getSuperclass(), typeName));
        }
        if (fields.isEmpty() && obj.getClass() == superClass) {
            throw new ReflectiveOperationException("Could not find field of type " + (Object)typeName + " in " + (Object)obj.getClass().getSimpleName());
        }
        return fields;
    }
    
    public static Object invokeConstructor(final Class<?> clazz, final Class<?>[] args, final Object... initArgs) throws ReflectiveOperationException {
        return getConstructor(clazz, args).newInstance(initArgs);
    }
    
    public static Object invokeConstructor(final Class<?> clazz, final Object... initArgs) throws ReflectiveOperationException {
        return getConstructorByArgs(clazz, initArgs).newInstance(initArgs);
    }
    
    static Constructor<?> getConstructor(final Class<?> clazz, final Class<?>... args) throws ReflectiveOperationException {
        final Constructor<?> c = clazz.getConstructor(args);
        c.setAccessible(true);
        return c;
    }
    
    static Constructor<?> getConstructorByArgs(final Class<?> clazz, final Object... args) throws ReflectiveOperationException {
        for (final Constructor<?> constructor : clazz.getConstructors()) {
            if (constructor.getParameterTypes().length == args.length) {
                int i = 0;
                for (final Class<?> parameter : constructor.getParameterTypes()) {
                    if (!isAssignable(parameter, args[i])) {
                        break;
                    }
                    ++i;
                }
                if (i == args.length) {
                    return constructor;
                }
            }
        }
        final String argsString = Arrays.stream(args).map(s -> (s == null) ? "null" : s.getClass().getSimpleName()).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
        throw new ReflectiveOperationException(String.format("Could not find constructor with args %s in %s", argsString, clazz.getSimpleName()));
    }
    
    static boolean isAssignable(Class<?> clazz, final Object obj) {
        clazz = convertToPrimitive(clazz);
        return clazz.isInstance(obj) || clazz == convertToPrimitive(obj.getClass());
    }
    
    static Class<?> convertToPrimitive(final Class<?> clazz) {
        return ReflectionUtil.wrap2primitiveMap.getOrDefault(clazz, clazz);
    }
    
    public static Object invokeObjectMethod(@NotNull final Object obj, final String method, final ParameterPair<?>... parameters) throws ReflectiveOperationException {
        return getMethod(obj.getClass(), method, ParameterPair.classesFromArgs(parameters)).invoke(obj, ParameterPair.valuesFromArgs(parameters));
    }
    
    public static Object invokeStaticMethod(@NotNull final Class<?> clazz, final String method, final ParameterPair<?>... parameters) throws ReflectiveOperationException {
        return getMethod(clazz, method, ParameterPair.classesFromArgs(parameters)).invoke(null, ParameterPair.valuesFromArgs(parameters));
    }
    
    static {
        (wrap2primitiveMap = new HashMap<Class<?>, Class<?>>()).put(Integer.class, Integer.TYPE);
        ReflectionUtil.wrap2primitiveMap.put(Long.class, Long.TYPE);
        ReflectionUtil.wrap2primitiveMap.put(Double.class, Double.TYPE);
        ReflectionUtil.wrap2primitiveMap.put(Float.class, Float.TYPE);
        ReflectionUtil.wrap2primitiveMap.put(Boolean.class, Boolean.TYPE);
        ReflectionUtil.wrap2primitiveMap.put(Character.class, Character.TYPE);
        ReflectionUtil.wrap2primitiveMap.put(Byte.class, Byte.TYPE);
        ReflectionUtil.wrap2primitiveMap.put(Short.class, Short.TYPE);
    }
    
    public static final class ParameterPair<P>
    {
        final Class<?> clazz;
        final P value;
        
        public ParameterPair(final P value) {
            this(value.getClass(), value);
        }
        
        public ParameterPair(final Class<?> clazz, final P value) {
            this.clazz = clazz;
            this.value = value;
        }
        
        static Class<?>[] classesFromArgs(final ParameterPair<?>... args) {
            return Arrays.stream(args).map((Function<? super ParameterPair<?>, ?>)ParameterPair::clazz).toArray(Class[]::new);
        }
        
        static Object[] valuesFromArgs(final ParameterPair<?>... args) {
            return Arrays.stream(args).map((Function<? super ParameterPair<?>, ?>)ParameterPair::value).toArray(Object[]::new);
        }
        
        public Class<?> clazz() {
            return this.clazz;
        }
        
        public P value() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ParameterPair)) {
                return false;
            }
            final ParameterPair parameterPair = (ParameterPair)o;
            return Objects.equals(this.clazz, parameterPair.clazz) && Objects.equals(this.value, parameterPair.value);
        }
        
        @Override
        public int hashCode() {
            return (0 * 31 + Objects.hashCode(this.clazz)) * 31 + Objects.hashCode(this.value);
        }
        
        @Override
        public String toString() {
            return String.format("%s[clazz=%s, value=%s]", this.getClass().getSimpleName(), Objects.toString(this.clazz), Objects.toString(this.value));
        }
    }
}
