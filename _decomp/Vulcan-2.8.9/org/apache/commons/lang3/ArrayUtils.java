// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import java.util.Map;
import java.util.Random;
import org.apache.commons.lang3.mutable.MutableInt;
import java.util.HashMap;
import java.util.Comparator;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import java.util.BitSet;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class ArrayUtils
{
    public static final boolean[] EMPTY_BOOLEAN_ARRAY;
    public static final Boolean[] EMPTY_BOOLEAN_OBJECT_ARRAY;
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final Byte[] EMPTY_BYTE_OBJECT_ARRAY;
    public static final char[] EMPTY_CHAR_ARRAY;
    public static final Character[] EMPTY_CHARACTER_OBJECT_ARRAY;
    public static final Class<?>[] EMPTY_CLASS_ARRAY;
    public static final double[] EMPTY_DOUBLE_ARRAY;
    public static final Double[] EMPTY_DOUBLE_OBJECT_ARRAY;
    public static final Field[] EMPTY_FIELD_ARRAY;
    public static final float[] EMPTY_FLOAT_ARRAY;
    public static final Float[] EMPTY_FLOAT_OBJECT_ARRAY;
    public static final int[] EMPTY_INT_ARRAY;
    public static final Integer[] EMPTY_INTEGER_OBJECT_ARRAY;
    public static final long[] EMPTY_LONG_ARRAY;
    public static final Long[] EMPTY_LONG_OBJECT_ARRAY;
    public static final Method[] EMPTY_METHOD_ARRAY;
    public static final Object[] EMPTY_OBJECT_ARRAY;
    public static final short[] EMPTY_SHORT_ARRAY;
    public static final Short[] EMPTY_SHORT_OBJECT_ARRAY;
    public static final String[] EMPTY_STRING_ARRAY;
    public static final Throwable[] EMPTY_THROWABLE_ARRAY;
    public static final Type[] EMPTY_TYPE_ARRAY;
    public static final int INDEX_NOT_FOUND = -1;
    
    public static boolean[] add(final boolean[] array, final boolean b) {
        final boolean[] array2 = (boolean[])copyArrayGrow1(array, Boolean.TYPE);
        array2[array2.length - 1] = b;
        return array2;
    }
    
    @Deprecated
    public static boolean[] add(final boolean[] array, final int n, final boolean b) {
        return (boolean[])add(array, n, b, Boolean.TYPE);
    }
    
    public static byte[] add(final byte[] array, final byte b) {
        final byte[] array2 = (byte[])copyArrayGrow1(array, Byte.TYPE);
        array2[array2.length - 1] = b;
        return array2;
    }
    
    @Deprecated
    public static byte[] add(final byte[] array, final int n, final byte b) {
        return (byte[])add(array, n, b, Byte.TYPE);
    }
    
    public static char[] add(final char[] array, final char c) {
        final char[] array2 = (char[])copyArrayGrow1(array, Character.TYPE);
        array2[array2.length - 1] = c;
        return array2;
    }
    
    @Deprecated
    public static char[] add(final char[] array, final int n, final char c) {
        return (char[])add(array, n, c, Character.TYPE);
    }
    
    public static double[] add(final double[] array, final double n) {
        final double[] array2 = (double[])copyArrayGrow1(array, Double.TYPE);
        array2[array2.length - 1] = n;
        return array2;
    }
    
    @Deprecated
    public static double[] add(final double[] array, final int n, final double d) {
        return (double[])add(array, n, d, Double.TYPE);
    }
    
    public static float[] add(final float[] array, final float n) {
        final float[] array2 = (float[])copyArrayGrow1(array, Float.TYPE);
        array2[array2.length - 1] = n;
        return array2;
    }
    
    @Deprecated
    public static float[] add(final float[] array, final int n, final float f) {
        return (float[])add(array, n, f, Float.TYPE);
    }
    
    public static int[] add(final int[] array, final int n) {
        final int[] array2 = (int[])copyArrayGrow1(array, Integer.TYPE);
        array2[array2.length - 1] = n;
        return array2;
    }
    
    @Deprecated
    public static int[] add(final int[] array, final int n, final int i) {
        return (int[])add(array, n, i, Integer.TYPE);
    }
    
    @Deprecated
    public static long[] add(final long[] array, final int n, final long l) {
        return (long[])add(array, n, l, Long.TYPE);
    }
    
    public static long[] add(final long[] array, final long n) {
        final long[] array2 = (long[])copyArrayGrow1(array, Long.TYPE);
        array2[array2.length - 1] = n;
        return array2;
    }
    
    private static Object add(final Object o, final int n, final Object o2, final Class<?> clazz) {
        if (o == null) {
            if (n != 0) {
                throw new IndexOutOfBoundsException("Index: " + n + ", Length: 0");
            }
            final Object instance = Array.newInstance(clazz, 1);
            Array.set(instance, 0, o2);
            return instance;
        }
        else {
            final int length = Array.getLength(o);
            if (n > length || n < 0) {
                throw new IndexOutOfBoundsException("Index: " + n + ", Length: " + length);
            }
            final Object instance2 = Array.newInstance(clazz, length + 1);
            System.arraycopy(o, 0, instance2, 0, n);
            Array.set(instance2, n, o2);
            if (n < length) {
                System.arraycopy(o, n, instance2, n + 1, length - n);
            }
            return instance2;
        }
    }
    
    @Deprecated
    public static short[] add(final short[] array, final int n, final short s) {
        return (short[])add(array, n, s, Short.TYPE);
    }
    
    public static short[] add(final short[] array, final short n) {
        final short[] array2 = (short[])copyArrayGrow1(array, Short.TYPE);
        array2[array2.length - 1] = n;
        return array2;
    }
    
    @Deprecated
    public static <T> T[] add(final T[] array, final int n, final T t) {
        Class<?> clazz;
        if (array != null) {
            clazz = array.getClass().getComponentType();
        }
        else {
            if (t == null) {
                throw new IllegalArgumentException("Array and element cannot both be null");
            }
            clazz = t.getClass();
        }
        return (T[])add(array, n, t, clazz);
    }
    
    public static <T> T[] add(final T[] array, final T t) {
        Class<?> clazz;
        if (array != null) {
            clazz = array.getClass().getComponentType();
        }
        else {
            if (t == null) {
                throw new IllegalArgumentException("Arguments cannot both be null");
            }
            clazz = t.getClass();
        }
        final Object[] array2 = (Object[])copyArrayGrow1(array, clazz);
        array2[array2.length - 1] = t;
        return (T[])array2;
    }
    
    public static boolean[] addAll(final boolean[] array, final boolean... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final boolean[] array3 = new boolean[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return array3;
    }
    
    public static byte[] addAll(final byte[] array, final byte... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final byte[] array3 = new byte[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return array3;
    }
    
    public static char[] addAll(final char[] array, final char... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final char[] array3 = new char[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return array3;
    }
    
    public static double[] addAll(final double[] array, final double... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final double[] array3 = new double[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return array3;
    }
    
    public static float[] addAll(final float[] array, final float... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final float[] array3 = new float[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return array3;
    }
    
    public static int[] addAll(final int[] array, final int... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final int[] array3 = new int[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return array3;
    }
    
    public static long[] addAll(final long[] array, final long... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final long[] array3 = new long[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return array3;
    }
    
    public static short[] addAll(final short[] array, final short... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final short[] array3 = new short[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return array3;
    }
    
    public static <T> T[] addAll(final T[] array, final T... array2) {
        if (array == null) {
            return clone(array2);
        }
        if (array2 == null) {
            return clone(array);
        }
        final Class<?> componentType = array.getClass().getComponentType();
        final Object[] array3 = (Object[])Array.newInstance(componentType, array.length + array2.length);
        System.arraycopy(array, 0, array3, 0, array.length);
        try {
            System.arraycopy(array2, 0, array3, array.length, array2.length);
        }
        catch (final ArrayStoreException cause) {
            final Class<?> componentType2 = array2.getClass().getComponentType();
            if (!componentType.isAssignableFrom(componentType2)) {
                throw new IllegalArgumentException("Cannot store " + componentType2.getName() + " in an array of " + componentType.getName(), cause);
            }
            throw cause;
        }
        return (T[])array3;
    }
    
    public static boolean[] addFirst(final boolean[] array, final boolean b) {
        return (array == null) ? add(array, b) : insert(0, array, b);
    }
    
    public static byte[] addFirst(final byte[] array, final byte b) {
        return (array == null) ? add(array, b) : insert(0, array, b);
    }
    
    public static char[] addFirst(final char[] array, final char c) {
        return (array == null) ? add(array, c) : insert(0, array, c);
    }
    
    public static double[] addFirst(final double[] array, final double n) {
        return (array == null) ? add(array, n) : insert(0, array, n);
    }
    
    public static float[] addFirst(final float[] array, final float n) {
        return (array == null) ? add(array, n) : insert(0, array, n);
    }
    
    public static int[] addFirst(final int[] array, final int n) {
        return (array == null) ? add(array, n) : insert(0, array, n);
    }
    
    public static long[] addFirst(final long[] array, final long n) {
        return (array == null) ? add(array, n) : insert(0, array, n);
    }
    
    public static short[] addFirst(final short[] array, final short n) {
        return (array == null) ? add(array, n) : insert(0, array, n);
    }
    
    public static <T> T[] addFirst(final T[] array, final T t) {
        return (T[])((array == null) ? add(array, (Object)t) : insert(0, array, t));
    }
    
    public static boolean[] clone(final boolean[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static byte[] clone(final byte[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static char[] clone(final char[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static double[] clone(final double[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static float[] clone(final float[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static int[] clone(final int[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static long[] clone(final long[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static short[] clone(final short[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static <T> T[] clone(final T[] array) {
        if (array == null) {
            return null;
        }
        return array.clone();
    }
    
    public static boolean contains(final boolean[] array, final boolean b) {
        return indexOf(array, b) != -1;
    }
    
    public static boolean contains(final byte[] array, final byte b) {
        return indexOf(array, b) != -1;
    }
    
    public static boolean contains(final char[] array, final char c) {
        return indexOf(array, c) != -1;
    }
    
    public static boolean contains(final double[] array, final double n) {
        return indexOf(array, n) != -1;
    }
    
    public static boolean contains(final double[] array, final double n, final double n2) {
        return indexOf(array, n, 0, n2) != -1;
    }
    
    public static boolean contains(final float[] array, final float n) {
        return indexOf(array, n) != -1;
    }
    
    public static boolean contains(final int[] array, final int n) {
        return indexOf(array, n) != -1;
    }
    
    public static boolean contains(final long[] array, final long n) {
        return indexOf(array, n) != -1;
    }
    
    public static boolean contains(final Object[] array, final Object o) {
        return indexOf(array, o) != -1;
    }
    
    public static boolean contains(final short[] array, final short n) {
        return indexOf(array, n) != -1;
    }
    
    private static Object copyArrayGrow1(final Object o, final Class<?> componentType) {
        if (o != null) {
            final int length = Array.getLength(o);
            final Object instance = Array.newInstance(o.getClass().getComponentType(), length + 1);
            System.arraycopy(o, 0, instance, 0, length);
            return instance;
        }
        return Array.newInstance(componentType, 1);
    }
    
    public static <T> T get(final T[] array, final int n) {
        return get(array, n, (T)null);
    }
    
    public static <T> T get(final T[] array, final int n, final T t) {
        return isArrayIndexValid(array, n) ? array[n] : t;
    }
    
    public static int getLength(final Object o) {
        if (o == null) {
            return 0;
        }
        return Array.getLength(o);
    }
    
    public static int hashCode(final Object o) {
        return new HashCodeBuilder().append(o).toHashCode();
    }
    
    public static BitSet indexesOf(final boolean[] array, final boolean b) {
        return indexesOf(array, b, 0);
    }
    
    public static BitSet indexesOf(final boolean[] array, final boolean b, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, b, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final byte[] array, final byte b) {
        return indexesOf(array, b, 0);
    }
    
    public static BitSet indexesOf(final byte[] array, final byte b, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, b, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final char[] array, final char c) {
        return indexesOf(array, c, 0);
    }
    
    public static BitSet indexesOf(final char[] array, final char c, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, c, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final double[] array, final double n) {
        return indexesOf(array, n, 0);
    }
    
    public static BitSet indexesOf(final double[] array, final double n, final double n2) {
        return indexesOf(array, n, 0, n2);
    }
    
    public static BitSet indexesOf(final double[] array, final double n, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, n, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final double[] array, final double n, int i, final double n2) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, n, i, n2);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final float[] array, final float n) {
        return indexesOf(array, n, 0);
    }
    
    public static BitSet indexesOf(final float[] array, final float n, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, n, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final int[] array, final int n) {
        return indexesOf(array, n, 0);
    }
    
    public static BitSet indexesOf(final int[] array, final int n, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, n, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final long[] array, final long n) {
        return indexesOf(array, n, 0);
    }
    
    public static BitSet indexesOf(final long[] array, final long n, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, n, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final Object[] array, final Object o) {
        return indexesOf(array, o, 0);
    }
    
    public static BitSet indexesOf(final Object[] array, final Object o, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, o, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static BitSet indexesOf(final short[] array, final short n) {
        return indexesOf(array, n, 0);
    }
    
    public static BitSet indexesOf(final short[] array, final short n, int i) {
        final BitSet set = new BitSet();
        if (array == null) {
            return set;
        }
        while (i < array.length) {
            i = indexOf(array, n, i);
            if (i == -1) {
                break;
            }
            set.set(i);
            ++i;
        }
        return set;
    }
    
    public static int indexOf(final boolean[] array, final boolean b) {
        return indexOf(array, b, 0);
    }
    
    public static int indexOf(final boolean[] array, final boolean b, int n) {
        if (isEmpty(array)) {
            return -1;
        }
        if (n < 0) {
            n = 0;
        }
        for (int i = n; i < array.length; ++i) {
            if (b == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int indexOf(final byte[] array, final byte b) {
        return indexOf(array, b, 0);
    }
    
    public static int indexOf(final byte[] array, final byte b, int n) {
        if (array == null) {
            return -1;
        }
        if (n < 0) {
            n = 0;
        }
        for (int i = n; i < array.length; ++i) {
            if (b == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int indexOf(final char[] array, final char c) {
        return indexOf(array, c, 0);
    }
    
    public static int indexOf(final char[] array, final char c, int n) {
        if (array == null) {
            return -1;
        }
        if (n < 0) {
            n = 0;
        }
        for (int i = n; i < array.length; ++i) {
            if (c == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int indexOf(final double[] array, final double n) {
        return indexOf(array, n, 0);
    }
    
    public static int indexOf(final double[] array, final double n, final double n2) {
        return indexOf(array, n, 0, n2);
    }
    
    public static int indexOf(final double[] array, final double v, int n) {
        if (isEmpty(array)) {
            return -1;
        }
        if (n < 0) {
            n = 0;
        }
        final boolean naN = Double.isNaN(v);
        for (int i = n; i < array.length; ++i) {
            final double v2 = array[i];
            if (v == v2 || (naN && Double.isNaN(v2))) {
                return i;
            }
        }
        return -1;
    }
    
    public static int indexOf(final double[] array, final double n, int n2, final double n3) {
        if (isEmpty(array)) {
            return -1;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        final double n4 = n - n3;
        final double n5 = n + n3;
        for (int i = n2; i < array.length; ++i) {
            if (array[i] >= n4 && array[i] <= n5) {
                return i;
            }
        }
        return -1;
    }
    
    public static int indexOf(final float[] array, final float n) {
        return indexOf(array, n, 0);
    }
    
    public static int indexOf(final float[] array, final float v, int n) {
        if (isEmpty(array)) {
            return -1;
        }
        if (n < 0) {
            n = 0;
        }
        final boolean naN = Float.isNaN(v);
        for (int i = n; i < array.length; ++i) {
            final float v2 = array[i];
            if (v == v2 || (naN && Float.isNaN(v2))) {
                return i;
            }
        }
        return -1;
    }
    
    public static int indexOf(final int[] array, final int n) {
        return indexOf(array, n, 0);
    }
    
    public static int indexOf(final int[] array, final int n, int n2) {
        if (array == null) {
            return -1;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        for (int i = n2; i < array.length; ++i) {
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int indexOf(final long[] array, final long n) {
        return indexOf(array, n, 0);
    }
    
    public static int indexOf(final long[] array, final long n, int n2) {
        if (array == null) {
            return -1;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        for (int i = n2; i < array.length; ++i) {
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int indexOf(final Object[] array, final Object o) {
        return indexOf(array, o, 0);
    }
    
    public static int indexOf(final Object[] array, final Object o, int n) {
        if (array == null) {
            return -1;
        }
        if (n < 0) {
            n = 0;
        }
        if (o == null) {
            for (int i = n; i < array.length; ++i) {
                if (array[i] == null) {
                    return i;
                }
            }
        }
        else {
            for (int j = n; j < array.length; ++j) {
                if (o.equals(array[j])) {
                    return j;
                }
            }
        }
        return -1;
    }
    
    public static int indexOf(final short[] array, final short n) {
        return indexOf(array, n, 0);
    }
    
    public static int indexOf(final short[] array, final short n, int n2) {
        if (array == null) {
            return -1;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        for (int i = n2; i < array.length; ++i) {
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static boolean[] insert(final int i, final boolean[] array, final boolean... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final boolean[] array3 = new boolean[array.length + array2.length];
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return array3;
    }
    
    public static byte[] insert(final int i, final byte[] array, final byte... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final byte[] array3 = new byte[array.length + array2.length];
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return array3;
    }
    
    public static char[] insert(final int i, final char[] array, final char... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final char[] array3 = new char[array.length + array2.length];
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return array3;
    }
    
    public static double[] insert(final int i, final double[] array, final double... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final double[] array3 = new double[array.length + array2.length];
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return array3;
    }
    
    public static float[] insert(final int i, final float[] array, final float... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final float[] array3 = new float[array.length + array2.length];
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return array3;
    }
    
    public static int[] insert(final int i, final int[] array, final int... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final int[] array3 = new int[array.length + array2.length];
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return array3;
    }
    
    public static long[] insert(final int i, final long[] array, final long... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final long[] array3 = new long[array.length + array2.length];
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return array3;
    }
    
    public static short[] insert(final int i, final short[] array, final short... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final short[] array3 = new short[array.length + array2.length];
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return array3;
    }
    
    @SafeVarargs
    public static <T> T[] insert(final int i, final T[] array, final T... array2) {
        if (array == null) {
            return null;
        }
        if (isEmpty(array2)) {
            return clone(array);
        }
        if (i < 0 || i > array.length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + array.length);
        }
        final Object[] array3 = (Object[])Array.newInstance(array.getClass().getComponentType(), array.length + array2.length);
        System.arraycopy(array2, 0, array3, i, array2.length);
        if (i > 0) {
            System.arraycopy(array, 0, array3, 0, i);
        }
        if (i < array.length) {
            System.arraycopy(array, i, array3, i + array2.length, array.length - i);
        }
        return (T[])array3;
    }
    
    public static <T> boolean isArrayIndexValid(final T[] array, final int n) {
        return n >= 0 && getLength(array) > n;
    }
    
    public static boolean isEmpty(final boolean[] array) {
        return getLength(array) == 0;
    }
    
    public static boolean isEmpty(final byte[] array) {
        return getLength(array) == 0;
    }
    
    public static boolean isEmpty(final char[] array) {
        return getLength(array) == 0;
    }
    
    public static boolean isEmpty(final double[] array) {
        return getLength(array) == 0;
    }
    
    public static boolean isEmpty(final float[] array) {
        return getLength(array) == 0;
    }
    
    public static boolean isEmpty(final int[] array) {
        return getLength(array) == 0;
    }
    
    public static boolean isEmpty(final long[] array) {
        return getLength(array) == 0;
    }
    
    public static boolean isEmpty(final Object[] array) {
        return getLength(array) == 0;
    }
    
    public static boolean isEmpty(final short[] array) {
        return getLength(array) == 0;
    }
    
    @Deprecated
    public static boolean isEquals(final Object o, final Object o2) {
        return new EqualsBuilder().append(o, o2).isEquals();
    }
    
    public static boolean isNotEmpty(final boolean[] array) {
        return !isEmpty(array);
    }
    
    public static boolean isNotEmpty(final byte[] array) {
        return !isEmpty(array);
    }
    
    public static boolean isNotEmpty(final char[] array) {
        return !isEmpty(array);
    }
    
    public static boolean isNotEmpty(final double[] array) {
        return !isEmpty(array);
    }
    
    public static boolean isNotEmpty(final float[] array) {
        return !isEmpty(array);
    }
    
    public static boolean isNotEmpty(final int[] array) {
        return !isEmpty(array);
    }
    
    public static boolean isNotEmpty(final long[] array) {
        return !isEmpty(array);
    }
    
    public static boolean isNotEmpty(final short[] array) {
        return !isEmpty(array);
    }
    
    public static <T> boolean isNotEmpty(final T[] array) {
        return !isEmpty(array);
    }
    
    public static boolean isSameLength(final boolean[] array, final boolean[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameLength(final byte[] array, final byte[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameLength(final char[] array, final char[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameLength(final double[] array, final double[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameLength(final float[] array, final float[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameLength(final int[] array, final int[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameLength(final long[] array, final long[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameLength(final Object o, final Object o2) {
        return getLength(o) == getLength(o2);
    }
    
    public static boolean isSameLength(final Object[] array, final Object[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameLength(final short[] array, final short[] array2) {
        return getLength(array) == getLength(array2);
    }
    
    public static boolean isSameType(final Object o, final Object o2) {
        if (o == null || o2 == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        return o.getClass().getName().equals(o2.getClass().getName());
    }
    
    public static boolean isSorted(final boolean[] array) {
        if (array == null || array.length < 2) {
            return true;
        }
        boolean b = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final boolean b2 = array[i];
            if (BooleanUtils.compare(b, b2) > 0) {
                return false;
            }
            b = b2;
        }
        return true;
    }
    
    public static boolean isSorted(final byte[] array) {
        if (array == null || array.length < 2) {
            return true;
        }
        byte b = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final byte b2 = array[i];
            if (NumberUtils.compare(b, b2) > 0) {
                return false;
            }
            b = b2;
        }
        return true;
    }
    
    public static boolean isSorted(final char[] array) {
        if (array == null || array.length < 2) {
            return true;
        }
        char c = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final char c2 = array[i];
            if (CharUtils.compare(c, c2) > 0) {
                return false;
            }
            c = c2;
        }
        return true;
    }
    
    public static boolean isSorted(final double[] array) {
        if (array == null || array.length < 2) {
            return true;
        }
        double d1 = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final double d2 = array[i];
            if (Double.compare(d1, d2) > 0) {
                return false;
            }
            d1 = d2;
        }
        return true;
    }
    
    public static boolean isSorted(final float[] array) {
        if (array == null || array.length < 2) {
            return true;
        }
        float f1 = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final float f2 = array[i];
            if (Float.compare(f1, f2) > 0) {
                return false;
            }
            f1 = f2;
        }
        return true;
    }
    
    public static boolean isSorted(final int[] array) {
        if (array == null || array.length < 2) {
            return true;
        }
        int n = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final int n2 = array[i];
            if (NumberUtils.compare(n, n2) > 0) {
                return false;
            }
            n = n2;
        }
        return true;
    }
    
    public static boolean isSorted(final long[] array) {
        if (array == null || array.length < 2) {
            return true;
        }
        long n = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final long n2 = array[i];
            if (NumberUtils.compare(n, n2) > 0) {
                return false;
            }
            n = n2;
        }
        return true;
    }
    
    public static boolean isSorted(final short[] array) {
        if (array == null || array.length < 2) {
            return true;
        }
        short n = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final short n2 = array[i];
            if (NumberUtils.compare(n, n2) > 0) {
                return false;
            }
            n = n2;
        }
        return true;
    }
    
    public static <T extends Comparable<? super T>> boolean isSorted(final T[] array) {
        return isSorted(array, Comparable::compareTo);
    }
    
    public static <T> boolean isSorted(final T[] array, final Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator should not be null.");
        }
        if (array == null || array.length < 2) {
            return true;
        }
        T t = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            final T t2 = array[i];
            if (comparator.compare(t, t2) > 0) {
                return false;
            }
            t = t2;
        }
        return true;
    }
    
    public static int lastIndexOf(final boolean[] array, final boolean b) {
        return lastIndexOf(array, b, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final boolean[] array, final boolean b, int n) {
        if (isEmpty(array)) {
            return -1;
        }
        if (n < 0) {
            return -1;
        }
        if (n >= array.length) {
            n = array.length - 1;
        }
        for (int i = n; i >= 0; --i) {
            if (b == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final byte[] array, final byte b) {
        return lastIndexOf(array, b, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final byte[] array, final byte b, int n) {
        if (array == null) {
            return -1;
        }
        if (n < 0) {
            return -1;
        }
        if (n >= array.length) {
            n = array.length - 1;
        }
        for (int i = n; i >= 0; --i) {
            if (b == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final char[] array, final char c) {
        return lastIndexOf(array, c, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final char[] array, final char c, int n) {
        if (array == null) {
            return -1;
        }
        if (n < 0) {
            return -1;
        }
        if (n >= array.length) {
            n = array.length - 1;
        }
        for (int i = n; i >= 0; --i) {
            if (c == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final double[] array, final double n) {
        return lastIndexOf(array, n, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final double[] array, final double n, final double n2) {
        return lastIndexOf(array, n, Integer.MAX_VALUE, n2);
    }
    
    public static int lastIndexOf(final double[] array, final double n, int n2) {
        if (isEmpty(array)) {
            return -1;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n2 >= array.length) {
            n2 = array.length - 1;
        }
        for (int i = n2; i >= 0; --i) {
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final double[] array, final double n, int n2, final double n3) {
        if (isEmpty(array)) {
            return -1;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n2 >= array.length) {
            n2 = array.length - 1;
        }
        final double n4 = n - n3;
        final double n5 = n + n3;
        for (int i = n2; i >= 0; --i) {
            if (array[i] >= n4 && array[i] <= n5) {
                return i;
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final float[] array, final float n) {
        return lastIndexOf(array, n, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final float[] array, final float n, int n2) {
        if (isEmpty(array)) {
            return -1;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n2 >= array.length) {
            n2 = array.length - 1;
        }
        for (int i = n2; i >= 0; --i) {
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final int[] array, final int n) {
        return lastIndexOf(array, n, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final int[] array, final int n, int n2) {
        if (array == null) {
            return -1;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n2 >= array.length) {
            n2 = array.length - 1;
        }
        for (int i = n2; i >= 0; --i) {
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final long[] array, final long n) {
        return lastIndexOf(array, n, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final long[] array, final long n, int n2) {
        if (array == null) {
            return -1;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n2 >= array.length) {
            n2 = array.length - 1;
        }
        for (int i = n2; i >= 0; --i) {
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final Object[] array, final Object o) {
        return lastIndexOf(array, o, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final Object[] array, final Object o, int n) {
        if (array == null) {
            return -1;
        }
        if (n < 0) {
            return -1;
        }
        if (n >= array.length) {
            n = array.length - 1;
        }
        if (o == null) {
            for (int i = n; i >= 0; --i) {
                if (array[i] == null) {
                    return i;
                }
            }
        }
        else if (array.getClass().getComponentType().isInstance(o)) {
            for (int j = n; j >= 0; --j) {
                if (o.equals(array[j])) {
                    return j;
                }
            }
        }
        return -1;
    }
    
    public static int lastIndexOf(final short[] array, final short n) {
        return lastIndexOf(array, n, Integer.MAX_VALUE);
    }
    
    public static int lastIndexOf(final short[] array, final short n, int n2) {
        if (array == null) {
            return -1;
        }
        if (n2 < 0) {
            return -1;
        }
        if (n2 >= array.length) {
            n2 = array.length - 1;
        }
        for (int i = n2; i >= 0; --i) {
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static boolean[] nullToEmpty(final boolean[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_BOOLEAN_ARRAY;
        }
        return array;
    }
    
    public static Boolean[] nullToEmpty(final Boolean[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_BOOLEAN_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static byte[] nullToEmpty(final byte[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_BYTE_ARRAY;
        }
        return array;
    }
    
    public static Byte[] nullToEmpty(final Byte[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_BYTE_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static char[] nullToEmpty(final char[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_CHAR_ARRAY;
        }
        return array;
    }
    
    public static Character[] nullToEmpty(final Character[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_CHARACTER_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static Class<?>[] nullToEmpty(final Class<?>[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_CLASS_ARRAY;
        }
        return array;
    }
    
    public static double[] nullToEmpty(final double[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_DOUBLE_ARRAY;
        }
        return array;
    }
    
    public static Double[] nullToEmpty(final Double[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_DOUBLE_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static float[] nullToEmpty(final float[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_FLOAT_ARRAY;
        }
        return array;
    }
    
    public static Float[] nullToEmpty(final Float[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_FLOAT_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static int[] nullToEmpty(final int[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_INT_ARRAY;
        }
        return array;
    }
    
    public static Integer[] nullToEmpty(final Integer[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_INTEGER_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static long[] nullToEmpty(final long[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_LONG_ARRAY;
        }
        return array;
    }
    
    public static Long[] nullToEmpty(final Long[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_LONG_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static Object[] nullToEmpty(final Object[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static short[] nullToEmpty(final short[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_SHORT_ARRAY;
        }
        return array;
    }
    
    public static Short[] nullToEmpty(final Short[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_SHORT_OBJECT_ARRAY;
        }
        return array;
    }
    
    public static String[] nullToEmpty(final String[] array) {
        if (isEmpty(array)) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        return array;
    }
    
    public static <T> T[] nullToEmpty(final T[] array, final Class<T[]> clazz) {
        if (clazz == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        if (array == null) {
            return clazz.cast(Array.newInstance(clazz.getComponentType(), 0));
        }
        return array;
    }
    
    public static boolean[] remove(final boolean[] array, final int n) {
        return (boolean[])remove((Object)array, n);
    }
    
    public static byte[] remove(final byte[] array, final int n) {
        return (byte[])remove((Object)array, n);
    }
    
    public static char[] remove(final char[] array, final int n) {
        return (char[])remove((Object)array, n);
    }
    
    public static double[] remove(final double[] array, final int n) {
        return (double[])remove((Object)array, n);
    }
    
    public static float[] remove(final float[] array, final int n) {
        return (float[])remove((Object)array, n);
    }
    
    public static int[] remove(final int[] array, final int n) {
        return (int[])remove((Object)array, n);
    }
    
    public static long[] remove(final long[] array, final int n) {
        return (long[])remove((Object)array, n);
    }
    
    private static Object remove(final Object o, final int i) {
        final int length = getLength(o);
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + length);
        }
        final Object instance = Array.newInstance(o.getClass().getComponentType(), length - 1);
        System.arraycopy(o, 0, instance, 0, i);
        if (i < length - 1) {
            System.arraycopy(o, i + 1, instance, i, length - i - 1);
        }
        return instance;
    }
    
    public static short[] remove(final short[] array, final int n) {
        return (short[])remove((Object)array, n);
    }
    
    public static <T> T[] remove(final T[] array, final int n) {
        return (T[])remove((Object)array, n);
    }
    
    public static boolean[] removeAll(final boolean[] array, final int... array2) {
        return (boolean[])removeAll((Object)array, array2);
    }
    
    public static byte[] removeAll(final byte[] array, final int... array2) {
        return (byte[])removeAll((Object)array, array2);
    }
    
    public static char[] removeAll(final char[] array, final int... array2) {
        return (char[])removeAll((Object)array, array2);
    }
    
    public static double[] removeAll(final double[] array, final int... array2) {
        return (double[])removeAll((Object)array, array2);
    }
    
    public static float[] removeAll(final float[] array, final int... array2) {
        return (float[])removeAll((Object)array, array2);
    }
    
    public static int[] removeAll(final int[] array, final int... array2) {
        return (int[])removeAll((Object)array, array2);
    }
    
    public static long[] removeAll(final long[] array, final int... array2) {
        return (long[])removeAll((Object)array, array2);
    }
    
    static Object removeAll(final Object o, final BitSet set) {
        if (o == null) {
            return null;
        }
        final int length = getLength(o);
        final Object instance = Array.newInstance(o.getClass().getComponentType(), length - set.cardinality());
        int nextClearBit = 0;
        int n = 0;
        int nextSetBit;
        while ((nextSetBit = set.nextSetBit(nextClearBit)) != -1) {
            final int n2 = nextSetBit - nextClearBit;
            if (n2 > 0) {
                System.arraycopy(o, nextClearBit, instance, n, n2);
                n += n2;
            }
            nextClearBit = set.nextClearBit(nextSetBit);
        }
        final int n3 = length - nextClearBit;
        if (n3 > 0) {
            System.arraycopy(o, nextClearBit, instance, n, n3);
        }
        return instance;
    }
    
    static Object removeAll(final Object o, final int... array) {
        final int length = getLength(o);
        int n = 0;
        final int[] sort = ArraySorter.sort(clone(array));
        if (isNotEmpty(sort)) {
            int length2 = sort.length;
            int n2 = length;
            while (--length2 >= 0) {
                final int i = sort[length2];
                if (i < 0 || i >= length) {
                    throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + length);
                }
                if (i >= n2) {
                    continue;
                }
                ++n;
                n2 = i;
            }
        }
        final Object instance = Array.newInstance(o.getClass().getComponentType(), length - n);
        if (n < length) {
            int n3 = length;
            int n4 = length - n;
            for (int j = sort.length - 1; j >= 0; --j) {
                final int n5 = sort[j];
                if (n3 - n5 > 1) {
                    final int n6 = n3 - n5 - 1;
                    n4 -= n6;
                    System.arraycopy(o, n5 + 1, instance, n4, n6);
                }
                n3 = n5;
            }
            if (n3 > 0) {
                System.arraycopy(o, 0, instance, 0, n3);
            }
        }
        return instance;
    }
    
    public static short[] removeAll(final short[] array, final int... array2) {
        return (short[])removeAll((Object)array, array2);
    }
    
    public static <T> T[] removeAll(final T[] array, final int... array2) {
        return (T[])removeAll((Object)array, array2);
    }
    
    @Deprecated
    public static boolean[] removeAllOccurences(final boolean[] array, final boolean b) {
        return (boolean[])removeAll((Object)array, indexesOf(array, b));
    }
    
    @Deprecated
    public static byte[] removeAllOccurences(final byte[] array, final byte b) {
        return (byte[])removeAll((Object)array, indexesOf(array, b));
    }
    
    @Deprecated
    public static char[] removeAllOccurences(final char[] array, final char c) {
        return (char[])removeAll((Object)array, indexesOf(array, c));
    }
    
    @Deprecated
    public static double[] removeAllOccurences(final double[] array, final double n) {
        return (double[])removeAll((Object)array, indexesOf(array, n));
    }
    
    @Deprecated
    public static float[] removeAllOccurences(final float[] array, final float n) {
        return (float[])removeAll((Object)array, indexesOf(array, n));
    }
    
    @Deprecated
    public static int[] removeAllOccurences(final int[] array, final int n) {
        return (int[])removeAll((Object)array, indexesOf(array, n));
    }
    
    @Deprecated
    public static long[] removeAllOccurences(final long[] array, final long n) {
        return (long[])removeAll((Object)array, indexesOf(array, n));
    }
    
    @Deprecated
    public static short[] removeAllOccurences(final short[] array, final short n) {
        return (short[])removeAll((Object)array, indexesOf(array, n));
    }
    
    @Deprecated
    public static <T> T[] removeAllOccurences(final T[] array, final T t) {
        return (T[])removeAll((Object)array, indexesOf(array, t));
    }
    
    public static boolean[] removeAllOccurrences(final boolean[] array, final boolean b) {
        return (boolean[])removeAll((Object)array, indexesOf(array, b));
    }
    
    public static byte[] removeAllOccurrences(final byte[] array, final byte b) {
        return (byte[])removeAll((Object)array, indexesOf(array, b));
    }
    
    public static char[] removeAllOccurrences(final char[] array, final char c) {
        return (char[])removeAll((Object)array, indexesOf(array, c));
    }
    
    public static double[] removeAllOccurrences(final double[] array, final double n) {
        return (double[])removeAll((Object)array, indexesOf(array, n));
    }
    
    public static float[] removeAllOccurrences(final float[] array, final float n) {
        return (float[])removeAll((Object)array, indexesOf(array, n));
    }
    
    public static int[] removeAllOccurrences(final int[] array, final int n) {
        return (int[])removeAll((Object)array, indexesOf(array, n));
    }
    
    public static long[] removeAllOccurrences(final long[] array, final long n) {
        return (long[])removeAll((Object)array, indexesOf(array, n));
    }
    
    public static short[] removeAllOccurrences(final short[] array, final short n) {
        return (short[])removeAll((Object)array, indexesOf(array, n));
    }
    
    public static <T> T[] removeAllOccurrences(final T[] array, final T t) {
        return (T[])removeAll((Object)array, indexesOf(array, t));
    }
    
    public static boolean[] removeElement(final boolean[] array, final boolean b) {
        final int index = indexOf(array, b);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static byte[] removeElement(final byte[] array, final byte b) {
        final int index = indexOf(array, b);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static char[] removeElement(final char[] array, final char c) {
        final int index = indexOf(array, c);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static double[] removeElement(final double[] array, final double n) {
        final int index = indexOf(array, n);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static float[] removeElement(final float[] array, final float n) {
        final int index = indexOf(array, n);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static int[] removeElement(final int[] array, final int n) {
        final int index = indexOf(array, n);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static long[] removeElement(final long[] array, final long n) {
        final int index = indexOf(array, n);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static short[] removeElement(final short[] array, final short n) {
        final int index = indexOf(array, n);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static <T> T[] removeElement(final T[] array, final Object o) {
        final int index = indexOf(array, o);
        if (index == -1) {
            return clone(array);
        }
        return remove(array, index);
    }
    
    public static boolean[] removeElements(final boolean[] array, final boolean... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(2);
        for (final Boolean value : array2) {
            final MutableInt mutableInt = hashMap.get(value);
            if (mutableInt == null) {
                hashMap.put(value, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final boolean b = array[j];
            final MutableInt mutableInt2 = hashMap.get(b);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(b);
                }
                set.set(j);
            }
        }
        return (boolean[])removeAll((Object)array, set);
    }
    
    public static byte[] removeElements(final byte[] array, final byte... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(array2.length);
        for (final Byte value : array2) {
            final MutableInt mutableInt = (MutableInt)hashMap.get(value);
            if (mutableInt == null) {
                hashMap.put(value, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final byte b = array[j];
            final MutableInt mutableInt2 = (MutableInt)hashMap.get(b);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(b);
                }
                set.set(j);
            }
        }
        return (byte[])removeAll((Object)array, set);
    }
    
    public static char[] removeElements(final char[] array, final char... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(array2.length);
        for (final Character value : array2) {
            final MutableInt mutableInt = hashMap.get(value);
            if (mutableInt == null) {
                hashMap.put(value, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final char c = array[j];
            final MutableInt mutableInt2 = hashMap.get(c);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(c);
                }
                set.set(j);
            }
        }
        return (char[])removeAll((Object)array, set);
    }
    
    public static double[] removeElements(final double[] array, final double... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(array2.length);
        for (final Double value : array2) {
            final MutableInt mutableInt = hashMap.get(value);
            if (mutableInt == null) {
                hashMap.put(value, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final double n = array[j];
            final MutableInt mutableInt2 = hashMap.get(n);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(n);
                }
                set.set(j);
            }
        }
        return (double[])removeAll((Object)array, set);
    }
    
    public static float[] removeElements(final float[] array, final float... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(array2.length);
        for (final Float value : array2) {
            final MutableInt mutableInt = hashMap.get(value);
            if (mutableInt == null) {
                hashMap.put(value, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final float n = array[j];
            final MutableInt mutableInt2 = hashMap.get(n);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(n);
                }
                set.set(j);
            }
        }
        return (float[])removeAll((Object)array, set);
    }
    
    public static int[] removeElements(final int[] array, final int... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(array2.length);
        for (final Integer value : array2) {
            final MutableInt mutableInt = hashMap.get(value);
            if (mutableInt == null) {
                hashMap.put(value, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final int n = array[j];
            final MutableInt mutableInt2 = hashMap.get(n);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(n);
                }
                set.set(j);
            }
        }
        return (int[])removeAll((Object)array, set);
    }
    
    public static long[] removeElements(final long[] array, final long... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(array2.length);
        for (final Long value : array2) {
            final MutableInt mutableInt = hashMap.get(value);
            if (mutableInt == null) {
                hashMap.put(value, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final long n = array[j];
            final MutableInt mutableInt2 = hashMap.get(n);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(n);
                }
                set.set(j);
            }
        }
        return (long[])removeAll((Object)array, set);
    }
    
    public static short[] removeElements(final short[] array, final short... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(array2.length);
        for (final Short value : array2) {
            final MutableInt mutableInt = hashMap.get(value);
            if (mutableInt == null) {
                hashMap.put(value, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final short n = array[j];
            final MutableInt mutableInt2 = hashMap.get(n);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(n);
                }
                set.set(j);
            }
        }
        return (short[])removeAll((Object)array, set);
    }
    
    @SafeVarargs
    public static <T> T[] removeElements(final T[] array, final T... array2) {
        if (isEmpty(array) || isEmpty(array2)) {
            return clone(array);
        }
        final HashMap hashMap = new HashMap(array2.length);
        for (final T t : array2) {
            final MutableInt mutableInt = hashMap.get(t);
            if (mutableInt == null) {
                hashMap.put(t, new MutableInt(1));
            }
            else {
                mutableInt.increment();
            }
        }
        final BitSet set = new BitSet();
        for (int j = 0; j < array.length; ++j) {
            final T t2 = array[j];
            final MutableInt mutableInt2 = hashMap.get(t2);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    hashMap.remove(t2);
                }
                set.set(j);
            }
        }
        return (T[])removeAll((Object)array, set);
    }
    
    public static void reverse(final boolean[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final boolean[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final boolean b2 = array[i];
            array[i] = array[max];
            array[max] = b2;
        }
    }
    
    public static void reverse(final byte[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final byte[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final byte b2 = array[i];
            array[i] = array[max];
            array[max] = b2;
        }
    }
    
    public static void reverse(final char[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final char[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final char c = array[i];
            array[i] = array[max];
            array[max] = c;
        }
    }
    
    public static void reverse(final double[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final double[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final double n = array[i];
            array[i] = array[max];
            array[max] = n;
        }
    }
    
    public static void reverse(final float[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final float[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final float n = array[i];
            array[i] = array[max];
            array[max] = n;
        }
    }
    
    public static void reverse(final int[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final int[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final int n = array[i];
            array[i] = array[max];
            array[max] = n;
        }
    }
    
    public static void reverse(final long[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final long[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final long n = array[i];
            array[i] = array[max];
            array[max] = n;
        }
    }
    
    public static void reverse(final Object[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final Object[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final Object o = array[i];
            array[i] = array[max];
            array[max] = o;
        }
    }
    
    public static void reverse(final short[] array) {
        if (array == null) {
            return;
        }
        reverse(array, 0, array.length);
    }
    
    public static void reverse(final short[] array, final int a, final int b) {
        if (array == null) {
            return;
        }
        for (int max = Math.max(a, 0), i = Math.min(array.length, b) - 1; i > max; --i, ++max) {
            final short n = array[i];
            array[i] = array[max];
            array[max] = n;
        }
    }
    
    public static void shift(final boolean[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final boolean[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shift(final byte[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final byte[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shift(final char[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final char[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shift(final double[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final double[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shift(final float[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final float[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shift(final int[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final int[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shift(final long[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final long[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shift(final Object[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final Object[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shift(final short[] array, final int n) {
        if (array == null) {
            return;
        }
        shift(array, 0, array.length, n);
    }
    
    public static void shift(final short[] array, int n, int length, int n2) {
        if (array == null) {
            return;
        }
        if (n >= array.length - 1 || length <= 0) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (length >= array.length) {
            length = array.length;
        }
        int n3 = length - n;
        if (n3 <= 1) {
            return;
        }
        n2 %= n3;
        if (n2 < 0) {
            n2 += n3;
        }
        while (n3 > 1 && n2 > 0) {
            final int n4 = n3 - n2;
            if (n2 > n4) {
                swap(array, n, n + n3 - n4, n4);
                n3 = n2;
                n2 -= n4;
            }
            else {
                if (n2 >= n4) {
                    swap(array, n, n + n4, n2);
                    break;
                }
                swap(array, n, n + n4, n2);
                n += n2;
                n3 = n4;
            }
        }
    }
    
    public static void shuffle(final boolean[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final boolean[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static void shuffle(final byte[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final byte[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static void shuffle(final char[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final char[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static void shuffle(final double[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final double[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static void shuffle(final float[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final float[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static void shuffle(final int[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final int[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static void shuffle(final long[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final long[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static void shuffle(final Object[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final Object[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static void shuffle(final short[] array) {
        shuffle(array, new Random());
    }
    
    public static void shuffle(final short[] array, final Random random) {
        for (int i = array.length; i > 1; --i) {
            swap(array, i - 1, random.nextInt(i), 1);
        }
    }
    
    public static boolean[] subarray(final boolean[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int n2 = length - n;
        if (n2 <= 0) {
            return ArrayUtils.EMPTY_BOOLEAN_ARRAY;
        }
        final boolean[] array2 = new boolean[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return array2;
    }
    
    public static byte[] subarray(final byte[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int n2 = length - n;
        if (n2 <= 0) {
            return ArrayUtils.EMPTY_BYTE_ARRAY;
        }
        final byte[] array2 = new byte[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return array2;
    }
    
    public static char[] subarray(final char[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int n2 = length - n;
        if (n2 <= 0) {
            return ArrayUtils.EMPTY_CHAR_ARRAY;
        }
        final char[] array2 = new char[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return array2;
    }
    
    public static double[] subarray(final double[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int n2 = length - n;
        if (n2 <= 0) {
            return ArrayUtils.EMPTY_DOUBLE_ARRAY;
        }
        final double[] array2 = new double[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return array2;
    }
    
    public static float[] subarray(final float[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int n2 = length - n;
        if (n2 <= 0) {
            return ArrayUtils.EMPTY_FLOAT_ARRAY;
        }
        final float[] array2 = new float[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return array2;
    }
    
    public static int[] subarray(final int[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int n2 = length - n;
        if (n2 <= 0) {
            return ArrayUtils.EMPTY_INT_ARRAY;
        }
        final int[] array2 = new int[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return array2;
    }
    
    public static long[] subarray(final long[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int n2 = length - n;
        if (n2 <= 0) {
            return ArrayUtils.EMPTY_LONG_ARRAY;
        }
        final long[] array2 = new long[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return array2;
    }
    
    public static short[] subarray(final short[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int n2 = length - n;
        if (n2 <= 0) {
            return ArrayUtils.EMPTY_SHORT_ARRAY;
        }
        final short[] array2 = new short[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return array2;
    }
    
    public static <T> T[] subarray(final T[] array, int n, int length) {
        if (array == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        if (length > array.length) {
            length = array.length;
        }
        final int length2 = length - n;
        final Class<?> componentType = array.getClass().getComponentType();
        if (length2 <= 0) {
            return (T[])Array.newInstance(componentType, 0);
        }
        final Object[] array2 = (Object[])Array.newInstance(componentType, length2);
        System.arraycopy(array, n, array2, 0, length2);
        return (T[])array2;
    }
    
    public static void swap(final boolean[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final boolean[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final boolean b = array[n];
            array[n] = array[n2];
            array[n2] = b;
        }
    }
    
    public static void swap(final byte[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final byte[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final byte b = array[n];
            array[n] = array[n2];
            array[n2] = b;
        }
    }
    
    public static void swap(final char[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final char[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final char c = array[n];
            array[n] = array[n2];
            array[n2] = c;
        }
    }
    
    public static void swap(final double[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final double[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final double n3 = array[n];
            array[n] = array[n2];
            array[n2] = n3;
        }
    }
    
    public static void swap(final float[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final float[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final float n3 = array[n];
            array[n] = array[n2];
            array[n2] = n3;
        }
    }
    
    public static void swap(final int[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final int[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final int n3 = array[n];
            array[n] = array[n2];
            array[n2] = n3;
        }
    }
    
    public static void swap(final long[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final long[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final long n3 = array[n];
            array[n] = array[n2];
            array[n2] = n3;
        }
    }
    
    public static void swap(final Object[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final Object[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final Object o = array[n];
            array[n] = array[n2];
            array[n2] = o;
        }
    }
    
    public static void swap(final short[] array, final int n, final int n2) {
        if (isEmpty(array)) {
            return;
        }
        swap(array, n, n2, 1);
    }
    
    public static void swap(final short[] array, int n, int n2, int min) {
        if (isEmpty(array) || n >= array.length || n2 >= array.length) {
            return;
        }
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n == n2) {
            return;
        }
        min = Math.min(Math.min(min, array.length - n), array.length - n2);
        for (int i = 0; i < min; ++i, ++n, ++n2) {
            final short n3 = array[n];
            array[n] = array[n2];
            array[n2] = n3;
        }
    }
    
    public static <T> T[] toArray(final T... array) {
        return array;
    }
    
    public static Map<Object, Object> toMap(final Object[] array) {
        if (array == null) {
            return null;
        }
        final HashMap hashMap = new HashMap((int)(array.length * 1.5));
        for (int i = 0; i < array.length; ++i) {
            final Object o = array[i];
            if (o instanceof Map.Entry) {
                final Map.Entry entry = (Map.Entry)o;
                hashMap.put(entry.getKey(), entry.getValue());
            }
            else {
                if (!(o instanceof Object[])) {
                    throw new IllegalArgumentException("Array element " + i + ", '" + o + "', is neither of type Map.Entry nor an Array");
                }
                final Object[] array2 = (Object[])o;
                if (array2.length < 2) {
                    throw new IllegalArgumentException("Array element " + i + ", '" + o + "', has a length less than 2");
                }
                hashMap.put(array2[0], array2[1]);
            }
        }
        return hashMap;
    }
    
    public static Boolean[] toObject(final boolean[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_BOOLEAN_OBJECT_ARRAY;
        }
        final Boolean[] array2 = new Boolean[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = (array[i] ? Boolean.TRUE : Boolean.FALSE);
        }
        return array2;
    }
    
    public static Byte[] toObject(final byte[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_BYTE_OBJECT_ARRAY;
        }
        final Byte[] array2 = new Byte[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static Character[] toObject(final char[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_CHARACTER_OBJECT_ARRAY;
        }
        final Character[] array2 = new Character[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static Double[] toObject(final double[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_DOUBLE_OBJECT_ARRAY;
        }
        final Double[] array2 = new Double[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static Float[] toObject(final float[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_FLOAT_OBJECT_ARRAY;
        }
        final Float[] array2 = new Float[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static Integer[] toObject(final int[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_INTEGER_OBJECT_ARRAY;
        }
        final Integer[] array2 = new Integer[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static Long[] toObject(final long[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_LONG_OBJECT_ARRAY;
        }
        final Long[] array2 = new Long[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static Short[] toObject(final short[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_SHORT_OBJECT_ARRAY;
        }
        final Short[] array2 = new Short[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static boolean[] toPrimitive(final Boolean[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_BOOLEAN_ARRAY;
        }
        final boolean[] array2 = new boolean[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static boolean[] toPrimitive(final Boolean[] array, final boolean b) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_BOOLEAN_ARRAY;
        }
        final boolean[] array2 = new boolean[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Boolean b2 = array[i];
            array2[i] = ((b2 == null) ? b : b2);
        }
        return array2;
    }
    
    public static byte[] toPrimitive(final Byte[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_BYTE_ARRAY;
        }
        final byte[] array2 = new byte[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static byte[] toPrimitive(final Byte[] array, final byte b) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_BYTE_ARRAY;
        }
        final byte[] array2 = new byte[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Byte b2 = array[i];
            array2[i] = ((b2 == null) ? b : b2);
        }
        return array2;
    }
    
    public static char[] toPrimitive(final Character[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_CHAR_ARRAY;
        }
        final char[] array2 = new char[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static char[] toPrimitive(final Character[] array, final char c) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_CHAR_ARRAY;
        }
        final char[] array2 = new char[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Character c2 = array[i];
            array2[i] = ((c2 == null) ? c : c2);
        }
        return array2;
    }
    
    public static double[] toPrimitive(final Double[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_DOUBLE_ARRAY;
        }
        final double[] array2 = new double[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static double[] toPrimitive(final Double[] array, final double n) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_DOUBLE_ARRAY;
        }
        final double[] array2 = new double[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Double n2 = array[i];
            array2[i] = ((n2 == null) ? n : n2);
        }
        return array2;
    }
    
    public static float[] toPrimitive(final Float[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_FLOAT_ARRAY;
        }
        final float[] array2 = new float[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static float[] toPrimitive(final Float[] array, final float n) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_FLOAT_ARRAY;
        }
        final float[] array2 = new float[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Float n2 = array[i];
            array2[i] = ((n2 == null) ? n : n2);
        }
        return array2;
    }
    
    public static int[] toPrimitive(final Integer[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_INT_ARRAY;
        }
        final int[] array2 = new int[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static int[] toPrimitive(final Integer[] array, final int n) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_INT_ARRAY;
        }
        final int[] array2 = new int[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Integer n2 = array[i];
            array2[i] = ((n2 == null) ? n : n2);
        }
        return array2;
    }
    
    public static long[] toPrimitive(final Long[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_LONG_ARRAY;
        }
        final long[] array2 = new long[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static long[] toPrimitive(final Long[] array, final long n) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_LONG_ARRAY;
        }
        final long[] array2 = new long[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Long n2 = array[i];
            array2[i] = ((n2 == null) ? n : n2);
        }
        return array2;
    }
    
    public static Object toPrimitive(final Object o) {
        if (o == null) {
            return null;
        }
        final Class<?> wrapperToPrimitive = ClassUtils.wrapperToPrimitive(o.getClass().getComponentType());
        if (Boolean.TYPE.equals(wrapperToPrimitive)) {
            return toPrimitive((Boolean[])o);
        }
        if (Character.TYPE.equals(wrapperToPrimitive)) {
            return toPrimitive((Character[])o);
        }
        if (Byte.TYPE.equals(wrapperToPrimitive)) {
            return toPrimitive((Byte[])o);
        }
        if (Integer.TYPE.equals(wrapperToPrimitive)) {
            return toPrimitive((Integer[])o);
        }
        if (Long.TYPE.equals(wrapperToPrimitive)) {
            return toPrimitive((Long[])o);
        }
        if (Short.TYPE.equals(wrapperToPrimitive)) {
            return toPrimitive((Short[])o);
        }
        if (Double.TYPE.equals(wrapperToPrimitive)) {
            return toPrimitive((Double[])o);
        }
        if (Float.TYPE.equals(wrapperToPrimitive)) {
            return toPrimitive((Float[])o);
        }
        return o;
    }
    
    public static short[] toPrimitive(final Short[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_SHORT_ARRAY;
        }
        final short[] array2 = new short[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static short[] toPrimitive(final Short[] array, final short n) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_SHORT_ARRAY;
        }
        final short[] array2 = new short[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Short n2 = array[i];
            array2[i] = ((n2 == null) ? n : n2);
        }
        return array2;
    }
    
    public static String toString(final Object o) {
        return toString(o, "{}");
    }
    
    public static String toString(final Object o, final String s) {
        if (o == null) {
            return s;
        }
        return new ToStringBuilder(o, ToStringStyle.SIMPLE_STYLE).append(o).toString();
    }
    
    public static String[] toStringArray(final Object[] array) {
        if (array == null) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        final String[] array2 = new String[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i].toString();
        }
        return array2;
    }
    
    public static String[] toStringArray(final Object[] array, final String s) {
        if (null == array) {
            return null;
        }
        if (array.length == 0) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        final String[] array2 = new String[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Object o = array[i];
            array2[i] = ((o == null) ? s : o.toString());
        }
        return array2;
    }
    
    static {
        EMPTY_BOOLEAN_ARRAY = new boolean[0];
        EMPTY_BOOLEAN_OBJECT_ARRAY = new Boolean[0];
        EMPTY_BYTE_ARRAY = new byte[0];
        EMPTY_BYTE_OBJECT_ARRAY = new Byte[0];
        EMPTY_CHAR_ARRAY = new char[0];
        EMPTY_CHARACTER_OBJECT_ARRAY = new Character[0];
        EMPTY_CLASS_ARRAY = new Class[0];
        EMPTY_DOUBLE_ARRAY = new double[0];
        EMPTY_DOUBLE_OBJECT_ARRAY = new Double[0];
        EMPTY_FIELD_ARRAY = new Field[0];
        EMPTY_FLOAT_ARRAY = new float[0];
        EMPTY_FLOAT_OBJECT_ARRAY = new Float[0];
        EMPTY_INT_ARRAY = new int[0];
        EMPTY_INTEGER_OBJECT_ARRAY = new Integer[0];
        EMPTY_LONG_ARRAY = new long[0];
        EMPTY_LONG_OBJECT_ARRAY = new Long[0];
        EMPTY_METHOD_ARRAY = new Method[0];
        EMPTY_OBJECT_ARRAY = new Object[0];
        EMPTY_SHORT_ARRAY = new short[0];
        EMPTY_SHORT_OBJECT_ARRAY = new Short[0];
        EMPTY_STRING_ARRAY = new String[0];
        EMPTY_THROWABLE_ARRAY = new Throwable[0];
        EMPTY_TYPE_ARRAY = new Type[0];
    }
}
