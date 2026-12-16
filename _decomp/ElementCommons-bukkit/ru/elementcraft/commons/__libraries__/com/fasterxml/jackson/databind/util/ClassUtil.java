// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util;

import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.lang.reflect.Field;
import java.util.EnumMap;
import java.util.EnumSet;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JacksonException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;
import java.lang.reflect.Constructor;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import java.io.IOException;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.NoClass;
import java.util.Map;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import java.util.Iterator;
import java.lang.annotation.Annotation;

public final class ClassUtil
{
    private static final Class<?> CLS_OBJECT;
    private static final Annotation[] NO_ANNOTATIONS;
    private static final Ctor[] NO_CTORS;
    private static final Iterator<?> EMPTY_ITERATOR;
    
    public static <T> Iterator<T> emptyIterator() {
        return (Iterator<T>)ClassUtil.EMPTY_ITERATOR;
    }
    
    public static List<JavaType> findSuperTypes(final JavaType type, final Class<?> endBefore, final boolean addClassItself) {
        if (type == null || type.hasRawClass(endBefore) || type.hasRawClass(Object.class)) {
            return Collections.emptyList();
        }
        final List<JavaType> result = new ArrayList<JavaType>(8);
        _addSuperTypes(type, endBefore, result, addClassItself);
        return result;
    }
    
    public static List<Class<?>> findRawSuperTypes(final Class<?> cls, final Class<?> endBefore, final boolean addClassItself) {
        if (cls == null || cls == endBefore || cls == Object.class) {
            return Collections.emptyList();
        }
        final List<Class<?>> result = new ArrayList<Class<?>>(8);
        _addRawSuperTypes(cls, endBefore, result, addClassItself);
        return result;
    }
    
    public static List<Class<?>> findSuperClasses(Class<?> cls, final Class<?> endBefore, final boolean addClassItself) {
        final List<Class<?>> result = new ArrayList<Class<?>>(8);
        if (cls != null && cls != endBefore) {
            if (addClassItself) {
                result.add(cls);
            }
            while ((cls = cls.getSuperclass()) != null) {
                if (cls == endBefore) {
                    break;
                }
                result.add(cls);
            }
        }
        return result;
    }
    
    @Deprecated
    public static List<Class<?>> findSuperTypes(final Class<?> cls, final Class<?> endBefore) {
        return findSuperTypes(cls, endBefore, new ArrayList<Class<?>>(8));
    }
    
    @Deprecated
    public static List<Class<?>> findSuperTypes(final Class<?> cls, final Class<?> endBefore, final List<Class<?>> result) {
        _addRawSuperTypes(cls, endBefore, result, false);
        return result;
    }
    
    private static void _addSuperTypes(final JavaType type, final Class<?> endBefore, final Collection<JavaType> result, final boolean addClassItself) {
        if (type == null) {
            return;
        }
        final Class<?> cls = type.getRawClass();
        if (cls == endBefore || cls == Object.class) {
            return;
        }
        if (addClassItself) {
            if (result.contains(type)) {
                return;
            }
            result.add(type);
        }
        for (final JavaType intCls : type.getInterfaces()) {
            _addSuperTypes(intCls, endBefore, result, true);
        }
        _addSuperTypes(type.getSuperClass(), endBefore, result, true);
    }
    
    private static void _addRawSuperTypes(final Class<?> cls, final Class<?> endBefore, final Collection<Class<?>> result, final boolean addClassItself) {
        if (cls == endBefore || cls == null || cls == Object.class) {
            return;
        }
        if (addClassItself) {
            if (result.contains(cls)) {
                return;
            }
            result.add(cls);
        }
        for (final Class<?> intCls : _interfaces(cls)) {
            _addRawSuperTypes(intCls, endBefore, result, true);
        }
        _addRawSuperTypes(cls.getSuperclass(), endBefore, result, true);
    }
    
