// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.Serializable;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.Arrays;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

public final class ArrayHelper
{
    public static final boolean[] TRUE;
    public static final boolean[] FALSE;
    public static final String[] EMPTY_STRING_ARRAY;
    public static final int[] EMPTY_INT_ARRAY;
    public static final boolean[] EMPTY_BOOLEAN_ARRAY;
    public static final Class[] EMPTY_CLASS_ARRAY;
    public static final Object[] EMPTY_OBJECT_ARRAY;
    public static final Type[] EMPTY_TYPE_ARRAY;
    public static final byte[] EMPTY_BYTE_ARRAY;
    private static final int SEED = 23;
    private static final int PRIME_NUMBER = 37;
    
    public static boolean contains(final Object[] array, final Object object) {
        return indexOf(array, object) > -1;
    }
    
    public static boolean contains(final int[] array, final int value) {
        for (int i = 0; i < array.length; ++i) {
            if (array[i] == value) {
                return true;
            }
        }
        return false;
    }
    
    public static int indexOf(final Object[] array, final Object object) {
        return indexOf(array, array.length, object);
    }
    
    public static int indexOf(final Object[] array, final int end, final Object object) {
        for (int i = 0; i < end; ++i) {
            if (object.equals(array[i])) {
                return i;
            }
        }
        return -1;
    }
    
    public static <T> T[] filledArray(final T value, final Class<T> valueJavaType, final int size) {
        final T[] array = (T[])Array.newInstance(valueJavaType, size);
        Arrays.fill(array, value);
        return array;
    }
    
    public static String[] toStringArray(final Object[] objects) {
        final int length = objects.length;
        final String[] result = new String[length];
        for (int i = 0; i < length; ++i) {
            result[i] = objects[i].toString();
        }
        return result;
    }
    
    public static String[] fillArray(final String value, final int length) {
        final String[] result = new String[length];
        Arrays.fill(result, value);
        return result;
    }
    
    public static int[] fillArray(final int value, final int length) {
        final int[] result = new int[length];
        Arrays.fill(result, value);
        return result;
    }
    
    public static LockMode[] fillArray(final LockMode lockMode, final int length) {
        final LockMode[] array = new LockMode[length];
        Arrays.fill(array, lockMode);
        return array;
    }
    
    public static LockOptions[] fillArray(final LockOptions lockOptions, final int length) {
        final LockOptions[] array = new LockOptions[length];
        Arrays.fill(array, lockOptions);
        return array;
    }
    
    public static String[] toStringArray(final Collection<String> coll) {
        return coll.toArray(ArrayHelper.EMPTY_STRING_ARRAY);
    }
    
    public static Object[] toObjectArray(final Collection<Object> coll) {
        return coll.toArray(ArrayHelper.EMPTY_OBJECT_ARRAY);
    }
    
    public static String[][] to2DStringArray(final Collection<String[]> coll) {
        return coll.toArray(new String[0][]);
    }
    
    public static int[][] to2DIntArray(final Collection<int[]> coll) {
        return coll.toArray(new int[0][]);
    }
    
    public static Type[] toTypeArray(final Collection<Type> coll) {
        return coll.toArray(ArrayHelper.EMPTY_TYPE_ARRAY);
    }
    
    public static int[] toIntArray(final Collection<Integer> coll) {
        final Iterator<Integer> iter = coll.iterator();
        final int[] arr = new int[coll.size()];
        int i = 0;
        while (iter.hasNext()) {
            arr[i++] = iter.next();
        }
        return arr;
    }
    
    public static boolean[] toBooleanArray(final Collection<Boolean> coll) {
        final Iterator<Boolean> iter = coll.iterator();
        final boolean[] arr = new boolean[coll.size()];
        int i = 0;
        while (iter.hasNext()) {
            arr[i++] = iter.next();
        }
        return arr;
    }
    
    public static Object[] typecast(final Object[] array, final Object[] to) {
        return Arrays.asList(array).toArray(to);
    }
    
