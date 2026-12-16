// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ObjectUtils;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ArrayUtils;
import java.util.Arrays;
import java.util.function.Supplier;
import java.util.ArrayList;
import java.util.Objects;
import java.util.List;

public class DiffBuilder<T> implements ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder.Builder<DiffResult<T>>
{
    static final String TO_STRING_FORMAT = "%s differs from %s";
    private final List<Diff<?>> diffs;
    private final boolean equals;
    private final T left;
    private final T right;
    private final ToStringStyle style;
    private final String toStringFormat;
    
    public static <T> Builder<T> builder() {
        return new Builder<T>();
    }
    
    @Deprecated
    public DiffBuilder(final T left, final T right, final ToStringStyle style) {
        this(left, right, style, true);
    }
    
    @Deprecated
    public DiffBuilder(final T left, final T right, final ToStringStyle style, final boolean testObjectsEquals) {
        this(left, right, style, testObjectsEquals, "%s differs from %s");
    }
    
    private DiffBuilder(final T left, final T right, final ToStringStyle style, final boolean testObjectsEquals, final String toStringFormat) {
        this.left = Objects.requireNonNull(left, "left");
        this.right = Objects.requireNonNull(right, "right");
        this.diffs = new ArrayList<Diff<?>>();
        this.toStringFormat = toStringFormat;
        this.style = ((style != null) ? style : ToStringStyle.DEFAULT_STYLE);
        this.equals = (testObjectsEquals && Objects.equals(left, right));
    }
    
    private <F> DiffBuilder<T> add(final String fieldName, final Supplier<F> left, final Supplier<F> right, final Class<F> type) {
        this.diffs.add(new SDiff<Object>(fieldName, (Supplier)left, (Supplier)right, (Class)type));
        return this;
    }
    