    public static String canBeABeanType(final Class<?> type) {
        if (type.isAnnotation()) {
            return "annotation";
        }
        if (type.isArray()) {
            return "array";
        }
        if (Enum.class.isAssignableFrom(type)) {
            return "enum";
        }
        if (type.isPrimitive()) {
            return "primitive";
        }
        return null;
    }
    
    public static String isLocalType(final Class<?> type, final boolean allowNonStatic) {
        try {
            final boolean isStatic = Modifier.isStatic(type.getModifiers());
            if (!isStatic && hasEnclosingMethod(type)) {
                return "local/anonymous";
            }
            if (!allowNonStatic && !isStatic && getEnclosingClass(type) != null) {
                return "non-static member class";
            }
        }
        catch (final SecurityException ex) {}
        catch (final NullPointerException ex2) {}
        return null;
    }
    
    public static Class<?> getOuterClass(final Class<?> type) {
        if (!Modifier.isStatic(type.getModifiers())) {
            try {
                if (hasEnclosingMethod(type)) {
                    return null;
                }
                return getEnclosingClass(type);
            }
            catch (final SecurityException ex) {}
        }
        return null;
    }
    
    public static boolean isProxyType(final Class<?> type) {
        final String name = type.getName();
        return name.startsWith("net.sf.cglib.proxy.") || name.startsWith("ru.elementcraft.commons.__libraries__.org.hibernate.proxy.");
    }
    
    public static boolean isConcrete(final Class<?> type) {
        final int mod = type.getModifiers();
        return (mod & 0x600) == 0x0;
    }
    
    public static boolean isConcrete(final Member member) {
        final int mod = member.getModifiers();
        return (mod & 0x600) == 0x0;
    }
    
    public static boolean isCollectionMapOrArray(final Class<?> type) {
        return type.isArray() || Collection.class.isAssignableFrom(type) || Map.class.isAssignableFrom(type);
    }
    
    public static boolean isBogusClass(final Class<?> cls) {
        return cls == Void.class || cls == Void.TYPE || cls == NoClass.class;
    }
    
    public static boolean isRecordType(final Class<?> cls) {
        final Class<?> parent = cls.getSuperclass();
        return parent != null && "java.lang.Record".equals(parent.getName());
    }
    
    public static boolean isObjectOrPrimitive(final Class<?> cls) {
        return cls == ClassUtil.CLS_OBJECT || cls.isPrimitive();
    }
    
    public static boolean hasClass(final Object inst, final Class<?> raw) {
        return inst != null && inst.getClass() == raw;
    }
    
    public static void verifyMustOverride(final Class<?> expType, final Object instance, final String method) {
        if (instance.getClass() != expType) {
            throw new IllegalStateException(String.format("Sub-class %s (of class %s) must override method '%s'", instance.getClass().getName(), expType.getName(), method));
        }
    }
    
    @Deprecated
    public static boolean hasGetterSignature(final Method m) {
        return !Modifier.isStatic(m.getModifiers()) && m.getParameterTypes().length == 0 && Void.TYPE != m.getReturnType();
    }
    
    public static Throwable throwIfError(final Throwable t) {
        if (t instanceof Error) {
            throw (Error)t;
        }
        return t;
    }
    
    public static Throwable throwIfRTE(final Throwable t) {
        if (t instanceof RuntimeException) {
            throw (RuntimeException)t;
        }
        return t;
    }
    
    public static Throwable throwIfIOE(final Throwable t) throws IOException {
        if (t instanceof IOException) {
            throw (IOException)t;
        }
        return t;
    }
    
    public static Throwable getRootCause(Throwable t) {
        while (t.getCause() != null) {
            t = t.getCause();
        }
        return t;
    }
    
    public static Throwable throwRootCauseIfIOE(final Throwable t) throws IOException {
        return throwIfIOE(getRootCause(t));
    }
    
    public static void throwAsIAE(final Throwable t) {
        throwAsIAE(t, t.getMessage());
    }
    
