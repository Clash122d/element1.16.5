// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.net.URL;
import java.io.IOException;
import java.io.File;
import ru.elementcraft.commons.__libraries__.jodd.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.jar.JarFile;
import java.lang.annotation.Annotation;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.Array;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.security.AccessController;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.LinkedHashSet;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class ClassUtil
{
    public static final Class[] EMPTY_CLASS_ARRAY;
    public static final String METHOD_GET_PREFIX = "get";
    public static final String METHOD_IS_PREFIX = "is";
    public static final String METHOD_SET_PREFIX = "set";
    private static ReflectUtilSecurityManager SECURITY_MANAGER;
    
    public static <T> Class<T>[] emptyClassArray() {
        return ClassUtil.EMPTY_CLASS_ARRAY;
    }
    
    public static Method findMethod(final Class c, final String methodName) {
        return findDeclaredMethod(c, methodName, true);
    }
    
    public static Method findDeclaredMethod(final Class c, final String methodName) {
        return findDeclaredMethod(c, methodName, false);
    }
    
    private static Method findDeclaredMethod(final Class c, final String methodName, final boolean publicOnly) {
        if (methodName == null || c == null) {
            return null;
        }
        final Method[] array;
        final Method[] ms = array = (publicOnly ? c.getMethods() : c.getDeclaredMethods());
        for (final Method m : array) {
            if (m.getName().equals(methodName)) {
                return m;
            }
        }
        return null;
    }
    
    public static <T> Constructor<T> findConstructor(final Class<T> clazz, final Class<?>... parameterTypes) {
        final Constructor<?>[] constructors2;
        final Constructor<?>[] constructors = constructors2 = clazz.getConstructors();
        for (final Constructor<?> constructor : constructors2) {
            final Class<?>[] pts = constructor.getParameterTypes();
            if (isAllAssignableFrom(pts, parameterTypes)) {
                return (Constructor<T>)constructor;
            }
        }
        return null;
    }
    
    public static boolean isAllAssignableFrom(final Class<?>[] typesTarget, final Class<?>[] typesFrom) {
        if (typesTarget.length == typesFrom.length) {
            for (int i = 0; i < typesTarget.length; ++i) {
                if (!typesTarget[i].isAssignableFrom(typesFrom[i])) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    public static Class[] getClasses(final Object... objects) {
        if (objects.length == 0) {
            return ClassUtil.EMPTY_CLASS_ARRAY;
        }
        final Class[] result = new Class[objects.length];
        for (int i = 0; i < objects.length; ++i) {
            if (objects[i] != null) {
                result[i] = objects[i].getClass();
            }
        }
        return result;
    }
    
    public static boolean isTypeOf(final Class<?> lookupClass, final Class<?> targetClass) {
        return targetClass != null && lookupClass != null && targetClass.isAssignableFrom(lookupClass);
    }
    
    public static boolean isInstanceOf(final Object object, final Class target) {
        return object != null && target != null && target.isInstance(object);
    }
    
    public static Class[] resolveAllInterfaces(final Class type) {
        final Set<Class> bag = new LinkedHashSet<Class>();
        _resolveAllInterfaces(type, bag);
        return bag.toArray(new Class[0]);
    }
    
    private static void _resolveAllInterfaces(final Class type, final Set<Class> bag) {
        final Class[] interfaces = type.getInterfaces();
        Collections.addAll(bag, (Class[])interfaces);
        for (final Class iface : interfaces) {
            _resolveAllInterfaces(iface, bag);
        }
        final Class superClass = type.getSuperclass();
        if (superClass == null) {
            return;
        }
        if (superClass == Object.class) {
            return;
        }
        _resolveAllInterfaces(type.getSuperclass(), bag);
    }
    
    public static Class[] resolveAllSuperclasses(Class type) {
        final List<Class> list = new ArrayList<Class>();
        while (true) {
            type = type.getSuperclass();
            if (type == null || type == Object.class) {
                break;
            }
            list.add(type);
        }
        return list.toArray(new Class[0]);
    }
    
    public static Method[] getAccessibleMethods(final Class clazz) {
        return getAccessibleMethods(clazz, Object.class);
    }
    
    public static Method[] getAccessibleMethods(Class clazz, final Class limit) {
        final Package topPackage = clazz.getPackage();
        final List<Method> methodList = new ArrayList<Method>();
        final int topPackageHash = (topPackage == null) ? 0 : topPackage.hashCode();
        boolean top = true;
        while (true) {
            while (clazz != null) {
                final Method[] declaredMethods2;
                final Method[] declaredMethods = declaredMethods2 = clazz.getDeclaredMethods();
                for (final Method method : declaredMethods2) {
                    if (!Modifier.isVolatile(method.getModifiers())) {
                        if (top) {
                            methodList.add(method);
                        }
                        else {
                            final int modifier = method.getModifiers();
                            if (!Modifier.isPrivate(modifier)) {
                                if (!Modifier.isAbstract(modifier)) {
                                    if (Modifier.isPublic(modifier)) {
                                        addMethodIfNotExist(methodList, method);
                                    }
                                    else if (Modifier.isProtected(modifier)) {
                                        addMethodIfNotExist(methodList, method);
                                    }
                                    else {
                                        final Package pckg = method.getDeclaringClass().getPackage();
                                        final int pckgHash = (pckg == null) ? 0 : pckg.hashCode();
                                        if (pckgHash == topPackageHash) {
                                            addMethodIfNotExist(methodList, method);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                top = false;
                if ((clazz = clazz.getSuperclass()) == limit) {
                    final Method[] methods = new Method[methodList.size()];
                    for (int i = 0; i < methods.length; ++i) {
                        methods[i] = methodList.get(i);
                    }
                    return methods;
                }
            }
            continue;
        }
    }
    
    private static void addMethodIfNotExist(final List<Method> allMethods, final Method newMethod) {
        for (final Method m : allMethods) {
            if (compareSignatures(m, newMethod)) {
                return;
            }
        }
        allMethods.add(newMethod);
    }
    
    public static Field[] getAccessibleFields(final Class clazz) {
        return getAccessibleFields(clazz, Object.class);
    }
    
    public static Field[] getAccessibleFields(Class clazz, final Class limit) {
        final Package topPackage = clazz.getPackage();
        final List<Field> fieldList = new ArrayList<Field>();
        final int topPackageHash = (topPackage == null) ? 0 : topPackage.hashCode();
        boolean top = true;
        while (true) {
            while (clazz != null) {
                final Field[] declaredFields2;
                final Field[] declaredFields = declaredFields2 = clazz.getDeclaredFields();
                for (final Field field : declaredFields2) {
                    if (top) {
                        fieldList.add(field);
                    }
                    else {
                        final int modifier = field.getModifiers();
                        if (!Modifier.isPrivate(modifier)) {
                            if (Modifier.isPublic(modifier)) {
                                addFieldIfNotExist(fieldList, field);
                            }
                            else if (Modifier.isProtected(modifier)) {
                                addFieldIfNotExist(fieldList, field);
                            }
                            else {
                                final Package pckg = field.getDeclaringClass().getPackage();
                                final int pckgHash = (pckg == null) ? 0 : pckg.hashCode();
                                if (pckgHash == topPackageHash) {
                                    addFieldIfNotExist(fieldList, field);
                                }
                            }
                        }
                    }
                }
                top = false;
                if ((clazz = clazz.getSuperclass()) == limit) {
                    final Field[] fields = new Field[fieldList.size()];
                    for (int i = 0; i < fields.length; ++i) {
                        fields[i] = fieldList.get(i);
                    }
                    return fields;
                }
            }
            continue;
        }
    }
    
    private static void addFieldIfNotExist(final List<Field> allFields, final Field newField) {
        for (final Field f : allFields) {
            if (compareSignatures(f, newField)) {
                return;
            }
        }
        allFields.add(newField);
    }
    
    public static Method[] getSupportedMethods(final Class clazz) {
        return getSupportedMethods(clazz, Object.class);
    }
    
    public static Method[] getSupportedMethods(final Class clazz, final Class limit) {
        final ArrayList<Method> supportedMethods = new ArrayList<Method>();
        for (Class c = clazz; c != limit && c != null; c = c.getSuperclass()) {
            final Method[] declaredMethods;
            final Method[] methods = declaredMethods = c.getDeclaredMethods();
            for (final Method method : declaredMethods) {
                boolean found = false;
                for (final Method supportedMethod : supportedMethods) {
                    if (compareSignatures(method, supportedMethod)) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    supportedMethods.add(method);
                }
            }
        }
        return supportedMethods.toArray(new Method[0]);
    }
    
    public static Field[] getSupportedFields(final Class clazz) {
        return getSupportedFields(clazz, Object.class);
    }
    
    public static Field[] getSupportedFields(final Class clazz, final Class limit) {
        final ArrayList<Field> supportedFields = new ArrayList<Field>();
        for (Class c = clazz; c != limit && c != null; c = c.getSuperclass()) {
            final Field[] declaredFields;
            final Field[] fields = declaredFields = c.getDeclaredFields();
            for (final Field field : declaredFields) {
                boolean found = false;
                for (final Field supportedField : supportedFields) {
                    if (compareSignatures(field, supportedField)) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    supportedFields.add(field);
                }
            }
        }
        return supportedFields.toArray(new Field[0]);
    }
    
    public static boolean compareDeclarations(final Method first, final Method second) {
        return first.getReturnType() == second.getReturnType() && compareSignatures(first, second);
    }
    
    public static boolean compareSignatures(final Method first, final Method second) {
        return first.getName().equals(second.getName()) && compareParameters(first.getParameterTypes(), second.getParameterTypes());
    }
    
    public static boolean compareSignatures(final Constructor first, final Constructor second) {
        return first.getName().equals(second.getName()) && compareParameters(first.getParameterTypes(), second.getParameterTypes());
    }
    
    public static boolean compareSignatures(final Field first, final Field second) {
        return first.getName().equals(second.getName());
    }
    
    public static boolean compareParameters(final Class[] first, final Class[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }
    
    public static void forceAccess(final AccessibleObject accObject) {
        try {
            if (System.getSecurityManager() == null) {
                accObject.setAccessible(true);
            }
            else {
                AccessController.doPrivileged(() -> {
                    accObject.setAccessible(true);
                    return null;
                });
            }
        }
        catch (final RuntimeException ex) {}
    }
    
    public static boolean isPublic(final Member member) {
        return Modifier.isPublic(member.getModifiers());
    }
    
    public static boolean isPublicPublic(final Member member) {
        return Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers());
    }
    
    public static boolean isPublic(final Class c) {
        return Modifier.isPublic(c.getModifiers());
    }
    
    public static <T> T newInstance(final Class<T> clazz, final Object... params) throws InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        if (params.length == 0) {
            return newInstance(clazz);
        }
        final Class<?>[] paramTypes = getClasses(params);
        final Constructor<?> constructor = findConstructor((Class<?>)clazz, paramTypes);
        if (constructor == null) {
            throw new InstantiationException("No constructor matched parameter types.");
        }
        return (T)constructor.newInstance(params);
    }
    
    public static <T> T newInstance(final Class<T> type) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        if (type.isPrimitive()) {
            if (type == Integer.TYPE) {
                return (T)Integer.valueOf(0);
            }
            if (type == Long.TYPE) {
                return (T)Long.valueOf(0L);
            }
            if (type == Boolean.TYPE) {
                return (T)Boolean.FALSE;
            }
            if (type == Float.TYPE) {
                return (T)Float.valueOf(0.0f);
            }
            if (type == Double.TYPE) {
                return (T)Double.valueOf(0.0);
            }
            if (type == Byte.TYPE) {
                return (T)0;
            }
            if (type == Short.TYPE) {
                return (T)0;
            }
            if (type == Character.TYPE) {
                return (T)Character.valueOf('\0');
            }
            throw new IllegalArgumentException("Invalid primitive: " + type);
        }
        else {
            if (type.getName().startsWith("java.")) {
                if (type == Integer.class) {
                    return (T)Integer.valueOf(0);
                }
                if (type == String.class) {
                    return (T)"";
                }
                if (type == Long.class) {
                    return (T)Long.valueOf(0L);
                }
                if (type == Boolean.class) {
                    return (T)Boolean.FALSE;
                }
                if (type == Float.class) {
                    return (T)Float.valueOf(0.0f);
                }
                if (type == Double.class) {
                    return (T)Double.valueOf(0.0);
                }
                if (type == Map.class) {
                    return (T)new HashMap();
                }
                if (type == List.class) {
                    return (T)new ArrayList();
                }
                if (type == Set.class) {
                    return (T)new HashSet();
                }
                if (type == Collection.class) {
                    return (T)new ArrayList();
                }
                if (type == Byte.class) {
                    return (T)0;
                }
                if (type == Short.class) {
                    return (T)0;
                }
                if (type == Character.class) {
                    return (T)Character.valueOf('\0');
                }
            }
            if (type.isEnum()) {
                return type.getEnumConstants()[0];
            }
            if (type.isArray()) {
                return (T)Array.newInstance(type.getComponentType(), 0);
            }
            final Constructor<T> declaredConstructor = type.getDeclaredConstructor((Class<?>[])new Class[0]);
            forceAccess(declaredConstructor);
            return declaredConstructor.newInstance(new Object[0]);
        }
    }
    
    public static boolean isAssignableFrom(final Member member1, final Member member2) {
        return member1.getDeclaringClass().isAssignableFrom(member2.getDeclaringClass());
    }
    
    public static Class[] getSuperclasses(final Class type) {
        int i = 0;
        for (Class x = type.getSuperclass(); x != null; x = x.getSuperclass()) {
            ++i;
        }
        final Class[] result = new Class[i];
        i = 0;
        for (Class x2 = type.getSuperclass(); x2 != null; x2 = x2.getSuperclass()) {
            result[i] = x2;
            ++i;
        }
        return result;
    }
    
    public static boolean isUserDefinedMethod(final Method method) {
        return method.getDeclaringClass() != Object.class;
    }
    
    public static boolean isObjectMethod(final Method method) {
        return method.getDeclaringClass() == Object.class;
    }
    
    public static boolean isBeanProperty(final Method method) {
        if (isObjectMethod(method)) {
            return false;
        }
        final String methodName = method.getName();
        final Class returnType = method.getReturnType();
        final Class[] paramTypes = method.getParameterTypes();
        if (methodName.startsWith("get")) {
            if (returnType != null && paramTypes.length == 0) {
                return true;
            }
        }
        else if (methodName.startsWith("is")) {
            if (returnType != null && paramTypes.length == 0) {
                return true;
            }
        }
        else if (methodName.startsWith("set") && paramTypes.length == 1) {
            return true;
        }
        return false;
    }
    
    public static boolean isBeanPropertyGetter(final Method method) {
        return getBeanPropertyGetterPrefixLength(method) != 0;
    }
    
    private static int getBeanPropertyGetterPrefixLength(final Method method) {
        if (isObjectMethod(method)) {
            return 0;
        }
        final String methodName = method.getName();
        final Class returnType = method.getReturnType();
        final Class[] paramTypes = method.getParameterTypes();
        if (methodName.startsWith("get")) {
            if (returnType != null && paramTypes.length == 0) {
                return 3;
            }
        }
        else if (methodName.startsWith("is") && returnType != null && paramTypes.length == 0) {
            return 2;
        }
        return 0;
    }
    
    public static String getBeanPropertyGetterName(final Method method) {
        final int prefixLength = getBeanPropertyGetterPrefixLength(method);
        if (prefixLength == 0) {
            return null;
        }
        final String methodName = method.getName().substring(prefixLength);
        return StringUtil.decapitalize(methodName);
    }
    
    public static boolean isBeanPropertySetter(final Method method) {
        return getBeanPropertySetterPrefixLength(method) != 0;
    }
    
    private static int getBeanPropertySetterPrefixLength(final Method method) {
        if (isObjectMethod(method)) {
            return 0;
        }
        final String methodName = method.getName();
        final Class[] paramTypes = method.getParameterTypes();
        if (methodName.startsWith("set") && paramTypes.length == 1) {
            return 3;
        }
        return 0;
    }
    
    public static String getBeanPropertySetterName(final Method method) {
        final int prefixLength = getBeanPropertySetterPrefixLength(method);
        if (prefixLength == 0) {
            return null;
        }
        final String methodName = method.getName().substring(prefixLength);
        return StringUtil.decapitalize(methodName);
    }
    
    public static Class getComponentType(final Type type, final int index) {
        return getComponentType(type, null, index);
    }
    
    public static Class getComponentType(final Type type, final Class implClass, int index) {
        final Class[] componentTypes = getComponentTypes(type, implClass);
        if (componentTypes == null) {
            return null;
        }
        if (index < 0) {
            index += componentTypes.length;
        }
        if (index >= componentTypes.length) {
            return null;
        }
        return componentTypes[index];
    }
    
    public static Class[] getComponentTypes(final Type type) {
        return getComponentTypes(type, null);
    }
    
    public static Class[] getComponentTypes(final Type type, final Class implClass) {
        if (type instanceof Class) {
            final Class clazz = (Class)type;
            if (clazz.isArray()) {
                return new Class[] { clazz.getComponentType() };
            }
        }
        else if (type instanceof ParameterizedType) {
            final ParameterizedType pt = (ParameterizedType)type;
            final Type[] generics = pt.getActualTypeArguments();
            if (generics.length == 0) {
                return null;
            }
            final Class[] types = new Class[generics.length];
            for (int i = 0; i < generics.length; ++i) {
                types[i] = getRawType(generics[i], implClass);
            }
            return types;
        }
        else if (type instanceof GenericArrayType) {
            final GenericArrayType gat = (GenericArrayType)type;
            final Class rawType = getRawType(gat.getGenericComponentType(), implClass);
            if (rawType == null) {
                return null;
            }
            return new Class[] { rawType };
        }
        return null;
    }
    
    public static Class[] getGenericSupertypes(final Class type) {
        return getComponentTypes(type.getGenericSuperclass());
    }
    
    public static Class getGenericSupertype(final Class type, final int index) {
        return getComponentType(type.getGenericSuperclass(), index);
    }
    
    public static Class getRawType(final Type type) {
        return getRawType(type, null);
    }
    
    public static Class<?> getRawType(final Type type, final Class implClass) {
        if (type instanceof Class) {
            return (Class)type;
        }
        if (type instanceof ParameterizedType) {
            final ParameterizedType pType = (ParameterizedType)type;
            return getRawType(pType.getRawType(), implClass);
        }
        if (type instanceof WildcardType) {
            final WildcardType wType = (WildcardType)type;
            final Type[] lowerTypes = wType.getLowerBounds();
            if (lowerTypes.length > 0) {
                return getRawType(lowerTypes[0], implClass);
            }
            final Type[] upperTypes = wType.getUpperBounds();
            if (upperTypes.length != 0) {
                return getRawType(upperTypes[0], implClass);
            }
            return Object.class;
        }
        else {
            if (type instanceof GenericArrayType) {
                final Type genericComponentType = ((GenericArrayType)type).getGenericComponentType();
                final Class<?> rawType = getRawType(genericComponentType, implClass);
                return Array.newInstance(rawType, 0).getClass();
            }
            if (!(type instanceof TypeVariable)) {
                return null;
            }
            final TypeVariable<?> varType = (TypeVariable<?>)type;
            if (implClass != null) {
                final Type resolvedType = resolveVariable(varType, implClass);
                if (resolvedType != null) {
                    return getRawType(resolvedType, null);
                }
            }
            final Type[] boundsTypes = varType.getBounds();
            if (boundsTypes.length == 0) {
                return Object.class;
            }
            return getRawType(boundsTypes[0], implClass);
        }
    }
    
    public static Type resolveVariable(final TypeVariable variable, final Class implClass) {
        final Class rawType = getRawType(implClass, null);
        int index = ArraysUtil.indexOf(rawType.getTypeParameters(), variable);
        if (index >= 0) {
            return variable;
        }
        final Class[] interfaces = rawType.getInterfaces();
        final Type[] genericInterfaces = rawType.getGenericInterfaces();
        for (int i = 0; i <= interfaces.length; ++i) {
            Class rawInterface;
            if (i < interfaces.length) {
                rawInterface = interfaces[i];
            }
            else {
                rawInterface = rawType.getSuperclass();
                if (rawInterface == null) {
                    continue;
                }
            }
            final Type resolved = resolveVariable(variable, rawInterface);
            if (resolved instanceof Class || resolved instanceof ParameterizedType) {
                return resolved;
            }
            if (resolved instanceof TypeVariable) {
                final TypeVariable typeVariable = (TypeVariable)resolved;
                index = ArraysUtil.indexOf(rawInterface.getTypeParameters(), typeVariable);
                if (index < 0) {
                    throw new IllegalArgumentException("Invalid type variable:" + typeVariable);
                }
                final Type type = (i < genericInterfaces.length) ? genericInterfaces[i] : rawType.getGenericSuperclass();
                if (type instanceof Class) {
                    return Object.class;
                }
                if (type instanceof ParameterizedType) {
                    return ((ParameterizedType)type).getActualTypeArguments()[index];
                }
                throw new IllegalArgumentException("Unsupported type: " + type);
            }
        }
        return null;
    }
    
    public static String typeToString(final Type type) {
        final StringBuilder sb = new StringBuilder();
        typeToString(sb, type, new HashSet<Type>());
        return sb.toString();
    }
    
    private static void typeToString(final StringBuilder sb, final Type type, final Set<Type> visited) {
        if (type instanceof ParameterizedType) {
            final ParameterizedType parameterizedType = (ParameterizedType)type;
            final Class<?> rawType = (Class<?>)parameterizedType.getRawType();
            sb.append(rawType.getName());
            boolean first = true;
            for (final Type typeArg : parameterizedType.getActualTypeArguments()) {
                if (first) {
                    first = false;
                }
                else {
                    sb.append(", ");
                }
                sb.append('<');
                typeToString(sb, typeArg, visited);
                sb.append('>');
            }
        }
        else if (type instanceof WildcardType) {
            final WildcardType wildcardType = (WildcardType)type;
            sb.append('?');
            Type bound;
            if (wildcardType.getLowerBounds().length != 0) {
                sb.append(" super ");
                bound = wildcardType.getLowerBounds()[0];
            }
            else {
                sb.append(" extends ");
                bound = wildcardType.getUpperBounds()[0];
            }
            typeToString(sb, bound, visited);
        }
        else if (type instanceof TypeVariable) {
            final TypeVariable<?> typeVariable = (TypeVariable<?>)type;
            sb.append(typeVariable.getName());
            if (!visited.contains(type)) {
                visited.add(type);
                sb.append(" extends ");
                boolean first2 = true;
                for (final Type bound2 : typeVariable.getBounds()) {
                    if (first2) {
                        first2 = false;
                    }
                    else {
                        sb.append(" & ");
                    }
                    typeToString(sb, bound2, visited);
                }
                visited.remove(type);
            }
        }
        else if (type instanceof GenericArrayType) {
            final GenericArrayType genericArrayType = (GenericArrayType)type;
            typeToString(genericArrayType.getGenericComponentType());
            sb.append(genericArrayType.getGenericComponentType());
            sb.append("[]");
        }
        else {
            if (!(type instanceof Class)) {
                throw new IllegalArgumentException("Unsupported type: " + type);
            }
            final Class<?> typeClass = (Class<?>)type;
            sb.append(typeClass.getName());
        }
    }
    
    public static Object readAnnotationValue(final Annotation annotation, final String name) {
        try {
            final Method method = annotation.annotationType().getDeclaredMethod(name, (Class<?>[])new Class[0]);
            return method.invoke(annotation, new Object[0]);
        }
        catch (final Exception ignore) {
            return null;
        }
    }
    
    public static Class getCallerClass(int framesToSkip) {
        if (ClassUtil.SECURITY_MANAGER != null) {
            return ClassUtil.SECURITY_MANAGER.getCallerClass(framesToSkip);
        }
        final StackTraceElement[] stackTraceElements = new Throwable().getStackTrace();
        if (framesToSkip >= 2) {
            framesToSkip += 4;
        }
        final String className = stackTraceElements[framesToSkip].getClassName();
        try {
            return Thread.currentThread().getContextClassLoader().loadClass(className);
        }
        catch (final ClassNotFoundException cnfex) {
            throw new UnsupportedOperationException(className + " not found.");
        }
    }
    
    public static Class getCallerClass() {
        String className = null;
        final StackTraceElement[] stackTrace;
        final StackTraceElement[] stackTraceElements = stackTrace = new Throwable().getStackTrace();
        for (final StackTraceElement stackTraceElement : stackTrace) {
            className = stackTraceElement.getClassName();
            final String methodName = stackTraceElement.getMethodName();
            if (methodName.equals("loadClass")) {
                if (!className.contains(ClassLoaderStrategy.class.getSimpleName())) {
                    if (!className.equals(ClassLoaderUtil.class.getName())) {
                        break;
                    }
                }
            }
            else if (!methodName.equals("getCallerClass")) {
                break;
            }
        }
        try {
            return Thread.currentThread().getContextClassLoader().loadClass(className);
        }
        catch (final ClassNotFoundException cnfex) {
            throw new UnsupportedOperationException(className + " not found.");
        }
    }
    
    public static Class findEnum(Class target) {
        if (target.isPrimitive()) {
            return null;
        }
        while (target != Object.class) {
            if (target.isEnum()) {
                return target;
            }
            target = target.getSuperclass();
        }
        return null;
    }
    
    public static Class<?> childClassOf(final Class<?> parentClass, final Object instance) {
        if (instance == null || instance == Object.class) {
            return null;
        }
        if (parentClass != null && parentClass.isInterface()) {
            return null;
        }
        Class<?> childClass = instance.getClass();
        while (true) {
            final Class<?> parent = childClass.getSuperclass();
            if (parent == parentClass) {
                return childClass;
            }
            if (parent == null) {
                return null;
            }
            childClass = parent;
        }
    }
    
    public static JarFile jarFileOf(final Class<?> klass) {
        final URL url = klass.getResource("/" + klass.getName().replace('.', '/') + ".class");
        if (url == null) {
            return null;
        }
        final String s = url.getFile();
        final int beginIndex = s.indexOf("file:") + "file:".length();
        int endIndex = s.indexOf(".jar!");
        if (endIndex == -1) {
            return null;
        }
        endIndex += ".jar".length();
        String f = s.substring(beginIndex, endIndex);
        f = URLDecoder.decode(f, StandardCharsets.UTF_8);
        final File file = new File(f);
        try {
            return file.exists() ? new JarFile(file) : null;
        }
        catch (final IOException e) {
            throw new IllegalStateException(e);
        }
    }
    
    public static String convertClassNameToFileName(Class clazz) {
        if (clazz.isArray()) {
            clazz = clazz.getComponentType();
        }
        return convertClassNameToFileName(clazz.getName());
    }
    
    public static String convertClassNameToFileName(final String className) {
        return className.replace('.', '/') + ".class";
    }
    
    public static String getShortClassName(final Class clazz) {
        return getShortClassName(clazz, 1);
    }
    
    public static String getShortClassName(final Class clazz, final int shortUpTo) {
        final String[] chunks = StringUtil.splitc(clazz.getName(), '.');
        final StringBuilder stringBand = new StringBuilder();
        int ndx = chunks.length - shortUpTo;
        if (ndx < 0) {
            ndx = 0;
        }
        for (int i = 0; i < ndx; ++i) {
            if (i > 0) {
                stringBand.append('.');
            }
            stringBand.append(chunks[i].charAt(0));
        }
        for (int i = ndx; i < chunks.length; ++i) {
            if (i > 0) {
                stringBand.append('.');
            }
            stringBand.append(chunks[i]);
        }
        return stringBand.toString();
    }
    
    public static boolean isKotlinClass(final Class type) {
        final Annotation[] annotations2;
        final Annotation[] annotations = annotations2 = type.getAnnotations();
        for (final Annotation annotation : annotations2) {
            if (annotation.annotationType().getName().equals("kotlin.Metadata")) {
                return true;
            }
        }
        return false;
    }
    
    static {
        EMPTY_CLASS_ARRAY = new Class[0];
        try {
            ClassUtil.SECURITY_MANAGER = new ReflectUtilSecurityManager();
        }
        catch (final Exception ex) {
            ClassUtil.SECURITY_MANAGER = null;
        }
    }
    
    private static class ReflectUtilSecurityManager extends SecurityManager
    {
        public Class getCallerClass(final int callStackDepth) {
            return this.getClassContext()[callStackDepth + 1];
        }
    }
}
