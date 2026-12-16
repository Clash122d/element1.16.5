// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.FieldSerializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.SerializerFactory;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.ClosureSerializer;
import java.lang.reflect.Type;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import java.util.Map;

public class Util
{
    public static final boolean isAndroid;
    public static final boolean unsafe;
    public static final int maxArraySize = 2147483639;
    private static final Map<Class<?>, Class<?>> primitiveWrappers;
    
    public static boolean isUnsafeAvailable() {
        return Util.unsafe;
    }
    
    public static boolean isClassAvailable(final String className) {
        try {
            Class.forName(className);
            return true;
        }
        catch (final Exception ex) {
            Log.debug("kryo", "Class not available: " + className);
            return false;
        }
    }
    
    public static Class getWrapperClass(final Class type) {
        if (type == Integer.TYPE) {
            return Integer.class;
        }
        if (type == Float.TYPE) {
            return Float.class;
        }
        if (type == Boolean.TYPE) {
            return Boolean.class;
        }
        if (type == Byte.TYPE) {
            return Byte.class;
        }
        if (type == Long.TYPE) {
            return Long.class;
        }
        if (type == Character.TYPE) {
            return Character.class;
        }
        if (type == Double.TYPE) {
            return Double.class;
        }
        if (type == Short.TYPE) {
            return Short.class;
        }
        return type;
    }
    
    public static Class getPrimitiveClass(final Class type) {
        if (type == Integer.class) {
            return Integer.TYPE;
        }
        if (type == Float.class) {
            return Float.TYPE;
        }
        if (type == Boolean.class) {
            return Boolean.TYPE;
        }
        if (type == Byte.class) {
            return Byte.TYPE;
        }
        if (type == Long.class) {
            return Long.TYPE;
        }
        if (type == Character.class) {
            return Character.TYPE;
        }
        if (type == Double.class) {
            return Double.TYPE;
        }
        if (type == Short.class) {
            return Short.TYPE;
        }
        if (type == Void.class) {
            return Void.TYPE;
        }
        return type;
    }
    
    public static Class getArrayType(final Class type) {
        if (type == String.class) {
            return String[].class;
        }
        if (type == Integer.class) {
            return Integer[].class;
        }
        if (type == Float.class) {
            return Float[].class;
        }
        if (type == Boolean.class) {
            return Boolean[].class;
        }
        if (type == Byte.class) {
            return Byte[].class;
        }
        if (type == Long.class) {
            return Long[].class;
        }
        if (type == Character.class) {
            return Character[].class;
        }
        if (type == Double.class) {
            return Double[].class;
        }
        if (type == Short.class) {
            return Short[].class;
        }
        return Array.newInstance(type, 0).getClass();
    }
    
    public static boolean isWrapperClass(final Class type) {
        return type == Integer.class || type == Float.class || type == Boolean.class || type == Byte.class || type == Long.class || type == Character.class || type == Double.class || type == Short.class;
    }
    
    public static boolean isEnum(final Class type) {
        return Enum.class.isAssignableFrom(type) && type != Enum.class;
    }
    
    public static void log(final String message, final Object object, final int position) {
        if (object == null) {
            if (Log.TRACE) {
                Log.trace("kryo", message + ": null" + pos(position));
            }
            return;
        }
        final Class type = object.getClass();
        if (type.isPrimitive() || isWrapperClass(type) || type == String.class) {
            if (Log.TRACE) {
                Log.trace("kryo", message + ": " + string(object) + pos(position));
            }
        }
        else {
            Log.debug("kryo", message + ": " + string(object) + pos(position));
        }
    }
    
    public static String pos(final int position) {
        return (position == -1) ? "" : (" [" + position + "]");
    }
    
    public static String string(final Object object) {
        if (object == null) {
            return "null";
        }
        final Class type = object.getClass();
        if (type.isArray()) {
            return className(type);
        }
        final String className = Log.TRACE ? className(type) : type.getSimpleName();
        try {
            if (type.getMethod("toString", (Class[])new Class[0]).getDeclaringClass() == Object.class) {
                return className;
            }
        }
        catch (final Exception ex2) {}
        try {
            final String value = String.valueOf(object) + " (" + className + ")";
            return (value.length() > 97) ? (value.substring(0, 97) + "...") : value;
        }
        catch (final Throwable ex) {
            return className + " (toString exception: " + ex + ")";
        }
    }
    
    public static String className(final Class type) {
        if (type == null) {
            return "null";
        }
        if (type.isArray()) {
            final Class elementClass = getElementClass(type);
            final StringBuilder buffer = new StringBuilder(16);
            for (int i = 0, n = getDimensionCount(type); i < n; ++i) {
                buffer.append("[]");
            }
            return className(elementClass) + (Object)buffer;
        }
        if (type.isPrimitive() || type == Object.class || type == Boolean.class || type == Byte.class || type == Character.class || type == Short.class || type == Integer.class || type == Long.class || type == Float.class || type == Double.class || type == String.class) {
            return type.getSimpleName();
        }
        return type.getName();
    }
    
