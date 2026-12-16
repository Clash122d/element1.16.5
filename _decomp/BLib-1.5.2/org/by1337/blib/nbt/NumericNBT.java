// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

public abstract class NumericNBT extends NBT
{
    private final Number value;
    
    public NumericNBT(final Number value) {
        this.value = value;
    }
    
    public int intValue() {
        return this.value.intValue();
    }
    
    public double doubleValue() {
        return this.value.doubleValue();
    }
    
    public byte byteValue() {
        return this.value.byteValue();
    }
    
    public long longValue() {
        return this.value.longValue();
    }
    
    public float floatValue() {
        return this.value.floatValue();
    }
    
    public short shortValue() {
        return this.value.shortValue();
    }
    
    public Number getAsNumber() {
        return this.value;
    }
}