    public static String[] slice(final String[] strings, final int begin, final int length) {
        final String[] result = new String[length];
        System.arraycopy(strings, begin, result, 0, length);
        return result;
    }
    
    public static Object[] slice(final Object[] objects, final int begin, final int length) {
        final Object[] result = new Object[length];
        System.arraycopy(objects, begin, result, 0, length);
        return result;
    }
    
    public static <T> List<T> toList(final Iterator<T> iter) {
        final List<T> list = new ArrayList<T>();
        while (iter.hasNext()) {
            list.add(iter.next());
        }
        return list;
    }
    
    public static String[] join(final String[] x, final String[] y) {
        final String[] result = new String[x.length + y.length];
        System.arraycopy(x, 0, result, 0, x.length);
        System.arraycopy(y, 0, result, x.length, y.length);
        return result;
    }
    
    public static String[] join(final String[] x, final String[] y, final boolean[] use) {
        final String[] result = new String[x.length + countTrue(use)];
        System.arraycopy(x, 0, result, 0, x.length);
        int k = x.length;
        for (int i = 0; i < y.length; ++i) {
            if (use[i]) {
                result[k++] = y[i];
            }
        }
        return result;
    }
    
    public static int[] join(final int[] x, final int[] y) {
        final int[] result = new int[x.length + y.length];
        System.arraycopy(x, 0, result, 0, x.length);
        System.arraycopy(y, 0, result, x.length, y.length);
        return result;
    }
    
    public static <T> T[] join(final T[] x, final T... y) {
        final T[] result = (T[])Array.newInstance(x.getClass().getComponentType(), x.length + y.length);
        System.arraycopy(x, 0, result, 0, x.length);
        System.arraycopy(y, 0, result, x.length, y.length);
        return result;
    }
    
    private ArrayHelper() {
    }
    
