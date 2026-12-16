// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.beans.Introspector;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Transient;
import java.util.Locale;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyMixedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.lang.reflect.Modifier;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

public final class ReflectHelper
{
    public static final Class<?>[] NO_PARAM_SIGNATURE;
    public static final Class<?>[] SINGLE_OBJECT_PARAM_SIGNATURE;
    private static final Method OBJECT_EQUALS;
    private static final Method OBJECT_HASHCODE;
    private static final Class<?> RECORD_CLASS;
    private static final Method GET_RECORD_COMPONENTS;
    private static final Method GET_NAME;
    private static final Method GET_TYPE;
    
    private ReflectHelper() {
    }
    
    public static Method extractEqualsMethod(final Class<?> clazz) throws NoSuchMethodException {
        return clazz.getMethod("equals", ReflectHelper.SINGLE_OBJECT_PARAM_SIGNATURE);
    }
    
    public static Method extractHashCodeMethod(final Class<?> clazz) throws NoSuchMethodException {
        return clazz.getMethod("hashCode", ReflectHelper.NO_PARAM_SIGNATURE);
    }
    
    public static boolean overridesEquals(final Class<?> clazz) {
        Method equals;
        try {
            equals = extractEqualsMethod(clazz);
        }
        catch (final NoSuchMethodException nsme) {
            return false;
        }
        return !ReflectHelper.OBJECT_EQUALS.equals(equals);
    }
    
    public static boolean overridesHashCode(final Class<?> clazz) {
        Method hashCode;
        try {
            hashCode = extractHashCodeMethod(clazz);
        }
        catch (final NoSuchMethodException nsme) {
            return false;
        }
        return !ReflectHelper.OBJECT_HASHCODE.equals(hashCode);
    }
    
    public static boolean implementsInterface(final Class<?> clazz, final Class<?> intf) {
        assert intf.isInterface() : "Interface to check was not an interface";
        return intf.isAssignableFrom(clazz);
    }
    
    public static Class<?> classForName(final String name, final Class<?> caller) throws ClassNotFoundException {
        try {
            final ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            if (classLoader != null) {
                return classLoader.loadClass(name);
            }
        }
        catch (final Throwable t) {}
        return Class.forName(name, true, caller.getClassLoader());
    }
    
    @Deprecated
    public static Class<?> classForName(final String name) throws ClassNotFoundException {
        try {
            final ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            if (classLoader != null) {
                return classLoader.loadClass(name);
            }
        }
        catch (final Throwable t) {}
        return Class.forName(name);
    }
    
    public static boolean isPublic(final Class<?> clazz, final Member member) {
        return Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(clazz.getModifiers());
    }
    
    public static Class<?> reflectedPropertyClass(final String className, final String name, final ClassLoaderService classLoaderService) throws MappingException {
        try {
            final Class<?> clazz = classLoaderService.classForName(className);
            return getter(clazz, name).getReturnTypeClass();
        }
        catch (final ClassLoadingException e) {
            throw new MappingException("class " + className + " not found while looking for property: " + name, (Throwable)e);
        }
    }
    
    public static Type reflectedPropertyType(final String className, final String name, final ClassLoaderService classLoaderService) throws MappingException {
        try {
            final Class<?> clazz = classLoaderService.classForName(className);
            return getter(clazz, name).getReturnType();
        }
        catch (final ClassLoadingException e) {
            throw new MappingException("class " + className + " not found while looking for property: " + name, (Throwable)e);
        }
    }
    
    public static Class<?> reflectedPropertyClass(final Class<?> clazz, final String name) throws MappingException {
        return getter(clazz, name).getReturnTypeClass();
    }
    
    private static Getter getter(final Class<?> clazz, final String name) throws MappingException {
        return PropertyAccessStrategyMixedImpl.INSTANCE.buildPropertyAccess(clazz, name, true).getGetter();
    }
    
