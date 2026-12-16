// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.mutable;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.math.NumberUtils;

public class MutableLong extends Number implements Comparable<MutableLong>, Mutable<Number>
{
    private static final long serialVersionUID = 62986528375L;
    private long value;
    
    public MutableLong() {
    }
    
    public MutableLong(final long value) {
        this.value = value;
    }
    
    public MutableLong(final Number value) {
        this.value = value.longValue();
    }
    
    public MutableLong(final String value) {
        this.value = Long.parseLong(value);
    }
    
    public void add(final long operand) {
        this.value += operand;
    }
    
    public void add(final Number operand) {
        this.value += operand.longValue();
    }
    
    public long addAndGet(final long operand) {
        return this.value += operand;
    }
    
    public long addAndGet(final Number operand) {
        return this.value += operand.longValue();
    }
    
    @Override
    public int compareTo(final MutableLong other) {
        return NumberUtils.compare(this.value, other.value);
    }
    
    public void decrement() {
        --this.value;
    }
    
    public long decrementAndGet() {
        return --this.value;
    }
    
    @Override
    public double doubleValue() {
        return (double)this.value;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof MutableLong && this.value == ((MutableLong)obj).longValue();
    }
    
    @Override
    public float floatValue() {
        return (float)this.value;
    }
    
    public long getAndAdd(final long operand) {
        final long last = this.value;
        this.value += operand;
        return last;
    }
    
    public long getAndAdd(final Number operand) {
        final long last = this.value;
        this.value += operand.longValue();
        return last;
    }
    
    public long getAndDecrement() {
        final long last = this.value;
        --this.value;
        return last;
    }
    
    public long getAndIncrement() {
        final long last = this.value;
        ++this.value;
        return last;
    }
    
    @Override
    public Long getValue() {
        return this.value;
    }
    
    @Override
    public int hashCode() {
        return (int)(this.value ^ this.value >>> 32);
    }
    
    public void increment() {
        ++this.value;
    }
    
    public long incrementAndGet() {
        return ++this.value;
    }
    
    @Override
    public int intValue() {
        return (int)this.value;
    }
    
    @Override
    public long longValue() {
        return this.value;
    }
    
    public void setValue(final long value) {
        this.value = value;
    }
    
    @Override
    public void setValue(final Number value) {
        this.value = value.longValue();
    }
    
    public void subtract(final long operand) {
        this.value -= operand;
    }
    
    public void subtract(final Number operand) {
        this.value -= operand.longValue();
    }
    
    public Long toLong() {
        return this.longValue();
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