    public static String toString(final Object[] array) {
        final StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < array.length; ++i) {
            sb.append(array[i]);
            if (i < array.length - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    
    public static boolean isAllNegative(final int[] array) {
        for (final int anArray : array) {
            if (anArray >= 0) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isAllTrue(final boolean... array) {
        for (final boolean anArray : array) {
            if (!anArray) {
                return false;
            }
        }
        return true;
    }
    
    public static int countTrue(final boolean... array) {
        int result = 0;
        for (final boolean anArray : array) {
            if (anArray) {
                ++result;
            }
        }
        return result;
    }
    
    public static boolean isAllFalse(final boolean... array) {
        for (final boolean anArray : array) {
            if (anArray) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isAnyTrue(final boolean... values) {
        for (final boolean value : values) {
            if (value) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean[] negate(final boolean[] valueNullness) {
        final boolean[] result = new boolean[valueNullness.length];
        for (int i = 0; i < valueNullness.length; ++i) {
            result[i] = !valueNullness[i];
        }
        return result;
    }
    
    public static <T> void addAll(final Collection<T> collection, final T[] array) {
        collection.addAll((Collection<? extends T>)Arrays.asList(array));
    }
    
    public static int[] calculateBatchPartitions(final int mappedBatchSize) {
        final SortedSet<Integer> partitionSizes = new TreeSet<Integer>(Integer::compareTo);
        for (int batchSize = Math.min(mappedBatchSize, 256); batchSize > 1; batchSize = calculateNextBatchPartitionLimit(batchSize)) {
            partitionSizes.add(batchSize);
        }
        return toIntArray(partitionSizes);
    }
    
    private static int calculateNextBatchPartitionLimit(final int batchSize) {
        if (batchSize <= 10) {
            return batchSize - 1;
        }
        if (batchSize / 2 < 10) {
            return 10;
        }
        return batchSize / 2;
    }
    
    public static int[] getBatchSizes(final int maxBatchSize) {
        int batchSize;
        int n;
        for (batchSize = maxBatchSize, n = 1; batchSize > 1; batchSize = getNextBatchSize(batchSize), ++n) {}
        final int[] result = new int[n];
        batchSize = maxBatchSize;
        for (int i = 0; i < n; ++i) {
            result[i] = batchSize;
            batchSize = getNextBatchSize(batchSize);
        }
        return result;
    }
    
    private static int getNextBatchSize(final int batchSize) {
        if (batchSize <= 10) {
            return batchSize - 1;
        }
        if (batchSize / 2 < 10) {
            return 10;
        }
        return batchSize / 2;
    }
    
    public static int hash(final Object[] array) {
        int seed = 23;
        for (final Object anArray : array) {
            seed = hash(seed, (anArray == null) ? 0 : anArray.hashCode());
        }
        return seed;
    }
    
    public static int hash(final char[] array) {
        int seed = 23;
        for (final char anArray : array) {
            seed = hash(seed, anArray);
        }
        return seed;
    }
    
    public static int hash(final byte[] bytes) {
        int seed = 23;
        for (final byte aByte : bytes) {
            seed = hash(seed, aByte);
        }
        return seed;
    }
    
    private static int hash(final int seed, final int i) {
        return 37 * seed + i;
    }
    
    public static Serializable[] extractNonNull(final Serializable[] array) {
        final int nonNullCount = countNonNull(array);
        final Serializable[] result = new Serializable[nonNullCount];
        int i = 0;
        for (final Serializable element : array) {
            if (element != null) {
                result[i++] = element;
            }
        }
        if (i != nonNullCount) {
            throw new HibernateException("Number of non-null elements varied between iterations");
        }
        return result;
    }
    
    public static int countNonNull(final Serializable[] array) {
        int i = 0;
        for (final Serializable element : array) {
            if (element != null) {
                ++i;
            }
        }
        return i;
    }
    
    public static int countNonNull(final Object[] array) {
        int i = 0;
        for (final Object element : array) {
            if (element != null) {
                ++i;
            }
        }
        return i;
    }
    
    public static String[] reverse(final String[] source) {
        final int length = source.length;
        final String[] destination = new String[length];
        for (int i = 0; i < length; ++i) {
            final int x = length - i - 1;
            destination[x] = source[i];
        }
        return destination;
    }
    
    public static int[] trim(final int[] from, final int length) {
        final int[] trimmed = new int[length];
        System.arraycopy(from, 0, trimmed, 0, length);
        return trimmed;
    }
    
    public static Object[] toObjectArray(final Object array) {
        if (array instanceof Object[]) {
            return (Object[])array;
        }
        final int arrayLength = Array.getLength(array);
        final Object[] outputArray = new Object[arrayLength];
        for (int i = 0; i < arrayLength; ++i) {
            outputArray[i] = Array.get(array, i);
        }
        return outputArray;
    }
    
    public static <T> List<T> toExpandableList(final T[] values) {
        if (values == null) {
            return new ArrayList<T>();
        }
        return Arrays.asList(values);
    }
    
    public static boolean isEmpty(final Object[] array) {
        return array == null || array.length == 0;
    }
    
    public static <T> void forEach(final T[] array, final Consumer<T> consumer) {
        if (array == null) {
            return;
        }
        for (int i = 0; i < array.length; ++i) {
            consumer.accept(array[i]);
        }
    }
    
    public static <T> T[] newInstance(final Class<T> elementType, final int length) {
        return (T[])Array.newInstance(elementType, length);
    }
    
    static {
        TRUE = new boolean[] { true };
        FALSE = new boolean[] { false };
        EMPTY_STRING_ARRAY = new String[0];
        EMPTY_INT_ARRAY = new int[0];
        EMPTY_BOOLEAN_ARRAY = new boolean[0];
        EMPTY_CLASS_ARRAY = new Class[0];
        EMPTY_OBJECT_ARRAY = new Object[0];
        EMPTY_TYPE_ARRAY = new Type[0];
        EMPTY_BYTE_ARRAY = new byte[0];
    }
}
