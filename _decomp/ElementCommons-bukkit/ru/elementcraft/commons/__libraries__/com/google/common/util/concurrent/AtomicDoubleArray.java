// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.com.google.common.primitives.ImmutableLongArray;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.function.DoubleUnaryOperator;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.function.DoubleBinaryOperator;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.atomic.AtomicLongArray;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;

@ElementTypesAreNonnullByDefault
@GwtIncompatible
@J2ktIncompatible
public class AtomicDoubleArray implements Serializable
{
    private static final long serialVersionUID = 0L;
    private transient AtomicLongArray longs;
    
    public AtomicDoubleArray(final int length) {
        this.longs = new AtomicLongArray(length);
    }
    
    public AtomicDoubleArray(final double[] array) {
        final int len = array.length;
        final long[] longArray = new long[len];
        for (int i = 0; i < len; ++i) {
            longArray[i] = Double.doubleToRawLongBits(array[i]);
        }
        this.longs = new AtomicLongArray(longArray);
    }
    
    public final int length() {
        return this.longs.length();
    }
    
    public final double get(final int i) {
        return Double.longBitsToDouble(this.longs.get(i));
    }
    
    public final void set(final int i, final double newValue) {
        final long next = Double.doubleToRawLongBits(newValue);
        this.longs.set(i, next);
    }
    
    public final void lazySet(final int i, final double newValue) {
        final long next = Double.doubleToRawLongBits(newValue);
        this.longs.lazySet(i, next);
    }
    
    public final double getAndSet(final int i, final double newValue) {
        final long next = Double.doubleToRawLongBits(newValue);
        return Double.longBitsToDouble(this.longs.getAndSet(i, next));
    }
    
    public final boolean compareAndSet(final int i, final double expect, final double update) {
        return this.longs.compareAndSet(i, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }
    
    public final boolean weakCompareAndSet(final int i, final double expect, final double update) {
        return this.longs.weakCompareAndSet(i, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }
    
    @CanIgnoreReturnValue
    public final double getAndAdd(final int i, final double delta) {
        return this.getAndAccumulate(i, delta, Double::sum);
    }
    
    @CanIgnoreReturnValue
    public double addAndGet(final int i, final double delta) {
        return this.accumulateAndGet(i, delta, Double::sum);
    }
    
    @CanIgnoreReturnValue
    public final double getAndAccumulate(final int i, final double x, final DoubleBinaryOperator accumulatorFunction) {
        Preconditions.checkNotNull(accumulatorFunction);
        return this.getAndUpdate(i, oldValue -> accumulatorFunction.applyAsDouble(oldValue, x));
    }
    
    @CanIgnoreReturnValue
    public final double accumulateAndGet(final int i, final double x, final DoubleBinaryOperator accumulatorFunction) {
        Preconditions.checkNotNull(accumulatorFunction);
        return this.updateAndGet(i, oldValue -> accumulatorFunction.applyAsDouble(oldValue, x));
    }
    
    @CanIgnoreReturnValue
    public final double getAndUpdate(final int i, final DoubleUnaryOperator updaterFunction) {
        long current;
        double currentVal;
        long next;
        do {
            current = this.longs.get(i);
            currentVal = Double.longBitsToDouble(current);
            final double nextVal = updaterFunction.applyAsDouble(currentVal);
            next = Double.doubleToRawLongBits(nextVal);
        } while (!this.longs.compareAndSet(i, current, next));
        return currentVal;
    }
    
    @CanIgnoreReturnValue
    public final double updateAndGet(final int i, final DoubleUnaryOperator updaterFunction) {
        long current;
        double nextVal;
        long next;
        do {
            current = this.longs.get(i);
            final double currentVal = Double.longBitsToDouble(current);
            nextVal = updaterFunction.applyAsDouble(currentVal);
            next = Double.doubleToRawLongBits(nextVal);
        } while (!this.longs.compareAndSet(i, current, next));
        return nextVal;
    }
    
    @Override
    public String toString() {
        final int iMax = this.length() - 1;
        if (iMax == -1) {
            return "[]";
        }
        final StringBuilder b = new StringBuilder(19 * (iMax + 1));
        b.append('[');
        int i = 0;
        while (true) {
            b.append(Double.longBitsToDouble(this.longs.get(i)));
            if (i == iMax) {
                break;
            }
            b.append(',').append(' ');
            ++i;
        }
        return b.append(']').toString();
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        final int length = this.length();
        s.writeInt(length);
        for (int i = 0; i < length; ++i) {
            s.writeDouble(this.get(i));
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        final int length = s.readInt();
        final ImmutableLongArray.Builder builder = ImmutableLongArray.builder();
        for (int i = 0; i < length; ++i) {
            builder.add(Double.doubleToRawLongBits(s.readDouble()));
        }
        this.longs = new AtomicLongArray(builder.build().toArray());
    }
}