    public static String classNames(final Class[] types) {
        final StringBuilder buffer = new StringBuilder(32);
        for (int i = 0, n = types.length; i < n; ++i) {
            if (i > 0) {
                buffer.append(", ");
            }
            buffer.append(className(types[i]));
        }
        return buffer.toString();
    }
    
    public static String canonicalName(final Class type) {
        if (type == null) {
            return "null";
        }
        final String canonicalName = type.getCanonicalName();
        return (canonicalName != null) ? canonicalName : className(type);
    }
    
    public static String simpleName(final Type type) {
        if (type instanceof Class) {
            return ((Class)type).getSimpleName();
        }
        return type.toString();
    }
    
    public static String simpleName(final Class type, final Generics.GenericType genericType) {
        final StringBuilder buffer = new StringBuilder(32);
        buffer.append((type.isArray() ? getElementClass(type) : type).getSimpleName());
        if (genericType.arguments != null) {
            buffer.append('<');
            for (int i = 0, n = genericType.arguments.length; i < n; ++i) {
                if (i > 0) {
                    buffer.append(", ");
                }
                buffer.append(genericType.arguments[i].toString());
            }
            buffer.append('>');
        }
        if (type.isArray()) {
            for (int i = 0, n = getDimensionCount(type); i < n; ++i) {
                buffer.append("[]");
            }
        }
        return buffer.toString();
    }
    
    public static int getDimensionCount(final Class arrayClass) {
        int depth = 0;
        for (Class nextClass = arrayClass.getComponentType(); nextClass != null; nextClass = nextClass.getComponentType()) {
            ++depth;
        }
        return depth;
    }
    
    public static Class getElementClass(final Class arrayClass) {
        Class elementClass;
        for (elementClass = arrayClass; elementClass.getComponentType() != null; elementClass = elementClass.getComponentType()) {}
        return elementClass;
    }
    
    public static boolean isAssignableTo(final Class<?> from, final Class<?> to) {
        if (to == Object.class) {
            return true;
        }
        if (to.isAssignableFrom(from)) {
            return true;
        }
        if (from.isPrimitive()) {
            return isPrimitiveWrapperOf(to, from) || to.isAssignableFrom(getPrimitiveWrapper(from));
        }
        if (to.isPrimitive()) {
            return isPrimitiveWrapperOf(from, to);
        }
        return from == ClosureSerializer.Closure.class && to.isInterface();
    }
    
    private static boolean isPrimitiveWrapperOf(final Class<?> targetClass, final Class<?> primitive) {
        return getPrimitiveWrapper(primitive) == targetClass;
    }
    
    private static Class<?> getPrimitiveWrapper(final Class<?> primitive) {
        if (!primitive.isPrimitive()) {
            throw new IllegalArgumentException("Argument has to be primitive type");
        }
        return Util.primitiveWrappers.get(primitive);
    }
    
    public static boolean isAscii(final String value) {
        for (int i = 0, n = value.length(); i < n; ++i) {
            if (value.charAt(i) > '\u007f') {
                return false;
            }
        }
        return true;
    }
    
    public static <T extends SerializerFactory> T newFactory(final Class<T> factoryClass, final Class<? extends Serializer> serializerClass) {
        try {
            if (serializerClass != null) {
                try {
                    return factoryClass.getConstructor(Class.class).newInstance(serializerClass);
                }
                catch (final NoSuchMethodException ex2) {}
            }
            return factoryClass.newInstance();
        }
        catch (final Exception ex) {
            if (serializerClass == null) {
                throw new IllegalArgumentException("Unable to create serializer factory: " + factoryClass.getName(), ex);
            }
            throw new IllegalArgumentException("Unable to create serializer factory \"" + factoryClass.getName() + "\" for serializer class: " + className(serializerClass), ex);
        }
    }
    
    static {
        isAndroid = "Dalvik".equals(System.getProperty("java.vm.name"));
        boolean found = false;
        if ("false".equals(System.getProperty("kryo.unsafe"))) {
            if (Log.TRACE) {
                Log.trace("kryo", "Unsafe is disabled.");
            }
        }
        else {
            try {
                found = (Class.forName("ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.unsafe.UnsafeUtil", true, FieldSerializer.class.getClassLoader()).getField("unsafe").get(null) != null);
            }
            catch (final Throwable ex) {
                if (Log.TRACE) {
                    Log.trace("kryo", "Unsafe is unavailable.", ex);
                }
            }
        }
        unsafe = found;
        (primitiveWrappers = new HashMap<Class<?>, Class<?>>()).put(Boolean.TYPE, Boolean.class);
        Util.primitiveWrappers.put(Byte.TYPE, Byte.class);
        Util.primitiveWrappers.put(Character.TYPE, Character.class);
        Util.primitiveWrappers.put(Double.TYPE, Double.class);
        Util.primitiveWrappers.put(Float.TYPE, Float.class);
        Util.primitiveWrappers.put(Integer.TYPE, Integer.class);
        Util.primitiveWrappers.put(Long.TYPE, Long.class);
        Util.primitiveWrappers.put(Short.TYPE, Short.class);
    }
}