    public static void throwAsIAE(final Throwable t, final String msg) {
        throwIfRTE(t);
        throwIfError(t);
        throw new IllegalArgumentException(msg, t);
    }
    
    public static <T> T throwAsMappingException(final DeserializationContext ctxt, final IOException e0) throws JsonMappingException {
        if (e0 instanceof JsonMappingException) {
            throw (JsonMappingException)e0;
        }
        throw JsonMappingException.from(ctxt, e0.getMessage()).withCause(e0);
    }
    
    public static void unwrapAndThrowAsIAE(final Throwable t) {
        throwAsIAE(getRootCause(t));
    }
    
    public static void unwrapAndThrowAsIAE(final Throwable t, final String msg) {
        throwAsIAE(getRootCause(t), msg);
    }
    
    public static void closeOnFailAndThrowAsIOE(final JsonGenerator g, final Exception fail) throws IOException {
        g.disable(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT);
        try {
            g.close();
        }
        catch (final Exception e) {
            fail.addSuppressed(e);
        }
        throwIfIOE(fail);
        throwIfRTE(fail);
        throw new RuntimeException(fail);
    }
    
    public static void closeOnFailAndThrowAsIOE(final JsonGenerator g, final Closeable toClose, final Exception fail) throws IOException {
        if (g != null) {
            g.disable(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT);
            try {
                g.close();
            }
            catch (final Exception e) {
                fail.addSuppressed(e);
            }
        }
        if (toClose != null) {
            try {
                toClose.close();
            }
            catch (final Exception e) {
                fail.addSuppressed(e);
            }
        }
        throwIfIOE(fail);
        throwIfRTE(fail);
        throw new RuntimeException(fail);
    }
    
    public static <T> T createInstance(final Class<T> cls, final boolean canFixAccess) throws IllegalArgumentException {
        final Constructor<T> ctor = findConstructor(cls, canFixAccess);
        if (ctor == null) {
            throw new IllegalArgumentException("Class " + cls.getName() + " has no default (no arg) constructor");
        }
        try {
            return ctor.newInstance(new Object[0]);
        }
        catch (final Exception e) {
            unwrapAndThrowAsIAE(e, "Failed to instantiate class " + cls.getName() + ", problem: " + e.getMessage());
            return null;
        }
    }
    
