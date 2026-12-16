// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.formatter.qual;

import java.util.Date;
import java.util.Calendar;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.checkerframework.dataflow.qual.Pure;
import java.util.StringJoiner;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

public enum ConversionCategory
{
    GENERAL("bBhHsS", (Class<?>[])null), 
    CHAR("cC", (Class<?>[])new Class[] { Character.class, Byte.class, Short.class, Integer.class }), 
    INT("doxX", (Class<?>[])new Class[] { Byte.class, Short.class, Integer.class, Long.class, BigInteger.class }), 
    FLOAT("eEfgGaA", (Class<?>[])new Class[] { Float.class, Double.class, BigDecimal.class }), 
    TIME("tT", (Class<?>[])new Class[] { Long.class, Calendar.class, Date.class }), 
    CHAR_AND_INT((String)null, (Class<?>[])new Class[] { Byte.class, Short.class, Integer.class }), 
    INT_AND_TIME((String)null, (Class<?>[])new Class[] { Long.class }), 
    NULL((String)null, (Class<?>[])new Class[0]), 
    UNUSED((String)null, (Class<?>[])null);
    
    public final Class<?>[] types;
    public final String chars;
    private static final ConversionCategory[] conversionCategoriesWithChar;
    private static final ConversionCategory[] conversionCategoriesForIntersect;
    private static final ConversionCategory[] conversionCategoriesForUnion;
    
    private ConversionCategory(final String chars, final Class<?>[] types) {
        this.chars = chars;
        if (types == null) {
            this.types = types;
        }
        else {
            final List<Class<?>> typesWithPrimitives = new ArrayList<Class<?>>(types.length);
            for (final Class<?> type : types) {
                typesWithPrimitives.add(type);
                final Class<?> unwrapped = unwrapPrimitive(type);
                if (unwrapped != null) {
                    typesWithPrimitives.add(unwrapped);
                }
            }
            this.types = typesWithPrimitives.toArray(new Class[typesWithPrimitives.size()]);
        }
    }
    
    private static Class<?> unwrapPrimitive(final Class<?> c) {
        if (c == Byte.class) {
            return Byte.TYPE;
        }
        if (c == Character.class) {
            return Character.TYPE;
        }
        if (c == Short.class) {
            return Short.TYPE;
        }
        if (c == Integer.class) {
            return Integer.TYPE;
        }
        if (c == Long.class) {
            return Long.TYPE;
        }
        if (c == Float.class) {
            return Float.TYPE;
        }
        if (c == Double.class) {
            return Double.TYPE;
        }
        if (c == Boolean.class) {
            return Boolean.TYPE;
        }
        return null;
    }
    
    public static ConversionCategory fromConversionChar(final char c) {
        for (final ConversionCategory v : ConversionCategory.conversionCategoriesWithChar) {
            if (v.chars.contains(String.valueOf(c))) {
                return v;
            }
        }
        throw new IllegalArgumentException("Bad conversion character " + c);
    }
    
    private static <E> Set<E> arrayToSet(final E[] a) {
        return new HashSet<E>((Collection<? extends E>)Arrays.asList(a));
    }
    
    public static boolean isSubsetOf(final ConversionCategory a, final ConversionCategory b) {
        return intersect(a, b) == a;
    }
    
    public static ConversionCategory intersect(final ConversionCategory a, final ConversionCategory b) {
        if (a == ConversionCategory.UNUSED) {
            return b;
        }
        if (b == ConversionCategory.UNUSED) {
            return a;
        }
        if (a == ConversionCategory.GENERAL) {
            return b;
        }
        if (b == ConversionCategory.GENERAL) {
            return a;
        }
        final Set<Class<?>> as = arrayToSet(a.types);
        final Set<Class<?>> bs = arrayToSet(b.types);
        as.retainAll(bs);
        for (final ConversionCategory v : ConversionCategory.conversionCategoriesForIntersect) {
            final Set<Class<?>> vs = arrayToSet(v.types);
            if (vs.equals(as)) {
                return v;
            }
        }
        throw new RuntimeException();
    }
    
    public static ConversionCategory union(final ConversionCategory a, final ConversionCategory b) {
        if (a == ConversionCategory.UNUSED || b == ConversionCategory.UNUSED) {
            return ConversionCategory.UNUSED;
        }
        if (a == ConversionCategory.GENERAL || b == ConversionCategory.GENERAL) {
            return ConversionCategory.GENERAL;
        }
        if ((a == ConversionCategory.CHAR_AND_INT && b == ConversionCategory.INT_AND_TIME) || (a == ConversionCategory.INT_AND_TIME && b == ConversionCategory.CHAR_AND_INT)) {
            return ConversionCategory.INT;
        }
        final Set<Class<?>> as = arrayToSet(a.types);
        final Set<Class<?>> bs = arrayToSet(b.types);
        as.addAll(bs);
        for (final ConversionCategory v : ConversionCategory.conversionCategoriesForUnion) {
            final Set<Class<?>> vs = arrayToSet(v.types);
            if (vs.equals(as)) {
                return v;
            }
        }
        return ConversionCategory.GENERAL;
    }
    
    public boolean isAssignableFrom(final Class<?> argType) {
        if (this.types == null) {
            return true;
        }
        if (argType == Void.TYPE) {
            return true;
        }
        for (final Class<?> c : this.types) {
            if (c.isAssignableFrom(argType)) {
                return true;
            }
        }
        return false;
    }
    
    @Pure
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.name());
        sb.append(" conversion category");
        if (this.types == null || this.types.length == 0) {
            return sb.toString();
        }
        final StringJoiner sj = new StringJoiner(", ", "(one of: ", ")");
        for (final Class<?> cls : this.types) {
            sj.add(cls.getSimpleName());
        }
        sb.append(" ");
        sb.append(sj);
        return sb.toString();
    }
    
    static {
        conversionCategoriesWithChar = new ConversionCategory[] { ConversionCategory.GENERAL, ConversionCategory.CHAR, ConversionCategory.INT, ConversionCategory.FLOAT, ConversionCategory.TIME };
        conversionCategoriesForIntersect = new ConversionCategory[] { ConversionCategory.CHAR, ConversionCategory.INT, ConversionCategory.FLOAT, ConversionCategory.TIME, ConversionCategory.CHAR_AND_INT, ConversionCategory.INT_AND_TIME, ConversionCategory.NULL };
        conversionCategoriesForUnion = new ConversionCategory[] { ConversionCategory.NULL, ConversionCategory.CHAR_AND_INT, ConversionCategory.INT_AND_TIME, ConversionCategory.CHAR, ConversionCategory.INT, ConversionCategory.FLOAT, ConversionCategory.TIME };
    }
}