    public DiffBuilder<T> append(final String fieldName, final boolean lhs, final boolean rhs) {
        return (this.equals || lhs == rhs) ? this : this.add(fieldName, () -> lhs, () -> rhs, Boolean.class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final boolean[] lhs, final boolean[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> ArrayUtils.toObject(lhs), () -> ArrayUtils.toObject(rhs), Boolean[].class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final byte lhs, final byte rhs) {
        return (this.equals || lhs == rhs) ? this : this.add(fieldName, () -> lhs, () -> rhs, Byte.class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final byte[] lhs, final byte[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> ArrayUtils.toObject(lhs), () -> ArrayUtils.toObject(rhs), Byte[].class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final char lhs, final char rhs) {
        return (this.equals || lhs == rhs) ? this : this.add(fieldName, () -> Character.valueOf(lhs), () -> Character.valueOf(rhs), Character.class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final char[] lhs, final char[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> ArrayUtils.toObject(lhs), () -> ArrayUtils.toObject(rhs), Character[].class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final DiffResult<?> diffResult) {
        Objects.requireNonNull(diffResult, "diffResult");
        if (this.equals) {
            return this;
        }
        diffResult.getDiffs().forEach(diff -> this.append(fieldName + "." + diff.getFieldName(), diff.getLeft(), diff.getRight()));
        return this;
    }
    
    public DiffBuilder<T> append(final String fieldName, final double lhs, final double rhs) {
        return (this.equals || Double.doubleToLongBits(lhs) == Double.doubleToLongBits(rhs)) ? this : this.add(fieldName, () -> lhs, () -> rhs, Double.class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final double[] lhs, final double[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> ArrayUtils.toObject(lhs), () -> ArrayUtils.toObject(rhs), Double[].class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final float lhs, final float rhs) {
        return (this.equals || Float.floatToIntBits(lhs) == Float.floatToIntBits(rhs)) ? this : this.add(fieldName, () -> lhs, () -> rhs, Float.class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final float[] lhs, final float[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> ArrayUtils.toObject(lhs), () -> ArrayUtils.toObject(rhs), Float[].class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final int lhs, final int rhs) {
        return (this.equals || lhs == rhs) ? this : this.add(fieldName, () -> lhs, () -> rhs, Integer.class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final int[] lhs, final int[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> ArrayUtils.toObject(lhs), () -> ArrayUtils.toObject(rhs), Integer[].class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final long lhs, final long rhs) {
        return (this.equals || lhs == rhs) ? this : this.add(fieldName, () -> lhs, () -> rhs, Long.class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final long[] lhs, final long[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> ArrayUtils.toObject(lhs), () -> ArrayUtils.toObject(rhs), Long[].class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final Object lhs, final Object rhs) {
        if (this.equals || lhs == rhs) {
            return this;
        }
        final Object test = (lhs != null) ? lhs : rhs;
        if (!ObjectUtils.isArray(test)) {
            return Objects.equals(lhs, rhs) ? this : this.add(fieldName, () -> lhs, () -> rhs, Object.class);
        }
        if (test instanceof boolean[]) {
            return this.append(fieldName, (boolean[])lhs, (boolean[])rhs);
        }
        if (test instanceof byte[]) {
            return this.append(fieldName, (byte[])lhs, (byte[])rhs);
        }
        if (test instanceof char[]) {
            return this.append(fieldName, (char[])lhs, (char[])rhs);
        }
        if (test instanceof double[]) {
            return this.append(fieldName, (double[])lhs, (double[])rhs);
        }
        if (test instanceof float[]) {
            return this.append(fieldName, (float[])lhs, (float[])rhs);
        }
        if (test instanceof int[]) {
            return this.append(fieldName, (int[])lhs, (int[])rhs);
        }
        if (test instanceof long[]) {
            return this.append(fieldName, (long[])lhs, (long[])rhs);
        }
        if (test instanceof short[]) {
            return this.append(fieldName, (short[])lhs, (short[])rhs);
        }
        return this.append(fieldName, (Object[])lhs, (Object[])rhs);
    }
    
    public DiffBuilder<T> append(final String fieldName, final Object[] lhs, final Object[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> lhs, () -> rhs, Object[].class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final short lhs, final short rhs) {
        return (this.equals || lhs == rhs) ? this : this.add(fieldName, () -> lhs, () -> rhs, Short.class);
    }
    
    public DiffBuilder<T> append(final String fieldName, final short[] lhs, final short[] rhs) {
        return (this.equals || Arrays.equals(lhs, rhs)) ? this : this.add(fieldName, () -> ArrayUtils.toObject(lhs), () -> ArrayUtils.toObject(rhs), Short[].class);
    }
    
    @Override
    public DiffResult<T> build() {
        return new DiffResult<T>(this.left, this.right, this.diffs, this.style, this.toStringFormat);
    }
    
    T getLeft() {
        return this.left;
    }
    
    T getRight() {
        return this.right;
    }
    
    public static final class Builder<T>
    {
        private T left;
        private T right;
        private ToStringStyle style;
        private boolean testObjectsEquals;
        private String toStringFormat;
        
        public Builder() {
            this.testObjectsEquals = true;
            this.toStringFormat = "%s differs from %s";
        }
        
        public DiffBuilder<T> build() {
            return new DiffBuilder<T>(this.left, this.right, this.style, this.testObjectsEquals, this.toStringFormat, null);
        }
        
        public Builder<T> setLeft(final T left) {
            this.left = left;
            return this;
        }
        
        public Builder<T> setRight(final T right) {
            this.right = right;
            return this;
        }
        
        public Builder<T> setStyle(final ToStringStyle style) {
            this.style = ((style != null) ? style : ToStringStyle.DEFAULT_STYLE);
            return this;
        }
        
        public Builder<T> setTestObjectsEquals(final boolean testObjectsEquals) {
            this.testObjectsEquals = testObjectsEquals;
            return this;
        }
        
        public Builder<T> setToStringFormat(final String toStringFormat) {
            this.toStringFormat = ((toStringFormat != null) ? toStringFormat : "%s differs from %s");
            return this;
        }
    }
    
    private static final class SDiff<T> extends Diff<T>
    {
        private static final long serialVersionUID = 1L;
        private final transient Supplier<T> leftSupplier;
        private final transient Supplier<T> rightSupplier;
        
        private SDiff(final String fieldName, final Supplier<T> leftSupplier, final Supplier<T> rightSupplier, final Class<T> type) {
            super(fieldName, type);
            this.leftSupplier = Objects.requireNonNull(leftSupplier);
            this.rightSupplier = Objects.requireNonNull(rightSupplier);
        }
        
        @Override
        public T getLeft() {
            return this.leftSupplier.get();
        }
        
        @Override
        public T getRight() {
            return this.rightSupplier.get();
        }
    }
}
