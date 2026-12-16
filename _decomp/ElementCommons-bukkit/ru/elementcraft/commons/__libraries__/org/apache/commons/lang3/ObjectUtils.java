// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.time.DurationUtils;
import java.time.Duration;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.mutable.MutableInt;
import java.util.HashMap;
import java.util.Collections;
import java.util.TreeSet;
import java.util.Comparator;
import java.util.Optional;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.text.StrBuilder;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.Suppliers;
import java.util.function.Function;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.stream.Streams;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.CloneFailedException;
import java.lang.reflect.Array;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Stream;

public class ObjectUtils
{
    private static final char AT_SIGN = '@';
    public static final Null NULL;
    
    public static boolean allNotNull(final Object... values) {
        return values != null && Stream.of(values).noneMatch(Objects::isNull);
    }
    
    public static boolean allNull(final Object... values) {
        return !anyNotNull(values);
    }
    
    public static boolean anyNotNull(final Object... values) {
        return firstNonNull(values) != null;
    }
    
    public static boolean anyNull(final Object... values) {
        return !allNotNull(values);
    }
    
    public static <T> T clone(final T obj) {
        if (obj instanceof Cloneable) {
            final Class<?> objClass = obj.getClass();
            Object result;
            if (isArray(obj)) {
                final Class<?> componentType = objClass.getComponentType();
                if (componentType.isPrimitive()) {
                    int length = Array.getLength(obj);
                    result = Array.newInstance(componentType, length);
                    while (length-- > 0) {
                        Array.set(result, length, Array.get(obj, length));
                    }
                }
                else {
                    result = ((Object[])(Object)obj).clone();
                }
            }
            else {
                try {
                    result = objClass.getMethod("clone", (Class<?>[])new Class[0]).invoke(obj, new Object[0]);
                }
                catch (final ReflectiveOperationException e) {
                    throw new CloneFailedException("Exception cloning Cloneable type " + objClass.getName(), e);
                }
            }
            return (T)result;
        }
        return null;
    }
    
    public static <T> T cloneIfPossible(final T obj) {
        final T clone = (T)clone((Object)obj);
        return (clone == null) ? obj : clone;
    }
    
    public static <T extends Comparable<? super T>> int compare(final T c1, final T c2) {
        return compare(c1, c2, false);
    }
    
    public static <T extends Comparable<? super T>> int compare(final T c1, final T c2, final boolean nullGreater) {
        if (c1 == c2) {
            return 0;
        }
        if (c1 == null) {
            return nullGreater ? 1 : -1;
        }
        if (c2 == null) {
            return nullGreater ? -1 : 1;
        }
        return c1.compareTo(c2);
    }
    
    public static boolean CONST(final boolean v) {
        return v;
    }
    
    public static byte CONST(final byte v) {
        return v;
    }
    
    public static char CONST(final char v) {
        return v;
    }
    
    public static double CONST(final double v) {
        return v;
    }
    
    public static float CONST(final float v) {
        return v;
    }
    
    public static int CONST(final int v) {
        return v;
    }
    
    public static long CONST(final long v) {
        return v;
    }
    
    public static short CONST(final short v) {
        return v;
    }
    
    public static <T> T CONST(final T v) {
        return v;
    }
    
    public static byte CONST_BYTE(final int v) {
        if (v < -128 || v > 127) {
            throw new IllegalArgumentException("Supplied value must be a valid byte literal between -128 and 127: [" + v + "]");
        }
        return (byte)v;
    }
    
    public static short CONST_SHORT(final int v) {
        if (v < -32768 || v > 32767) {
            throw new IllegalArgumentException("Supplied value must be a valid byte literal between -32768 and 32767: [" + v + "]");
        }
        return (short)v;
    }
    
    public static <T> T defaultIfNull(final T object, final T defaultValue) {
        return (object != null) ? object : defaultValue;
    }
    
    @Deprecated
    public static boolean equals(final Object object1, final Object object2) {
        return Objects.equals(object1, object2);
    }
    
    @SafeVarargs
    public static <T> T firstNonNull(final T... values) {
        return Streams.of(values).filter(Objects::nonNull).findFirst().orElse(null);
    }
    
    public static <T> Class<T> getClass(final T object) {
        return (Class<T>)((object == null) ? null : object.getClass());
    }
    
    @SafeVarargs
    public static <T> T getFirstNonNull(final Supplier<T>... suppliers) {
        return Streams.of(suppliers).filter(Objects::nonNull).map((Function<? super Supplier<T>, ? extends T>)Supplier::get).filter(Objects::nonNull).findFirst().orElse(null);
    }
    
    public static <T> T getIfNull(final T object, final Supplier<T> defaultSupplier) {
        return (object != null) ? object : Suppliers.get(defaultSupplier);
    }
    
    @Deprecated
    public static int hashCode(final Object obj) {
        return Objects.hashCode(obj);
    }
    
    public static String hashCodeHex(final Object object) {
        return Integer.toHexString(Objects.hashCode(object));
    }
    
    @Deprecated
    public static int hashCodeMulti(final Object... objects) {
        int hash = 1;
        if (objects != null) {
            for (final Object object : objects) {
                final int tmpHash = Objects.hashCode(object);
                hash = hash * 31 + tmpHash;
            }
        }
        return hash;
    }
    
    public static String identityHashCodeHex(final Object object) {
        return Integer.toHexString(System.identityHashCode(object));
    }
    
    public static void identityToString(final Appendable appendable, final Object object) throws IOException {
        Objects.requireNonNull(object, "object");
        appendable.append(object.getClass().getName()).append('@').append(identityHashCodeHex(object));
    }
    