    public static <T> Constructor<T> getDefaultConstructor(final Class<T> clazz) throws PropertyNotFoundException {
        if (isAbstractClass(clazz)) {
            return null;
        }
        try {
            final Constructor<T> constructor = clazz.getDeclaredConstructor(ReflectHelper.NO_PARAM_SIGNATURE);
            ensureAccessibility(constructor);
            return constructor;
        }
        catch (final NoSuchMethodException nme) {
            throw new PropertyNotFoundException("Object class [" + clazz.getName() + "] must declare a default (no-argument) constructor");
        }
    }
    
    public static <T> Supplier<T> getDefaultSupplier(final Class<T> clazz) {
        if (isAbstractClass(clazz)) {
            throw new IllegalArgumentException("Abstract class cannot be instantiated: " + clazz.getName());
        }
        try {
            final Constructor<T> constructor = clazz.getDeclaredConstructor(ReflectHelper.NO_PARAM_SIGNATURE);
            ensureAccessibility(constructor);
            return (Supplier<T>)(() -> {
                try {
                    return constructor.newInstance(new Object[0]);
                }
                catch (final java.lang.InstantiationException | IllegalAccessException | InvocationTargetException e) {
                    throw new InstantiationException("Constructor threw exception", clazz, e);
                }
            });
        }
        catch (final NoSuchMethodException nme) {
            return (Supplier<T>)(() -> {
                try {
                    return clazz.newInstance();
                }
                catch (final java.lang.InstantiationException | IllegalAccessException e2) {
                    throw new InstantiationException("Default constructor threw exception", clazz, e2);
                }
            });
        }
    }
    
    public static boolean isAbstractClass(final Class<?> clazz) {
        final int modifier = clazz.getModifiers();
        return Modifier.isAbstract(modifier) || Modifier.isInterface(modifier);
    }
    
