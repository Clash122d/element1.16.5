// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.function.DoubleUnaryOperator;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.function.DoubleBinaryOperator;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.com.google.j2objc.annotations.ReflectionSupport;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;

@ElementTypesAreNonnullByDefault
@GwtIncompatible
@J2ktIncompatible
@ReflectionSupport(ReflectionSupport.Level.FULL)
public class AtomicDouble extends Number implements Serializable
{
    private static final long serialVersionUID = 0L;
    private transient volatile long value;
    private static final AtomicLongFieldUpdater<AtomicDouble> updater;
    
    public AtomicDouble(final double initialValue) {
        this.value = Double.doubleToRawLongBits(initialValue);
    }
    
    public AtomicDouble() {
    }
    
    public final double get() {
        return Double.longBitsToDouble(this.value);
    }
    
    public final void set(final double newValue) {
        final long next = Double.doubleToRawLongBits(newValue);
        this.value = next;
    }
    
    public final void lazySet(final double newValue) {
        final long next = Double.doubleToRawLongBits(newValue);
        AtomicDouble.updater.lazySet(this, next);
    }
    
    public final double getAndSet(final double newValue) {
        final long next = Double.doubleToRawLongBits(newValue);
        return Double.longBitsToDouble(AtomicDouble.updater.getAndSet(this, next));
    }
    
    public final boolean compareAndSet(final double expect, final double update) {
        return AtomicDouble.updater.compareAndSet(this, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }
    
    public final boolean weakCompareAndSet(final double expect, final double update) {
        return AtomicDouble.updater.weakCompareAndSet(this, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }
    
    @CanIgnoreReturnValue
    public final double getAndAdd(final double delta) {
        return this.getAndAccumulate(delta, Double::sum);
    }
    
    @CanIgnoreReturnValue
    public final double addAndGet(final double delta) {
        return this.accumulateAndGet(delta, Double::sum);
    }
    
    @CanIgnoreReturnValue
    public final double getAndAccumulate(final double x, final DoubleBinaryOperator accumulatorFunction) {
        Preconditions.checkNotNull(accumulatorFunction);
        return this.getAndUpdate(oldValue -> accumulatorFunction.applyAsDouble(oldValue, x));
    }
    
    @CanIgnoreReturnValue
    public final double accumulateAndGet(final double x, final DoubleBinaryOperator accumulatorFunction) {
        Preconditions.checkNotNull(accumulatorFunction);
        return this.updateAndGet(oldValue -> accumulatorFunction.applyAsDouble(oldValue, x));
    }
    
    @CanIgnoreReturnValue
    public final double getAndUpdate(final DoubleUnaryOperator updateFunction) {
        long current;
        double currentVal;
        long next;
        do {
            current = this.value;
            currentVal = Double.longBitsToDouble(current);
            final double nextVal = updateFunction.applyAsDouble(currentVal);
            next = Double.doubleToRawLongBits(nextVal);
        } while (!AtomicDouble.updater.compareAndSet(this, current, next));
        return currentVal;
    }
    
    @CanIgnoreReturnValue
    public final double updateAndGet(final DoubleUnaryOperator updateFunction) {
        long current;
        double nextVal;
        long next;
        do {
            current = this.value;
            final double currentVal = Double.longBitsToDouble(current);
            nextVal = updateFunction.applyAsDouble(currentVal);
            next = Double.doubleToRawLongBits(nextVal);
        } while (!AtomicDouble.updater.compareAndSet(this, current, next));
        return nextVal;
    }
    
    @Override
    public String toString() {
        return Double.toString(this.get());
    }
    
    @Override
    public int intValue() {
        return (int)this.get();
    }
    
    @Override
    public long longValue() {
        return (long)this.get();
    }
    
    @Override
    public float floatValue() {
        return (float)this.get();
    }
    
    @Override
    public double doubleValue() {
        return this.get();
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        s.writeDouble(this.get());
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.set(s.readDouble());
    }
    
    static {
        updater = AtomicLongFieldUpdater.newUpdater(AtomicDouble.class, "value");
    }
}