    public static String identityToString(final Object object) {
        if (object == null) {
            return null;
        }
        final String name = object.getClass().getName();
        final String hexString = identityHashCodeHex(object);
        final StringBuilder builder = new StringBuilder(name.length() + 1 + hexString.length());
        builder.append(name).append('@').append(hexString);
        return builder.toString();
    }
    
    @Deprecated
    public static void identityToString(final StrBuilder builder, final Object object) {
        Objects.requireNonNull(object, "object");
        final String name = object.getClass().getName();
        final String hexString = identityHashCodeHex(object);
        builder.ensureCapacity(builder.length() + name.length() + 1 + hexString.length());
        builder.append(name).append('@').append(hexString);
    }
    
    public static void identityToString(final StringBuffer buffer, final Object object) {
        Objects.requireNonNull(object, "object");
        final String name = object.getClass().getName();
        final String hexString = identityHashCodeHex(object);
        buffer.ensureCapacity(buffer.length() + name.length() + 1 + hexString.length());
        buffer.append(name).append('@').append(hexString);
    }
    
    public static void identityToString(final StringBuilder builder, final Object object) {
        Objects.requireNonNull(object, "object");
        final String name = object.getClass().getName();
        final String hexString = identityHashCodeHex(object);
        builder.ensureCapacity();
        builder.append(name).append('@').append(hexString);
    }
    
    public static boolean isArray(final Object object) {
        return object != null && object.getClass().isArray();
    }
    
    public static boolean isEmpty(final Object object) {
        if (object == null) {
            return true;
        }
        if (object instanceof CharSequence) {
            return ((CharSequence)object).length() == 0;
        }
        if (isArray(object)) {
            return Array.getLength(object) == 0;
        }
        if (object instanceof Collection) {
            return ((Collection)object).isEmpty();
        }
        if (object instanceof Map) {
            return ((Map)object).isEmpty();
        }
        return object instanceof Optional && !((Optional)object).isPresent();
    }
    
    public static boolean isNotEmpty(final Object object) {
        return !isEmpty(object);
    }
    
    @SafeVarargs
    public static <T extends Comparable<? super T>> T max(final T... values) {
        T result = null;
        if (values != null) {
            for (final T value : values) {
                if (compare(value, result, false) > 0) {
                    result = value;
                }
            }
        }
        return result;
    }
    
    @SafeVarargs
    public static <T> T median(final Comparator<T> comparator, final T... items) {
        Validate.notEmpty(items, "null/empty items", new Object[0]);
        Validate.noNullElements(items);
        Objects.requireNonNull(comparator, "comparator");
        final TreeSet<T> treeSet = new TreeSet<T>(comparator);
        Collections.addAll(treeSet, items);
        return (T)treeSet.toArray()[(treeSet.size() - 1) / 2];
    }
    
    @SafeVarargs
    public static <T extends Comparable<? super T>> T median(final T... items) {
        Validate.notEmpty(items);
        Validate.noNullElements(items);
        final TreeSet<T> sort = new TreeSet<T>();
        Collections.addAll(sort, items);
        return (T)sort.toArray()[(sort.size() - 1) / 2];
    }
    
    @SafeVarargs
    public static <T extends Comparable<? super T>> T min(final T... values) {
        T result = null;
        if (values != null) {
            for (final T value : values) {
                if (compare(value, result, true) < 0) {
                    result = value;
                }
            }
        }
        return result;
    }
    
    @SafeVarargs
    public static <T> T mode(final T... items) {
        if (ArrayUtils.isNotEmpty(items)) {
            final HashMap<T, MutableInt> occurrences = new HashMap<T, MutableInt>(items.length);
            for (final T t : items) {
                final MutableInt count = occurrences.get(t);
                if (count == null) {
                    occurrences.put(t, new MutableInt(1));
                }
                else {
                    count.increment();
                }
            }
            T result = null;
            int max = 0;
            for (final Map.Entry<T, MutableInt> e : occurrences.entrySet()) {
                final int cmp = e.getValue().intValue();
                if (cmp == max) {
                    result = null;
                }
                else {
                    if (cmp <= max) {
                        continue;
                    }
                    max = cmp;
                    result = e.getKey();
                }
            }
            return result;
        }
        return null;
    }
    
    public static boolean notEqual(final Object object1, final Object object2) {
        return !Objects.equals(object1, object2);
    }
    
    public static <T> T requireNonEmpty(final T obj) {
        return requireNonEmpty(obj, "object");
    }
    
    public static <T> T requireNonEmpty(final T obj, final String message) {
        Objects.requireNonNull(obj, message);
        if (isEmpty(obj)) {
            throw new IllegalArgumentException(message);
        }
        return obj;
    }
    
    @Deprecated
    public static String toString(final Object obj) {
        return Objects.toString(obj, "");
    }
    
    @Deprecated
    public static String toString(final Object obj, final String nullStr) {
        return Objects.toString(obj, nullStr);
    }
    
    public static String toString(final Supplier<Object> obj, final Supplier<String> supplier) {
        return (obj == null) ? Suppliers.get(supplier) : toString(obj.get(), supplier);
    }
    
    public static <T> String toString(final T obj, final Supplier<String> supplier) {
        return (obj == null) ? Suppliers.get(supplier) : obj.toString();
    }
    
    public static void wait(final Object obj, final Duration duration) throws InterruptedException {
        Objects.requireNonNull(obj);
        DurationUtils.accept(obj::wait, DurationUtils.zeroIfNull(duration));
    }
    
    @Deprecated
    public ObjectUtils() {
    }
    
    static {
        NULL = new Null();
    }
    
    public static class Null implements Serializable
    {
        private static final long serialVersionUID = 7092611880189329093L;
        
        Null() {
        }
        
        private Object readResolve() {
            return ObjectUtils.NULL;
        }
    }
}
