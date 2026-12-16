// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import org.by1337.blib.nbt.NBT;
import java.util.Objects;
import org.by1337.blib.nbt.NbtType;
import org.by1337.blib.nbt.NumericNBT;

public class DoubleNBT extends NumericNBT
{
    private final double value;
    
    public DoubleNBT(final double value) {
        super(value);
        this.value = value;
    }
    
    @Override
    public NbtType getType() {
        return NbtType.DOUBLE;
    }
    
    public double getValue() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DoubleNBT doubleNBT = (DoubleNBT)o;
        return Double.compare(this.value, doubleNBT.value) == 0;
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public DoubleNBT copy() {
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
}
