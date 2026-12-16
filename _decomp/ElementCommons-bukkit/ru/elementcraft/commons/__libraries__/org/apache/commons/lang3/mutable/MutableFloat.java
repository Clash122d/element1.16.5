// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.mutable;

public class MutableFloat extends Number implements Comparable<MutableFloat>, Mutable<Number>
{
    private static final long serialVersionUID = 5787169186L;
    private float value;
    
    public MutableFloat() {
    }
    
    public MutableFloat(final float value) {
        this.value = value;
    }
    
    public MutableFloat(final Number value) {
        this.value = value.floatValue();
    }
    
    public MutableFloat(final String value) {
        this.value = Float.parseFloat(value);
    }
    
    public void add(final float operand) {
        this.value += operand;
    }
    
    public void add(final Number operand) {
        this.value += operand.floatValue();
    }
    
    public float addAndGet(final float operand) {
        return this.value += operand;
    }
    
    public float addAndGet(final Number operand) {
        return this.value += operand.floatValue();
    }
    
    @Override
    public int compareTo(final MutableFloat other) {
        return Float.compare(this.value, other.value);
    }
    
    public void decrement() {
        --this.value;
    }
    
    public float decrementAndGet() {
        return --this.value;
    }
    
    @Override
    public double doubleValue() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof MutableFloat && Float.floatToIntBits(((MutableFloat)obj).value) == Float.floatToIntBits(this.value);
    }
    
    @Override
    public float floatValue() {
        return this.value;
    }
    
    public float getAndAdd(final float operand) {
        final float last = this.value;
        this.value += operand;
        return last;
    }
    
    public float getAndAdd(final Number operand) {
        final float last = this.value;
        this.value += operand.floatValue();
        return last;
    }
    
    public float getAndDecrement() {
        final float last = this.value;
        --this.value;
        return last;
    }
    
    public float getAndIncrement() {
        final float last = this.value;
        ++this.value;
        return last;
    }
    
    @Override
    public Float getValue() {
        return this.value;
    }
    
    @Override
    public int hashCode() {
        return Float.floatToIntBits(this.value);
    }
    
    public void increment() {
        ++this.value;
    }
    
    public float incrementAndGet() {
        return ++this.value;
    }
    
    @Override
    public int intValue() {
        return (int)this.value;
    }
    
    public boolean isInfinite() {
        return Float.isInfinite(this.value);
    }
    
    public boolean isNaN() {
        return Float.isNaN(this.value);
    }
    
    @Override
    public long longValue() {
        return (long)this.value;
    }
    
    public void setValue(final float value) {
        this.value = value;
    }
    
    @Override
    public void setValue(final Number value) {
        this.value = value.floatValue();
    }
    
    public void subtract(final float operand) {
        this.value -= operand;
    }
    
    public void subtract(final Number operand) {
        this.value -= operand.floatValue();
    }
    
    public Float toFloat() {
        return this.floatValue();
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