    public static boolean isFinalClass(final Class<?> clazz) {
        return Modifier.isFinal(clazz.getModifiers());
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public static Constructor<?> getConstructor(final Class<?> clazz, final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type[] types) throws PropertyNotFoundException {
        final Constructor<?>[] candidates = clazz.getConstructors();
        Constructor<?> constructor = null;
        int numberOfMatchingConstructors = 0;
        for (final Constructor<?> candidate : candidates) {
            final Class<?>[] params = candidate.getParameterTypes();
            if (params.length == types.length) {
                boolean found = true;
                for (int j = 0; j < params.length; ++j) {
                    final boolean ok = types[j] == null || params[j].isAssignableFrom(types[j].getReturnedClass()) || (types[j] instanceof BasicType && ((BasicType)types[j]).getJavaTypeDescriptor() instanceof PrimitiveJavaType && params[j] == ((PrimitiveJavaType)((BasicType)types[j]).getJavaTypeDescriptor()).getPrimitiveClass());
                    if (!ok) {
                        found = false;
                        break;
                    }
                }
                if (found) {
                    ++numberOfMatchingConstructors;
                    ensureAccessibility(candidate);
                    constructor = candidate;
                }
            }
        }
        if (numberOfMatchingConstructors == 1) {
            return constructor;
        }
        throw new PropertyNotFoundException("no appropriate constructor in class: " + clazz.getName());
    }
    
    public static <T> Constructor<T> getConstructorOrNull(final Class<T> clazz, final Class<?>... constructorArgs) {
        Constructor<T> constructor = null;
        try {
            constructor = clazz.getDeclaredConstructor(constructorArgs);
            try {
                ensureAccessibility(constructor);
            }
            catch (final SecurityException e) {
                constructor = null;
            }
        }
        catch (final NoSuchMethodException ex) {}
        return constructor;
    }
    
    public static Method getMethod(final Class<?> clazz, final Method method) {
        try {
            return clazz.getMethod(method.getName(), method.getParameterTypes());
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Method getMethod(final Class<?> clazz, final String methodName, final Class<?>... paramTypes) {
        try {
            return clazz.getMethod(methodName, paramTypes);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Field findField(final Class<?> containerClass, final String propertyName) {
        if (containerClass == null) {
            throw new IllegalArgumentException("Class<?> on which to find field [" + propertyName + "] cannot be null");
        }
        if (containerClass == Object.class) {
            throw new IllegalArgumentException("Illegal attempt to locate field [" + propertyName + "] on Object.class");
        }
        final Field field = locateField(containerClass, propertyName);
        if (field == null) {
            throw new PropertyNotFoundException(String.format(Locale.ROOT, "Could not locate field name [%s] on class [%s]", propertyName, containerClass.getName()));
        }
        ensureAccessibility(field);
        return field;
    }
    
    public static void ensureAccessibility(final AccessibleObject accessibleObject) {
        if (!accessibleObject.isAccessible()) {
            accessibleObject.setAccessible(true);
        }
    }
    
    private static Field locateField(final Class<?> clazz, final String propertyName) {
        if (clazz == null || Object.class.equals(clazz)) {
            return null;
        }
        try {
            final Field field = clazz.getDeclaredField(propertyName);
            if (!isStaticField(field)) {
                return field;
            }
            return locateField(clazz.getSuperclass(), propertyName);
        }
        catch (final NoSuchFieldException nsfe) {
            return locateField(clazz.getSuperclass(), propertyName);
        }
    }
    
    public static boolean isStaticField(final Field field) {
        return field != null && (field.getModifiers() & 0x8) == 0x8;
    }
    
    public static Method findGetterMethod(final Class<?> containerClass, final String propertyName) {
        Class<?> checkClass = containerClass;
        Method getter = null;
        if (isRecord(containerClass)) {
            try {
                getter = containerClass.getMethod(propertyName, ReflectHelper.NO_PARAM_SIGNATURE);
            }
            catch (final NoSuchMethodException ex) {}
        }
        while (getter == null && checkClass != null && !checkClass.equals(Object.class)) {
            getter = getGetterOrNull(checkClass, propertyName);
            if (getter == null) {
                getter = getGetterOrNull(checkClass.getInterfaces(), propertyName);
            }
            checkClass = checkClass.getSuperclass();
        }
        if (getter == null) {
            throw new PropertyNotFoundException(String.format(Locale.ROOT, "Could not locate getter method for property '%s' of class '%s'", propertyName, containerClass.getName()));
        }
        ensureAccessibility(getter);
        return getter;
    }
    
    private static Method getGetterOrNull(final Class<?>[] interfaces, final String propertyName) {
        Method getter = null;
        for (int i = 0; getter == null && i < interfaces.length; ++i) {
            final Class<?> anInterface = interfaces[i];
            if (!shouldSkipInterfaceCheck(anInterface)) {
                getter = getGetterOrNull(anInterface, propertyName);
                if (getter == null) {
                    getter = getGetterOrNull(anInterface.getInterfaces(), propertyName);
                }
            }
        }
        return getter;
    }
    
    public static Method getGetterOrNull(final Class<?> containerClass, final String propertyName) {
        if (isRecord(containerClass)) {
            try {
                return containerClass.getMethod(propertyName, ReflectHelper.NO_PARAM_SIGNATURE);
            }
            catch (final NoSuchMethodException ex) {}
        }
        for (final Method method : containerClass.getDeclaredMethods()) {
            if (method.getParameterCount() == 0) {
                if (!method.isBridge()) {
                    if (method.getAnnotation(Transient.class) == null) {
                        if (!Modifier.isStatic(method.getModifiers())) {
                            final String methodName = method.getName();
                            if (methodName.startsWith("get")) {
                                final String stemName = methodName.substring(3);
                                final String decapitalizedStemName = Introspector.decapitalize(stemName);
                                if (stemName.equals(propertyName) || decapitalizedStemName.equals(propertyName)) {
                                    verifyNoIsVariantExists(containerClass, propertyName, method, stemName);
                                    return method;
                                }
                            }
                            if (methodName.startsWith("is")) {
                                final String stemName = methodName.substring(2);
                                final String decapitalizedStemName = Introspector.decapitalize(stemName);
                                if (stemName.equals(propertyName) || decapitalizedStemName.equals(propertyName)) {
                                    verifyNoGetVariantExists(containerClass, propertyName, method, stemName);
                                    return method;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
    
    public static void verifyNoIsVariantExists(final Class<?> containerClass, final String propertyName, final Method getMethod, final String stemName) {
        try {
            final Method isMethod = containerClass.getDeclaredMethod("is" + stemName, (Class<?>[])new Class[0]);
            if (!Modifier.isStatic(isMethod.getModifiers()) && isMethod.getAnnotation(Transient.class) == null) {
                checkGetAndIsVariants(containerClass, propertyName, getMethod, isMethod);
            }
        }
        catch (final NoSuchMethodException ex) {}
    }
    
    public static void checkGetAndIsVariants(final Class<?> containerClass, final String propertyName, final Method getMethod, final Method isMethod) {
        if (!isMethod.getReturnType().equals(getMethod.getReturnType())) {
            throw new MappingException(String.format(Locale.ROOT, "Class<?> '%s' declares both 'get' [%s] and 'is' [%s] variants of getter for property '%s'", containerClass.getName(), getMethod, isMethod, propertyName));
        }
    }
    
    public static void verifyNoGetVariantExists(final Class<?> containerClass, final String propertyName, final Method isMethod, final String stemName) {
        try {
            final Method getMethod = containerClass.getDeclaredMethod("get" + stemName, (Class<?>[])new Class[0]);
            if (!Modifier.isStatic(getMethod.getModifiers()) && getMethod.getAnnotation(Transient.class) == null) {
                checkGetAndIsVariants(containerClass, propertyName, getMethod, isMethod);
            }
        }
        catch (final NoSuchMethodException ex) {}
    }
    
    public static Method getterMethodOrNull(final Class<?> containerJavaType, final String propertyName) {
        try {
            return findGetterMethod(containerJavaType, propertyName);
        }
        catch (final PropertyNotFoundException e) {
            return null;
        }
    }
    
    public static Method setterMethodOrNull(final Class<?> containerClass, final String propertyName, final Class<?> propertyType) {
        final String likelyMethodName = likelySetterMethodNameForProperty(propertyName);
        try {
            final Method setter = containerClass.getMethod(likelyMethodName, propertyType);
            ensureAccessibility(setter);
            return setter;
        }
        catch (final NoSuchMethodException ex) {
            Class<?> checkClass;
            Method setter2;
            for (checkClass = containerClass, setter2 = null; setter2 == null && checkClass != null && !checkClass.equals(Object.class); checkClass = checkClass.getSuperclass()) {
                setter2 = setterOrNull(checkClass, propertyName, propertyType, likelyMethodName);
                if (setter2 == null) {
                    setter2 = setterOrNull(checkClass.getInterfaces(), propertyName, propertyType, likelyMethodName);
                }
                else {
                    ensureAccessibility(setter2);
                }
            }
            return setter2;
        }
    }
    
    public static Method setterMethodOrNullBySetterName(final Class<?> containerClass, final String setterName, final Class<?> propertyType) {
        Class<?> checkClass;
        Method setter;
        for (checkClass = containerClass, setter = null; setter == null && checkClass != null && !checkClass.equals(Object.class); checkClass = checkClass.getSuperclass()) {
            setter = setterOrNullBySetterName(checkClass, setterName, propertyType);
            if (setter == null) {
                setter = setterOrNullBySetterName(checkClass.getInterfaces(), setterName, propertyType);
            }
            else {
                ensureAccessibility(setter);
            }
        }
        return setter;
    }
    
    private static Method setterOrNullBySetterName(final Class<?>[] interfaces, final String setterName, final Class<?> propertyType) {
        Method setter = null;
        for (int i = 0; setter == null && i < interfaces.length; ++i) {
            final Class<?> anInterface = interfaces[i];
            if (!shouldSkipInterfaceCheck(anInterface)) {
                setter = setterOrNullBySetterName(anInterface, setterName, propertyType);
                if (setter == null) {
                    setter = setterOrNullBySetterName(anInterface.getInterfaces(), setterName, propertyType);
                }
            }
        }
        return setter;
    }
    
    private static boolean shouldSkipInterfaceCheck(final Class anInterface) {
        final String interfaceName = anInterface.getName();
        return interfaceName.startsWith("ru.elementcraft.commons.__libraries__.org.hibernate.engine.") || interfaceName.startsWith("ru.elementcraft.commons.__libraries__.jakarta.persistence.");
    }
    
    private static Method setterOrNullBySetterName(final Class<?> theClass, final String setterName, final Class<?> propertyType) {
        Method potentialSetter = null;
        for (final Method method : theClass.getDeclaredMethods()) {
            final String methodName = method.getName();
            if (method.getParameterCount() == 1 && methodName.equals(setterName)) {
                potentialSetter = method;
                if (propertyType == null) {
                    break;
                }
                if (method.getParameterTypes()[0].equals(propertyType)) {
                    break;
                }
            }
        }
        return potentialSetter;
    }
    
    public static Method findSetterMethod(final Class<?> containerClass, final String propertyName, final Class<?> propertyType) {
        final Method setter = setterMethodOrNull(containerClass, propertyName, propertyType);
        if (setter == null) {
            throw new PropertyNotFoundException(String.format(Locale.ROOT, "Could not locate setter method for property '%s' of class '%s'", propertyName, containerClass.getName()));
        }
        return setter;
    }
    
    private static Method setterOrNull(final Class<?>[] interfaces, final String propertyName, final Class<?> propertyType, final String likelyMethodName) {
        Method setter = null;
        for (int i = 0; setter == null && i < interfaces.length; ++i) {
            final Class<?> anInterface = interfaces[i];
            if (!shouldSkipInterfaceCheck(anInterface)) {
                setter = setterOrNull(anInterface, propertyName, propertyType, likelyMethodName);
                if (setter == null) {
                    setter = setterOrNull(anInterface.getInterfaces(), propertyName, propertyType, likelyMethodName);
                }
            }
        }
        return setter;
    }
    
    private static Method setterOrNull(final Class<?> theClass, final String propertyName, final Class propertyType, final String likelyMethodName) {
        try {
            return theClass.getDeclaredMethod(likelyMethodName, propertyType);
        }
        catch (final NoSuchMethodException ex) {
            Method potentialSetter = null;
            for (final Method method : theClass.getDeclaredMethods()) {
                final String methodName = method.getName();
                if (method.getParameterCount() == 1 && methodName.startsWith("set")) {
                    final String testOldMethod = methodName.substring(3);
                    final String testStdMethod = Introspector.decapitalize(testOldMethod);
                    if (testStdMethod.equals(propertyName) || testOldMethod.equals(propertyName)) {
                        potentialSetter = method;
                        if (propertyType == null) {
                            break;
                        }
                        if (method.getParameterTypes()[0].equals(propertyType)) {
                            break;
                        }
                    }
                }
            }
            return potentialSetter;
        }
    }
    
    private static String likelySetterMethodNameForProperty(final String propertyName) {
        final char firstCharacter = propertyName.charAt(0);
        if (Character.isLowerCase(firstCharacter)) {
            return "set" + Character.toUpperCase(firstCharacter) + propertyName.substring(1);
        }
        return "set" + propertyName;
    }
    
    public static Method findGetterMethodForFieldAccess(final Field field, final String propertyName) {
        for (final Method method : field.getDeclaringClass().getDeclaredMethods()) {
            if (method.getParameterCount() == 0) {
                if (!Modifier.isStatic(method.getModifiers())) {
                    if (method.getReturnType().isAssignableFrom(field.getType())) {
                        final String methodName = method.getName();
                        if (methodName.startsWith("get")) {
                            final String stemName = methodName.substring(3);
                            final String decapitalizedStemName = Introspector.decapitalize(stemName);
                            if (stemName.equals(propertyName) || decapitalizedStemName.equals(propertyName)) {
                                return method;
                            }
                        }
                        if (methodName.startsWith("is")) {
                            final String stemName = methodName.substring(2);
                            final String decapitalizedStemName = Introspector.decapitalize(stemName);
                            if (stemName.equals(propertyName) || decapitalizedStemName.equals(propertyName)) {
                                return method;
                            }
                        }
                    }
                }
            }
        }
        if (isRecord(field.getDeclaringClass())) {
            try {
                return field.getDeclaringClass().getMethod(field.getName(), ReflectHelper.NO_PARAM_SIGNATURE);
            }
            catch (final NoSuchMethodException ex) {}
        }
        return null;
    }
    
    public static boolean isRecord(final Class<?> declaringClass) {
        return ReflectHelper.RECORD_CLASS != null && ReflectHelper.RECORD_CLASS.isAssignableFrom(declaringClass);
    }
    
    public static Class<?>[] getRecordComponentTypes(final Class<?> javaType) {
        try {
            final Object[] recordComponents = (Object[])ReflectHelper.GET_RECORD_COMPONENTS.invoke(javaType, new Object[0]);
            final Class<?>[] componentTypes = new Class[recordComponents.length];
            for (int i = 0; i < recordComponents.length; ++i) {
                componentTypes[i] = (Class)ReflectHelper.GET_TYPE.invoke(recordComponents[i], new Object[0]);
            }
            return componentTypes;
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Could not determine the record components for: " + javaType.getName(), (Throwable)e);
        }
    }
    
    public static String[] getRecordComponentNames(final Class<?> javaType) {
        try {
            final Object[] recordComponents = (Object[])ReflectHelper.GET_RECORD_COMPONENTS.invoke(javaType, new Object[0]);
            final String[] componentNames = new String[recordComponents.length];
            for (int i = 0; i < recordComponents.length; ++i) {
                componentNames[i] = (String)ReflectHelper.GET_NAME.invoke(recordComponents[i], new Object[0]);
            }
            return componentNames;
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Could not determine the record components for: " + javaType.getName(), (Throwable)e);
        }
    }
    
    public static <T> Class<T> getClass(final Type type) {
        if (type == null) {
            return null;
        }
        if (type instanceof Class) {
            return (Class)type;
        }
        if (type instanceof ParameterizedType) {
            return (Class)((ParameterizedType)type).getRawType();
        }
        if (type instanceof TypeVariable) {
            return (Class<T>)getClass(((TypeVariable)type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return (Class<T>)getClass(((WildcardType)type).getUpperBounds()[0]);
        }
        throw new UnsupportedOperationException("Can't get java type class from type: " + type);
    }
    
    public static Class<?> getPropertyType(final Member member) {
        if (member instanceof Field) {
            return ((Field)member).getType();
        }
        if (member instanceof Method) {
            return ((Method)member).getReturnType();
        }
        throw new AssertionFailure("member should have been a method or field");
    }
    
    public static boolean isClass(final Class<?> resultClass) {
        return !resultClass.isArray() && !resultClass.isPrimitive() && !resultClass.isEnum() && !resultClass.isInterface();
    }
    
    static {
        NO_PARAM_SIGNATURE = ArrayHelper.EMPTY_CLASS_ARRAY;
        SINGLE_OBJECT_PARAM_SIGNATURE = new Class[] { Object.class };
        Method eq;
        Method hash;
        try {
            eq = extractEqualsMethod(Object.class);
            hash = extractHashCodeMethod(Object.class);
        }
        catch (final Exception e) {
            throw new AssertionFailure("Could not find Object.equals() or Object.hashCode()", e);
        }
        OBJECT_EQUALS = eq;
        OBJECT_HASHCODE = hash;
        Class<?> recordClass = null;
        Method getRecordComponents = null;
        Method getName = null;
        Method getType = null;
        try {
            recordClass = Class.forName("java.lang.Record");
            getRecordComponents = Class.class.getMethod("getRecordComponents", (Class<?>[])new Class[0]);
            final Class<?> recordComponentClass = Class.forName("java.lang.reflect.RecordComponent");
            getName = recordComponentClass.getMethod("getName", (Class<?>[])new Class[0]);
            getType = recordComponentClass.getMethod("getType", (Class<?>[])new Class[0]);
        }
        catch (final Exception ex) {}
        RECORD_CLASS = recordClass;
        GET_RECORD_COMPONENTS = getRecordComponents;
        GET_NAME = getName;
        GET_TYPE = getType;
    }
}
