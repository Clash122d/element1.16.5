// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.builder;

import java.util.Comparator;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.apache.commons.lang3.ArrayUtils;
import java.lang.reflect.AccessibleObject;
import java.util.Objects;
import java.util.Collection;

public class CompareToBuilder implements Builder<Integer>
{
    private int comparison;
    
    public CompareToBuilder() {
        this.comparison = 0;
    }
    
    public static int reflectionCompare(final Object o, final Object o2) {
        return reflectionCompare(o, o2, false, null, new String[0]);
    }
    
    public static int reflectionCompare(final Object o, final Object o2, final boolean b) {
        return reflectionCompare(o, o2, b, null, new String[0]);
    }
    
    public static int reflectionCompare(final Object o, final Object o2, final Collection<String> collection) {
        return reflectionCompare(o, o2, ReflectionToStringBuilder.toNoNullStringArray(collection));
    }
    
    public static int reflectionCompare(final Object o, final Object o2, final String... array) {
        return reflectionCompare(o, o2, false, null, array);
    }
    
    public static int reflectionCompare(final Object obj, final Object obj2, final boolean b, final Class<?> clazz, final String... array) {
        if (obj == obj2) {
            return 0;
        }
        Objects.requireNonNull(obj, "lhs");
        Objects.requireNonNull(obj2, "rhs");
        Class<?> clazz2 = obj.getClass();
        if (!clazz2.isInstance(obj2)) {
            throw new ClassCastException();
        }
        final CompareToBuilder compareToBuilder = new CompareToBuilder();
        reflectionAppend(obj, obj2, clazz2, compareToBuilder, b, array);
        while (clazz2.getSuperclass() != null && clazz2 != clazz) {
            clazz2 = clazz2.getSuperclass();
            reflectionAppend(obj, obj2, clazz2, compareToBuilder, b, array);
        }
        return compareToBuilder.toComparison();
    }
    
    private static void reflectionAppend(final Object obj, final Object obj2, final Class<?> clazz, final CompareToBuilder compareToBuilder, final boolean b, final String[] array) {
        final Field[] declaredFields = clazz.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (int n = 0; n < declaredFields.length && compareToBuilder.comparison == 0; ++n) {
            final Field field = declaredFields[n];
            if (!ArrayUtils.contains(array, field.getName()) && !field.getName().contains("$") && (b || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers())) {
                try {
                    compareToBuilder.append(field.get(obj), field.get(obj2));
                }
                catch (final IllegalAccessException ex) {
                    throw new InternalError("Unexpected IllegalAccessException");
                }
            }
        }
    }
    
    public CompareToBuilder appendSuper(final int comparison) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = comparison;
        return this;
    }
    
    public CompareToBuilder append(final Object o, final Object o2) {
        return this.append(o, o2, null);
    }
    
    public CompareToBuilder append(final Object o, final Object o2, final Comparator<?> comparator) {
        if (this.comparison != 0) {
            return this;
        }
        if (o == o2) {
            return this;
        }
        if (o == null) {
            this.comparison = -1;
            return this;
        }
        if (o2 == null) {
            this.comparison = 1;
            return this;
        }
        if (o.getClass().isArray()) {
            this.appendArray(o, o2, comparator);
        }
        else if (comparator == null) {
            this.comparison = ((Comparable)o).compareTo(o2);
        }
        else {
            this.comparison = comparator.compare(o, o2);
        }
        return this;
    }
    
    private void appendArray(final Object o, final Object o2, final Comparator<?> comparator) {
        if (o instanceof long[]) {
            this.append((long[])o, (long[])o2);
        }
        else if (o instanceof int[]) {
            this.append((int[])o, (int[])o2);
        }
        else if (o instanceof short[]) {
            this.append((short[])o, (short[])o2);
        }
        else if (o instanceof char[]) {
            this.append((char[])o, (char[])o2);
        }
        else if (o instanceof byte[]) {
            this.append((byte[])o, (byte[])o2);
        }
        else if (o instanceof double[]) {
            this.append((double[])o, (double[])o2);
        }
        else if (o instanceof float[]) {
            this.append((float[])o, (float[])o2);
        }
        else if (o instanceof boolean[]) {
            this.append((boolean[])o, (boolean[])o2);
        }
        else {
            this.append((Object[])o, (Object[])o2, comparator);
        }
    }
    
    public CompareToBuilder append(final long x, final long y) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = Long.compare(x, y);
        return this;
    }
    
    public CompareToBuilder append(final int x, final int y) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = Integer.compare(x, y);
        return this;
    }
    
    public CompareToBuilder append(final short x, final short y) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = Short.compare(x, y);
        return this;
    }
    
    public CompareToBuilder append(final char x, final char y) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = Character.compare(x, y);
        return this;
    }
    
    public CompareToBuilder append(final byte x, final byte y) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = Byte.compare(x, y);
        return this;
    }
    
    public CompareToBuilder append(final double d1, final double d2) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = Double.compare(d1, d2);
        return this;
    }
    
    public CompareToBuilder append(final float f1, final float f2) {
        if (this.comparison != 0) {
            return this;
        }
        this.comparison = Float.compare(f1, f2);
        return this;
    }
    
    public CompareToBuilder append(final boolean b, final boolean b2) {
        if (this.comparison != 0) {
            return this;
        }
        if (b == b2) {
            return this;
        }
        if (b) {
            this.comparison = 1;
        }
        else {
            this.comparison = -1;
        }
        return this;
    }
    
    public CompareToBuilder append(final Object[] array, final Object[] array2) {
        return this.append(array, array2, null);
    }
    
    public CompareToBuilder append(final Object[] array, final Object[] array2, final Comparator<?> comparator) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n], comparator);
        }
        return this;
    }
    
    public CompareToBuilder append(final long[] array, final long[] array2) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n]);
        }
        return this;
    }
    
    public CompareToBuilder append(final int[] array, final int[] array2) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n]);
        }
        return this;
    }
    
    public CompareToBuilder append(final short[] array, final short[] array2) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n]);
        }
        return this;
    }
    
    public CompareToBuilder append(final char[] array, final char[] array2) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n]);
        }
        return this;
    }
    
    public CompareToBuilder append(final byte[] array, final byte[] array2) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n]);
        }
        return this;
    }
    
    public CompareToBuilder append(final double[] array, final double[] array2) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n]);
        }
        return this;
    }
    
    public CompareToBuilder append(final float[] array, final float[] array2) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n]);
        }
        return this;
    }
    
    public CompareToBuilder append(final boolean[] array, final boolean[] array2) {
        if (this.comparison != 0) {
            return this;
        }
        if (array == array2) {
            return this;
        }
        if (array == null) {
            this.comparison = -1;
            return this;
        }
        if (array2 == null) {
            this.comparison = 1;
            return this;
        }
        if (array.length != array2.length) {
            this.comparison = ((array.length < array2.length) ? -1 : 1);
            return this;
        }
        for (int n = 0; n < array.length && this.comparison == 0; ++n) {
            this.append(array[n], array2[n]);
        }
        return this;
    }
    
    public int toComparison() {
        return this.comparison;
    }
    
    @Override
    public Integer build() {
        return this.toComparison();
    }
}
