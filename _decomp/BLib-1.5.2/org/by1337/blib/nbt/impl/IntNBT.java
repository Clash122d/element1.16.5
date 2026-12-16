// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import org.by1337.blib.nbt.NBT;
import java.util.Objects;
import org.by1337.blib.nbt.NbtType;
import org.by1337.blib.nbt.NumericNBT;

public class IntNBT extends NumericNBT
{
    private final int value;
    
    private IntNBT(final int value) {
        super(value);
        this.value = value;
    }
    
    @Override
    public NbtType getType() {
        return NbtType.INT;
    }
    
    public int getValue() {
        return this.value;
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public IntNBT copy() {
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IntNBT intNBT = (IntNBT)o;
        return this.value == intNBT.value;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
    
    public static IntNBT valueOf(final int i) {
        return (i >= -128 && i <= 1024) ? Cache.cache[i + 128] : new IntNBT(i);
    }
    
    static class Cache
    {
        private static final int HIGH = 1024;
        private static final int LOW = -128;
        static final IntNBT[] cache;
        
        private Cache() {
        }
        
        static {
            cache = new IntNBT[1153];
            for (int i = 0; i < Cache.cache.length; ++i) {
                Cache.cache[i] = new IntNBT(-128 + i);
            }
        }
    }
}