    public static <T> Constructor<T> findConstructor(final Class<T> cls, final boolean forceAccess) throws IllegalArgumentException {
        try {
            final Constructor<T> ctor = cls.getDeclaredConstructor((Class<?>[])new Class[0]);
            if (forceAccess) {
                checkAndFixAccess(ctor, forceAccess);
            }
            else if (!Modifier.isPublic(ctor.getModifiers())) {
                throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
            }
            return ctor;
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
        catch (final Exception e2) {
            unwrapAndThrowAsIAE(e2, "Failed to find default constructor of class " + cls.getName() + ", problem: " + e2.getMessage());
            return null;
        }
    }
    
    public static Class<?> classOf(final Object inst) {
        if (inst == null) {
            return null;
        }
        return inst.getClass();
    }
    
    public static Class<?> rawClass(final JavaType t) {
        if (t == null) {
            return null;
        }
        return t.getRawClass();
    }
    
    public static <T> T nonNull(final T valueOrNull, final T defaultValue) {
        return (valueOrNull == null) ? defaultValue : valueOrNull;
    }
    
    public static String nullOrToString(final Object value) {
        if (value == null) {
            return null;
        }
        return value.toString();
    }
    
    public static String nonNullString(final String str) {
        if (str == null) {
            return "";
        }
        return str;
    }
    
    public static String quotedOr(final Object str, final String forNull) {
        if (str == null) {
            return forNull;
        }
        return String.format("\"%s\"", str);
    }
    
    public static String getClassDescription(final Object classOrInstance) {
        if (classOrInstance == null) {
            return "unknown";
        }
        final Class<?> cls = (classOrInstance instanceof Class) ? ((Class)classOrInstance) : classOrInstance.getClass();
        return nameOf(cls);
    }
    
    public static String getTypeDescription(JavaType fullType) {
        if (fullType == null) {
            return "[null]";
        }
        int arrays = 0;
        while (fullType.isArrayType()) {
            ++arrays;
            fullType = fullType.getContentType();
        }
        final StringBuilder sb = new StringBuilder(80).append('`');
        sb.append(fullType.toCanonical());
        while (arrays-- > 0) {
            sb.append("[]");
        }
        return sb.append('`').toString();
    }
    
    public static String classNameOf(final Object inst) {
        if (inst == null) {
            return "[null]";
        }
        final Class<?> raw = (inst instanceof Class) ? ((Class)inst) : inst.getClass();
        return nameOf(raw);
    }
    
    public static String nameOf(Class<?> cls) {
        if (cls == null) {
            return "[null]";
        }
        int index = 0;
        while (cls.isArray()) {
            ++index;
            cls = cls.getComponentType();
        }
        String base = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (index > 0) {
            final StringBuilder sb = new StringBuilder(base);
            do {
                sb.append("[]");
            } while (--index > 0);
            base = sb.toString();
        }
        return backticked(base);
    }
    
    public static String nameOf(final Named named) {
        if (named == null) {
            return "[null]";
        }
        return apostrophed(named.getName());
    }
    
    public static String name(final String name) {
        if (name == null) {
            return "[null]";
        }
        return apostrophed(name);
    }
    
    public static String name(final PropertyName name) {
        if (name == null) {
            return "[null]";
        }
        return apostrophed(name.getSimpleName());
    }
    
    public static String backticked(final String text) {
        if (text == null) {
            return "[null]";
        }
        return new StringBuilder(text.length() + 2).append('`').append(text).append('`').toString();
    }
    
    public static String apostrophed(final String text) {
        if (text == null) {
            return "[null]";
        }
        return new StringBuilder(text.length() + 2).append('\'').append(text).append('\'').toString();
    }
    
    public static String exceptionMessage(final Throwable t) {
        if (t instanceof JacksonException) {
            return ((JacksonException)t).getOriginalMessage();
        }
        if (t instanceof InvocationTargetException && t.getCause() != null) {
            return t.getCause().getMessage();
        }
        return t.getMessage();
    }
    
    public static Object defaultValue(final Class<?> cls) {
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (cls == Double.TYPE) {
            return 0.0;
        }
        if (cls == Float.TYPE) {
            return 0.0f;
        }
        if (cls == Byte.TYPE) {
            return 0;
        }
        if (cls == Short.TYPE) {
            return 0;
        }
        if (cls == Character.TYPE) {
            return '\0';
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }
    
    public static Class<?> wrapperType(final Class<?> primitiveType) {
        if (primitiveType == Integer.TYPE) {
            return Integer.class;
        }
        if (primitiveType == Long.TYPE) {
            return Long.class;
        }
        if (primitiveType == Boolean.TYPE) {
            return Boolean.class;
        }
        if (primitiveType == Double.TYPE) {
            return Double.class;
        }
        if (primitiveType == Float.TYPE) {
            return Float.class;
        }
        if (primitiveType == Byte.TYPE) {
            return Byte.class;
        }
        if (primitiveType == Short.TYPE) {
            return Short.class;
        }
        if (primitiveType == Character.TYPE) {
            return Character.class;
        }
        throw new IllegalArgumentException("Class " + primitiveType.getName() + " is not a primitive type");
    }
    
    public static Class<?> primitiveType(final Class<?> type) {
        if (type.isPrimitive()) {
            return type;
        }
        if (type == Integer.class) {
            return Integer.TYPE;
        }
        if (type == Long.class) {
            return Long.TYPE;
        }
        if (type == Boolean.class) {
            return Boolean.TYPE;
        }
        if (type == Double.class) {
            return Double.TYPE;
        }
        if (type == Float.class) {
            return Float.TYPE;
        }
        if (type == Byte.class) {
            return Byte.TYPE;
        }
        if (type == Short.class) {
            return Short.TYPE;
        }
        if (type == Character.class) {
            return Character.TYPE;
        }
        return null;
    }
    
    @Deprecated
    public static void checkAndFixAccess(final Member member) {
        checkAndFixAccess(member, false);
    }
    
    public static void checkAndFixAccess(final Member member, final boolean evenIfAlreadyPublic) {
        final AccessibleObject ao = (AccessibleObject)member;
        try {
            final Class<?> declaringClass = member.getDeclaringClass();
            final boolean isPublic = Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers());
            if (!isPublic || (evenIfAlreadyPublic && !isJDKClass(declaringClass))) {
                ao.setAccessible(true);
            }
        }
        catch (final SecurityException se) {
            if (!ao.isAccessible()) {
                final Class<?> declClass = member.getDeclaringClass();
                throw new IllegalArgumentException("Cannot access " + member + " (from class " + declClass.getName() + "; failed to set access: " + se.getMessage());
            }
        }
        catch (final RuntimeException se2) {
            if ("InaccessibleObjectException".equals(se2.getClass().getSimpleName())) {
                throw new IllegalArgumentException(String.format("Failed to call `setAccess()` on %s '%s' (of class %s) due to `%s`, problem: %s", member.getClass().getSimpleName(), member.getName(), nameOf(member.getDeclaringClass()), se2.getClass().getName(), se2.getMessage()), se2);
            }
            throw se2;
        }
    }
    
    public static boolean isEnumType(final Class<?> rawType) {
        return Enum.class.isAssignableFrom(rawType);
    }
    
    public static Class<? extends Enum<?>> findEnumType(final EnumSet<?> s) {
        if (!s.isEmpty()) {
            return findEnumType(s.iterator().next());
        }
        return EnumTypeLocator.instance.enumTypeFor(s);
    }
    
    public static Class<? extends Enum<?>> findEnumType(final EnumMap<?, ?> m) {
        if (!m.isEmpty()) {
            return findEnumType((Enum<?>)m.keySet().iterator().next());
        }
        return EnumTypeLocator.instance.enumTypeFor(m);
    }
    
    public static Class<? extends Enum<?>> findEnumType(final Enum<?> en) {
        return (Class<? extends Enum<?>>)en.getDeclaringClass();
    }
    
    public static Class<? extends Enum<?>> findEnumType(Class<?> cls) {
        if (cls.getSuperclass() != Enum.class) {
            cls = cls.getSuperclass();
        }
        return (Class<? extends Enum<?>>)cls;
    }
    
    public static <T extends Annotation> Enum<?> findFirstAnnotatedEnumValue(final Class<Enum<?>> enumClass, final Class<T> annotationClass) {
        final Field[] declaredFields;
        final Field[] fields = declaredFields = enumClass.getDeclaredFields();
        for (final Field field : declaredFields) {
            if (field.isEnumConstant()) {
                final Annotation defaultValueAnnotation = field.getAnnotation(annotationClass);
                if (defaultValueAnnotation != null) {
                    final String name = field.getName();
                    for (final Enum<?> enumValue : enumClass.getEnumConstants()) {
                        if (name.equals(enumValue.name())) {
                            return enumValue;
                        }
                    }
                }
            }
        }
        return null;
    }
    
    public static boolean isJacksonStdImpl(final Object impl) {
        return impl == null || isJacksonStdImpl(impl.getClass());
    }
    
    public static boolean isJacksonStdImpl(final Class<?> implClass) {
        return implClass.getAnnotation(JacksonStdImpl.class) != null;
    }
    
    public static boolean isJDKClass(final Class<?> rawType) {
        final String clsName = rawType.getName();
        return clsName.startsWith("java.") || clsName.startsWith("javax.") || clsName.startsWith("sun.");
    }
    
    public static boolean isJDK17OrAbove() {
        try {
            return getJDKMajorVersion() >= 17;
        }
        catch (final Throwable t) {
            ExceptionUtil.rethrowIfFatal(t);
            System.err.println("Failed to determine JDK major version, assuming pre-JDK-17; problem: " + t);
            return false;
        }
    }
    
    public static int getJDKMajorVersion() {
        String version;
        try {
            version = System.getProperty("java.version");
        }
        catch (final SecurityException e) {
            throw new IllegalStateException("Could not access 'java.version': cannot determine JDK major version");
        }
        if (version.startsWith("1.")) {
            return 8;
        }
        final int dotIndex = version.indexOf(".");
        final String cleaned = (dotIndex < 0) ? version : version.substring(0, dotIndex);
        try {
            return Integer.parseInt(cleaned);
        }
        catch (final NumberFormatException e2) {
            throw new IllegalStateException("Invalid JDK version String '" + version + "' cannot determine JDK major version");
        }
    }
    
    public static boolean isNonStaticInnerClass(final Class<?> cls) {
        return !Modifier.isStatic(cls.getModifiers()) && getEnclosingClass(cls) != null;
    }
    
    @Deprecated
    public static String getPackageName(final Class<?> cls) {
        final Package pkg = cls.getPackage();
        return (pkg == null) ? null : pkg.getName();
    }
    
    public static boolean hasEnclosingMethod(final Class<?> cls) {
        return !isObjectOrPrimitive(cls) && cls.getEnclosingMethod() != null;
    }
    
    @Deprecated
    public static Field[] getDeclaredFields(final Class<?> cls) {
        return cls.getDeclaredFields();
    }
    
    @Deprecated
    public static Method[] getDeclaredMethods(final Class<?> cls) {
        return cls.getDeclaredMethods();
    }
    
    public static Annotation[] findClassAnnotations(final Class<?> cls) {
        if (isObjectOrPrimitive(cls)) {
            return ClassUtil.NO_ANNOTATIONS;
        }
        return cls.getDeclaredAnnotations();
    }
    
    public static Method[] getClassMethods(final Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        }
        catch (final NoClassDefFoundError ex) {
            final ClassLoader loader = Thread.currentThread().getContextClassLoader();
            if (loader == null) {
                return _failGetClassMethods(cls, ex);
            }
            Class<?> contextClass;
            try {
                contextClass = loader.loadClass(cls.getName());
            }
            catch (final ClassNotFoundException e) {
                ex.addSuppressed(e);
                return _failGetClassMethods(cls, ex);
            }
            try {
                return contextClass.getDeclaredMethods();
            }
            catch (final Exception t) {
                return _failGetClassMethods(cls, t);
            }
        }
        catch (final Exception t2) {
            return _failGetClassMethods(cls, t2);
        }
    }
    
