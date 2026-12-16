// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.util.function.Function;
import java.util.HashMap;
import java.util.Objects;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.mutable.MutableObject;
import java.util.Iterator;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

public class ClassUtils
{
    private static final Comparator<Class<?>> COMPARATOR;
    public static final char PACKAGE_SEPARATOR_CHAR = '.';
    public static final String PACKAGE_SEPARATOR;
    public static final char INNER_CLASS_SEPARATOR_CHAR = '$';
    public static final String INNER_CLASS_SEPARATOR;
    private static final Map<String, Class<?>> namePrimitiveMap;
    private static final Map<Class<?>, Class<?>> primitiveWrapperMap;
    private static final Map<Class<?>, Class<?>> wrapperPrimitiveMap;
    private static final Map<String, String> abbreviationMap;
    private static final Map<String, String> reverseAbbreviationMap;
    
    public static Comparator<Class<?>> comparator() {
        return ClassUtils.COMPARATOR;
    }
    
    public static List<String> convertClassesToClassNames(final List<Class<?>> classes) {
        return (List<String>)((classes == null) ? null : classes.stream().map(e -> getName(e, null)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    public static List<Class<?>> convertClassNamesToClasses(final List<String> classNames) {
        if (classNames == null) {
            return null;
        }
        final List<Class<?>> classes = new ArrayList<Class<?>>(classNames.size());
        classNames.forEach(className -> {
            try {
                classes.add(Class.forName(className));
            }
            catch (final Exception ex) {
                classes.add(null);
            }
            return;
        });
        return classes;
    }
    
    public static String getAbbreviatedName(final Class<?> cls, final int lengthHint) {
        if (cls == null) {
            return "";
        }
        return getAbbreviatedName(cls.getName(), lengthHint);
    }
    
    public static String getAbbreviatedName(final String className, final int lengthHint) {
        if (lengthHint <= 0) {
            throw new IllegalArgumentException("len must be > 0");
        }
        if (className == null) {
            return "";
        }
        if (className.length() <= lengthHint) {
            return className;
        }
        final char[] abbreviated = className.toCharArray();
        int target = 0;
        for (int source = 0; source < abbreviated.length; abbreviated[target++] = abbreviated[source++]) {
            int runAheadTarget;
            for (runAheadTarget = target; source < abbreviated.length && abbreviated[source] != '.'; abbreviated[runAheadTarget++] = abbreviated[source++]) {}
            ++target;
            if (useFull(runAheadTarget, source, abbreviated.length, lengthHint) || target > runAheadTarget) {
                target = runAheadTarget;
            }
            if (source < abbreviated.length) {}
        }
        return new String(abbreviated, 0, target);
    }
    
    public static List<Class<?>> getAllInterfaces(final Class<?> cls) {
        if (cls == null) {
            return null;
        }
        final LinkedHashSet<Class<?>> interfacesFound = new LinkedHashSet<Class<?>>();
        getAllInterfaces(cls, interfacesFound);
        return new ArrayList<Class<?>>(interfacesFound);
    }
    
    private static void getAllInterfaces(Class<?> cls, final HashSet<Class<?>> interfacesFound) {
        while (cls != null) {
            final Class<?>[] interfaces2;
            final Class<?>[] interfaces = interfaces2 = cls.getInterfaces();
            for (final Class<?> i : interfaces2) {
                if (interfacesFound.add(i)) {
                    getAllInterfaces(i, interfacesFound);
                }
            }
            cls = cls.getSuperclass();
        }
    }
    
    public static List<Class<?>> getAllSuperclasses(final Class<?> cls) {
        if (cls == null) {
            return null;
        }
        final List<Class<?>> classes = new ArrayList<Class<?>>();
        for (Class<?> superclass = cls.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            classes.add(superclass);
        }
        return classes;
    }
    
    public static String getCanonicalName(final Class<?> cls) {
        return getCanonicalName(cls, "");
    }
    
    public static String getCanonicalName(final Class<?> cls, final String valueIfNull) {
        if (cls == null) {
            return valueIfNull;
        }
        final String canonicalName = cls.getCanonicalName();
        return (canonicalName == null) ? valueIfNull : canonicalName;
    }
    
    public static String getCanonicalName(final Object object) {
        return getCanonicalName(object, "");
    }
    
    public static String getCanonicalName(final Object object, final String valueIfNull) {
        if (object == null) {
            return valueIfNull;
        }
        final String canonicalName = object.getClass().getCanonicalName();
        return (canonicalName == null) ? valueIfNull : canonicalName;
    }
    
    private static String getCanonicalName(String className) {
        className = StringUtils.deleteWhitespace(className);
        if (className == null) {
            return null;
        }
        int dim = 0;
        while (className.startsWith("[")) {
            ++dim;
            className = className.substring(1);
        }
        if (dim < 1) {
            return className;
        }
        if (className.startsWith("L")) {
            className = className.substring(1, className.endsWith(";") ? (className.length() - 1) : className.length());
        }
        else if (!className.isEmpty()) {
            className = ClassUtils.reverseAbbreviationMap.get(className.substring(0, 1));
        }
        final StringBuilder canonicalClassNameBuffer = new StringBuilder(className);
        for (int i = 0; i < dim; ++i) {
            canonicalClassNameBuffer.append("[]");
        }
        return canonicalClassNameBuffer.toString();
    }
    
    public static Class<?> getClass(final ClassLoader classLoader, final String className) throws ClassNotFoundException {
        return getClass(classLoader, className, true);
    }
    
    public static Class<?> getClass(final ClassLoader classLoader, final String className, final boolean initialize) throws ClassNotFoundException {
        try {
            final Class<?> clazz = getPrimitiveClass(className);
            return (clazz != null) ? clazz : Class.forName(toCanonicalName(className), initialize, classLoader);
        }
        catch (final ClassNotFoundException ex) {
            final int lastDotIndex = className.lastIndexOf(46);
            if (lastDotIndex != -1) {
                try {
                    return getClass(classLoader, className.substring(0, lastDotIndex) + '$' + className.substring(lastDotIndex + 1), initialize);
                }
                catch (final ClassNotFoundException ex2) {}
            }
            throw ex;
        }
    }
    
    public static Class<?> getClass(final String className) throws ClassNotFoundException {
        return getClass(className, true);
    }
    
    public static Class<?> getClass(final String className, final boolean initialize) throws ClassNotFoundException {
        final ClassLoader contextCL = Thread.currentThread().getContextClassLoader();
        final ClassLoader loader = (contextCL == null) ? ClassUtils.class.getClassLoader() : contextCL;
        return getClass(loader, className, initialize);
    }
    
    public static <T> Class<T> getComponentType(final Class<T[]> cls) {
        return (Class<T>)((cls == null) ? null : cls.getComponentType());
    }
    
    public static String getName(final Class<?> cls) {
        return getName(cls, "");
    }
    
    public static String getName(final Class<?> cls, final String valueIfNull) {
        return (cls == null) ? valueIfNull : cls.getName();
    }
    
    public static String getName(final Object object) {
        return getName(object, "");
    }
    
    public static String getName(final Object object, final String valueIfNull) {
        return (object == null) ? valueIfNull : object.getClass().getName();
    }
    
    public static String getPackageCanonicalName(final Class<?> cls) {
        if (cls == null) {
            return "";
        }
        return getPackageCanonicalName(cls.getName());
    }
    
    public static String getPackageCanonicalName(final Object object, final String valueIfNull) {
        if (object == null) {
            return valueIfNull;
        }
        return getPackageCanonicalName(object.getClass().getName());
    }
    
    public static String getPackageCanonicalName(final String name) {
        return getPackageName(getCanonicalName(name));
    }
    
    public static String getPackageName(final Class<?> cls) {
        if (cls == null) {
            return "";
        }
        return getPackageName(cls.getName());
    }
    
    public static String getPackageName(final Object object, final String valueIfNull) {
        if (object == null) {
            return valueIfNull;
        }
        return getPackageName(object.getClass());
    }
    
    public static String getPackageName(String className) {
        if (StringUtils.isEmpty(className)) {
            return "";
        }
        while (className.charAt(0) == '[') {
            className = className.substring(1);
        }
        if (className.charAt(0) == 'L' && className.charAt(className.length() - 1) == ';') {
            className = className.substring(1);
        }
        final int i = className.lastIndexOf(46);
        if (i == -1) {
            return "";
        }
        return className.substring(0, i);
    }
    
    static Class<?> getPrimitiveClass(final String className) {
        return ClassUtils.namePrimitiveMap.get(className);
    }
    
    public static Method getPublicMethod(final Class<?> cls, final String methodName, final Class<?>... parameterTypes) throws NoSuchMethodException {
        final Method declaredMethod = cls.getMethod(methodName, parameterTypes);
        if (isPublic(declaredMethod.getDeclaringClass())) {
            return declaredMethod;
        }
        final List<Class<?>> candidateClasses = new ArrayList<Class<?>>(getAllInterfaces(cls));
        candidateClasses.addAll(getAllSuperclasses(cls));
        for (final Class<?> candidateClass : candidateClasses) {
            if (!isPublic(candidateClass)) {
                continue;
            }
            Method candidateMethod;
            try {
                candidateMethod = candidateClass.getMethod(methodName, parameterTypes);
            }
            catch (final NoSuchMethodException ex) {
                continue;
            }
            if (Modifier.isPublic(candidateMethod.getDeclaringClass().getModifiers())) {
                return candidateMethod;
            }
        }
        throw new NoSuchMethodException("Can't find a public method for " + methodName + " " + ArrayUtils.toString(parameterTypes));
    }
    
    public static String getShortCanonicalName(final Class<?> cls) {
        return (cls == null) ? "" : getShortCanonicalName(cls.getCanonicalName());
    }
    
    public static String getShortCanonicalName(final Object object, final String valueIfNull) {
        return (object == null) ? valueIfNull : getShortCanonicalName(object.getClass().getCanonicalName());
    }
    
    public static String getShortCanonicalName(final String canonicalName) {
        return getShortClassName(getCanonicalName(canonicalName));
    }
    
    public static String getShortClassName(final Class<?> cls) {
        if (cls == null) {
            return "";
        }
        return getShortClassName(cls.getName());
    }
    
    public static String getShortClassName(final Object object, final String valueIfNull) {
        if (object == null) {
            return valueIfNull;
        }
        return getShortClassName(object.getClass());
    }
    
    public static String getShortClassName(String className) {
        if (StringUtils.isEmpty(className)) {
            return "";
        }
        final StringBuilder arrayPrefix = new StringBuilder();
        if (className.startsWith("[")) {
            while (className.charAt(0) == '[') {
                className = className.substring(1);
                arrayPrefix.append("[]");
            }
            if (className.charAt(0) == 'L' && className.charAt(className.length() - 1) == ';') {
                className = className.substring(1, className.length() - 1);
            }
            if (ClassUtils.reverseAbbreviationMap.containsKey(className)) {
                className = ClassUtils.reverseAbbreviationMap.get(className);
            }
        }
        final int lastDotIdx = className.lastIndexOf(46);
        final int innerIdx = className.indexOf(36, (lastDotIdx == -1) ? 0 : (lastDotIdx + 1));
        String out = className.substring(lastDotIdx + 1);
        if (innerIdx != -1) {
            out = out.replace('$', '.');
        }
        return out + (Object)arrayPrefix;
    }
    
    public static String getSimpleName(final Class<?> cls) {
        return getSimpleName(cls, "");
    }
    
    public static String getSimpleName(final Class<?> cls, final String valueIfNull) {
        return (cls == null) ? valueIfNull : cls.getSimpleName();
    }
    
    public static String getSimpleName(final Object object) {
        return getSimpleName(object, "");
    }
    
    public static String getSimpleName(final Object object, final String valueIfNull) {
        return (object == null) ? valueIfNull : object.getClass().getSimpleName();
    }
    
    public static Iterable<Class<?>> hierarchy(final Class<?> type) {
        return hierarchy(type, Interfaces.EXCLUDE);
    }
    
    public static Iterable<Class<?>> hierarchy(final Class<?> type, final Interfaces interfacesBehavior) {
        final Iterable<Class<?>> classes = () -> {
            final MutableObject<Class<?>> next = new MutableObject<Class<?>>(type);
            return new Iterator<Class<?>>() {
                final /* synthetic */ MutableObject val$next;
                
                @Override
                public boolean hasNext() {
                    return this.val$next.getValue() != null;
                }
                
                @Override
                public Class<?> next() {
                    final Class<?> result = this.val$next.getValue();
                    this.val$next.setValue(result.getSuperclass());
                    return result;
                }
                
                @Override
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        };
        if (interfacesBehavior != Interfaces.INCLUDE) {
            return classes;
        }
        return () -> {
            final Set<Class<?>> seenInterfaces = new HashSet<Class<?>>();
            final Iterator<Class<?>> wrapped = classes.iterator();
            return new Iterator<Class<?>>() {
                Iterator<Class<?>> interfaces;
                final /* synthetic */ Iterator val$wrapped;
                final /* synthetic */ Set val$seenInterfaces;
                
                {
                    this.interfaces = Collections.emptyIterator();
                }
                
                @Override
                public boolean hasNext() {
                    return this.interfaces.hasNext() || this.val$wrapped.hasNext();
                }
                
                @Override
                public Class<?> next() {
                    if (this.interfaces.hasNext()) {
                        final Class<?> nextInterface = this.interfaces.next();
                        this.val$seenInterfaces.add(nextInterface);
                        return nextInterface;
                    }
                    final Class<?> nextSuperclass = this.val$wrapped.next();
                    final Set<Class<?>> currentInterfaces = new LinkedHashSet<Class<?>>();
                    this.walkInterfaces(currentInterfaces, nextSuperclass);
                    this.interfaces = currentInterfaces.iterator();
                    return nextSuperclass;
                }
                
                @Override
                public void remove() {
                    throw new UnsupportedOperationException();
                }
                
                private void walkInterfaces(final Set<Class<?>> addTo, final Class<?> c) {
                    for (final Class<?> iface : c.getInterfaces()) {
                        if (!this.val$seenInterfaces.contains(iface)) {
                            addTo.add(iface);
                        }
                        this.walkInterfaces(addTo, iface);
                    }
                }
            };
        };
    }
    
    public static boolean isAssignable(final Class<?> cls, final Class<?> toClass) {
        return isAssignable(cls, toClass, true);
    }
    
    public static boolean isAssignable(Class<?> cls, final Class<?> toClass, final boolean autoboxing) {
        if (toClass == null) {
            return false;
        }
        if (cls == null) {
            return !toClass.isPrimitive();
        }
        if (autoboxing) {
            if (cls.isPrimitive() && !toClass.isPrimitive()) {
                cls = primitiveToWrapper(cls);
                if (cls == null) {
                    return false;
                }
            }
            if (toClass.isPrimitive() && !cls.isPrimitive()) {
                cls = wrapperToPrimitive(cls);
                if (cls == null) {
                    return false;
                }
            }
        }
        if (cls.equals(toClass)) {
            return true;
        }
        if (!cls.isPrimitive()) {
            return toClass.isAssignableFrom(cls);
        }
        if (!toClass.isPrimitive()) {
            return false;
        }
        if (Integer.TYPE.equals(cls)) {
            return Long.TYPE.equals(toClass) || Float.TYPE.equals(toClass) || Double.TYPE.equals(toClass);
        }
        if (Long.TYPE.equals(cls)) {
            return Float.TYPE.equals(toClass) || Double.TYPE.equals(toClass);
        }
        if (Boolean.TYPE.equals(cls)) {
            return false;
        }
        if (Double.TYPE.equals(cls)) {
            return false;
        }
        if (Float.TYPE.equals(cls)) {
            return Double.TYPE.equals(toClass);
        }
        if (Character.TYPE.equals(cls) || Short.TYPE.equals(cls)) {
            return Integer.TYPE.equals(toClass) || Long.TYPE.equals(toClass) || Float.TYPE.equals(toClass) || Double.TYPE.equals(toClass);
        }
        return Byte.TYPE.equals(cls) && (Short.TYPE.equals(toClass) || Integer.TYPE.equals(toClass) || Long.TYPE.equals(toClass) || Float.TYPE.equals(toClass) || Double.TYPE.equals(toClass));
    }
    
    public static boolean isAssignable(final Class<?>[] classArray, final Class<?>... toClassArray) {
        return isAssignable(classArray, toClassArray, true);
    }
    
    public static boolean isAssignable(Class<?>[] classArray, Class<?>[] toClassArray, final boolean autoboxing) {
        if (!ArrayUtils.isSameLength(classArray, toClassArray)) {
            return false;
        }
        classArray = ArrayUtils.nullToEmpty(classArray);
        toClassArray = ArrayUtils.nullToEmpty(toClassArray);
        for (int i = 0; i < classArray.length; ++i) {
            if (!isAssignable(classArray[i], toClassArray[i], autoboxing)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isInnerClass(final Class<?> cls) {
        return cls != null && cls.getEnclosingClass() != null;
    }
    
    public static boolean isPrimitiveOrWrapper(final Class<?> type) {
        return type != null && (type.isPrimitive() || isPrimitiveWrapper(type));
    }
    
    public static boolean isPrimitiveWrapper(final Class<?> type) {
        return ClassUtils.wrapperPrimitiveMap.containsKey(type);
    }
    
    public static boolean isPublic(final Class<?> cls) {
        return Modifier.isPublic(cls.getModifiers());
    }
    
    public static Class<?>[] primitivesToWrappers(final Class<?>... classes) {
        if (classes == null) {
            return null;
        }
        if (classes.length == 0) {
            return classes;
        }
        final Class<?>[] convertedClasses = new Class[classes.length];
        Arrays.setAll(convertedClasses, i -> primitiveToWrapper(classes[i]));
        return convertedClasses;
    }
    
    public static Class<?> primitiveToWrapper(final Class<?> cls) {
        Class<?> convertedClass = cls;
        if (cls != null && cls.isPrimitive()) {
            convertedClass = ClassUtils.primitiveWrapperMap.get(cls);
        }
        return convertedClass;
    }
    
    private static String toCanonicalName(final String className) {
        String canonicalName = StringUtils.deleteWhitespace(className);
        Objects.requireNonNull(canonicalName, "className");
        if (canonicalName.endsWith("[]")) {
            final StringBuilder classNameBuffer = new StringBuilder();
            while (canonicalName.endsWith("[]")) {
                canonicalName = canonicalName.substring(0, canonicalName.length() - 2);
                classNameBuffer.append("[");
            }
            final String abbreviation = ClassUtils.abbreviationMap.get(canonicalName);
            if (abbreviation != null) {
                classNameBuffer.append(abbreviation);
            }
            else {
                classNameBuffer.append("L").append(canonicalName).append(";");
            }
            canonicalName = classNameBuffer.toString();
        }
        return canonicalName;
    }
    
    public static Class<?>[] toClass(final Object... array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_CLASS_ARRAY;
        }
        final Class<?>[] classes = new Class[array.length];
        Arrays.setAll(classes, i -> (array[i] == null) ? null : array[i].getClass());
        return classes;
    }
    
    private static boolean useFull(final int runAheadTarget, final int source, final int originalLength, final int desiredLength) {
        return source >= originalLength || runAheadTarget + originalLength - source <= desiredLength;
    }
    
    public static Class<?>[] wrappersToPrimitives(final Class<?>... classes) {
        if (classes == null) {
            return null;
        }
        if (classes.length == 0) {
            return classes;
        }
        final Class<?>[] convertedClasses = new Class[classes.length];
        Arrays.setAll(convertedClasses, i -> wrapperToPrimitive(classes[i]));
        return convertedClasses;
    }
    
    public static Class<?> wrapperToPrimitive(final Class<?> cls) {
        return ClassUtils.wrapperPrimitiveMap.get(cls);
    }
    
    @Deprecated
    public ClassUtils() {
    }
    
    static {
        COMPARATOR = ((o1, o2) -> Objects.compare(getName(o1), getName(o2), String::compareTo));
        PACKAGE_SEPARATOR = String.valueOf('.');
        INNER_CLASS_SEPARATOR = String.valueOf('$');
        (namePrimitiveMap = new HashMap<String, Class<?>>()).put(Boolean.TYPE.getSimpleName(), Boolean.TYPE);
        ClassUtils.namePrimitiveMap.put(Byte.TYPE.getSimpleName(), Byte.TYPE);
        ClassUtils.namePrimitiveMap.put(Character.TYPE.getSimpleName(), Character.TYPE);
        ClassUtils.namePrimitiveMap.put(Double.TYPE.getSimpleName(), Double.TYPE);
        ClassUtils.namePrimitiveMap.put(Float.TYPE.getSimpleName(), Float.TYPE);
        ClassUtils.namePrimitiveMap.put(Integer.TYPE.getSimpleName(), Integer.TYPE);
        ClassUtils.namePrimitiveMap.put(Long.TYPE.getSimpleName(), Long.TYPE);
        ClassUtils.namePrimitiveMap.put(Short.TYPE.getSimpleName(), Short.TYPE);
        ClassUtils.namePrimitiveMap.put(Void.TYPE.getSimpleName(), Void.TYPE);
        (primitiveWrapperMap = new HashMap<Class<?>, Class<?>>()).put(Boolean.TYPE, Boolean.class);
        ClassUtils.primitiveWrapperMap.put(Byte.TYPE, Byte.class);
        ClassUtils.primitiveWrapperMap.put(Character.TYPE, Character.class);
        ClassUtils.primitiveWrapperMap.put(Short.TYPE, Short.class);
        ClassUtils.primitiveWrapperMap.put(Integer.TYPE, Integer.class);
        ClassUtils.primitiveWrapperMap.put(Long.TYPE, Long.class);
        ClassUtils.primitiveWrapperMap.put(Double.TYPE, Double.class);
        ClassUtils.primitiveWrapperMap.put(Float.TYPE, Float.class);
        ClassUtils.primitiveWrapperMap.put(Void.TYPE, Void.TYPE);
        wrapperPrimitiveMap = new HashMap<Class<?>, Class<?>>();
        ClassUtils.primitiveWrapperMap.forEach((primitiveClass, wrapperClass) -> {
            if (!primitiveClass.equals(wrapperClass)) {
                ClassUtils.wrapperPrimitiveMap.put(wrapperClass, primitiveClass);
            }
            return;
        });
        final Map<String, String> map = new HashMap<String, String>();
        map.put("int", "I");
        map.put("boolean", "Z");
        map.put("float", "F");
        map.put("long", "J");
        map.put("short", "S");
        map.put("byte", "B");
        map.put("double", "D");
        map.put("char", "C");
        abbreviationMap = Collections.unmodifiableMap((Map<? extends String, ? extends String>)map);
        reverseAbbreviationMap = Collections.unmodifiableMap((Map<? extends String, ? extends String>)map.entrySet().stream().collect(Collectors.toMap((Function<? super Object, ? extends K>)Map.Entry::getValue, (Function<? super Object, ? extends V>)Map.Entry::getKey)));
    }
    
    public enum Interfaces
    {
        INCLUDE, 
        EXCLUDE;
    }
}