    private static Method[] _failGetClassMethods(final Class<?> cls, final Throwable rootCause) throws IllegalArgumentException {
        throw new IllegalArgumentException(String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", cls.getName(), rootCause.getClass().getName(), rootCause.getMessage()), rootCause);
    }
    
    public static Ctor[] getConstructors(final Class<?> cls) {
        if (cls.isInterface() || isObjectOrPrimitive(cls)) {
            return ClassUtil.NO_CTORS;
        }
        final Constructor<?>[] rawCtors = cls.getDeclaredConstructors();
        final int len = rawCtors.length;
        final Ctor[] result = new Ctor[len];
        for (int i = 0; i < len; ++i) {
            result[i] = new Ctor(rawCtors[i]);
        }
        return result;
    }
    
    public static Class<?> getDeclaringClass(final Class<?> cls) {
        return isObjectOrPrimitive(cls) ? null : cls.getDeclaringClass();
    }
    
    public static Type getGenericSuperclass(final Class<?> cls) {
        return cls.getGenericSuperclass();
    }
    
    public static Type[] getGenericInterfaces(final Class<?> cls) {
        return cls.getGenericInterfaces();
    }
    
    public static Class<?> getEnclosingClass(final Class<?> cls) {
        return isObjectOrPrimitive(cls) ? null : cls.getEnclosingClass();
    }
    
    private static Class<?>[] _interfaces(final Class<?> cls) {
        return cls.getInterfaces();
    }
    
    static {
        CLS_OBJECT = Object.class;
        NO_ANNOTATIONS = new Annotation[0];
        NO_CTORS = new Ctor[0];
        EMPTY_ITERATOR = Collections.emptyIterator();
    }
    
    private static class EnumTypeLocator
    {
        static final EnumTypeLocator instance;
        private final Field enumSetTypeField;
        private final Field enumMapTypeField;
        private final String failForEnumSet;
        private final String failForEnumMap;
        
        private EnumTypeLocator() {
            Field f = null;
            String msg = null;
            try {
                f = locateField(EnumSet.class, "elementType", Class.class);
            }
            catch (final Exception e) {
                msg = e.toString();
            }
            this.enumSetTypeField = f;
            this.failForEnumSet = msg;
            f = null;
            msg = null;
            try {
                f = locateField(EnumMap.class, "keyType", Class.class);
            }
            catch (final Exception e) {
                msg = e.toString();
            }
            this.enumMapTypeField = f;
            this.failForEnumMap = msg;
        }
        
        public Class<? extends Enum<?>> enumTypeFor(final EnumSet<?> set) {
            if (this.enumSetTypeField != null) {
                return (Class)this.get(set, this.enumSetTypeField);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumSet` (odd JDK platform?), problem: " + this.failForEnumSet);
        }
        
        public Class<? extends Enum<?>> enumTypeFor(final EnumMap<?, ?> set) {
            if (this.enumMapTypeField != null) {
                return (Class)this.get(set, this.enumMapTypeField);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumMap` (odd JDK platform?), problem: " + this.failForEnumMap);
        }
        
        private Object get(final Object bean, final Field field) {
            try {
                return field.get(bean);
            }
            catch (final Exception e) {
                throw new IllegalArgumentException(e);
            }
        }
        
        private static Field locateField(final Class<?> fromClass, final String expectedName, final Class<?> type) throws Exception {
            final Field[] declaredFields;
            final Field[] fields = declaredFields = fromClass.getDeclaredFields();
            for (final Field f : declaredFields) {
                if (expectedName.equals(f.getName()) && f.getType() == type) {
                    f.setAccessible(true);
                    return f;
                }
            }
            throw new IllegalStateException(String.format("No field named '%s' in class '%s'", expectedName, fromClass.getName()));
        }
        
        static {
            instance = new EnumTypeLocator();
        }
    }
    
    public static final class Ctor
    {
        public final Constructor<?> _ctor;
        private transient Annotation[] _annotations;
        private transient Annotation[][] _paramAnnotations;
        private int _paramCount;
        
        public Ctor(final Constructor<?> ctor) {
            this._paramCount = -1;
            this._ctor = ctor;
        }
        
        public Constructor<?> getConstructor() {
            return this._ctor;
        }
        
        public int getParamCount() {
            int c = this._paramCount;
            if (c < 0) {
                c = this._ctor.getParameterCount();
                this._paramCount = c;
            }
            return c;
        }
        
        public Class<?> getDeclaringClass() {
            return this._ctor.getDeclaringClass();
        }
        
        public Annotation[] getDeclaredAnnotations() {
            Annotation[] result = this._annotations;
            if (result == null) {
                result = this._ctor.getDeclaredAnnotations();
                this._annotations = result;
            }
            return result;
        }
        
        public Annotation[][] getParameterAnnotations() {
            Annotation[][] result = this._paramAnnotations;
            if (result == null) {
                result = this._ctor.getParameterAnnotations();
                this._paramAnnotations = result;
            }
            return result;
        }
    }
}
