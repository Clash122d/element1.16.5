// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import org.by1337.blib.nbt.NBT;
import java.util.Objects;
import org.by1337.blib.nbt.NbtType;
import org.by1337.blib.nbt.NumericNBT;

public class LongNBT extends NumericNBT
{
    private final long value;
    
    private LongNBT(final long value) {
        super(value);
        this.value = value;
    }
    
    @Override
    public NbtType getType() {
        return NbtType.LONG;
    }
    
    public static LongNBT valueOf(final long l) {
        return (l >= -128L && l <= 1024L) ? Cache.cache[(int)l + 128] : new LongNBT(l);
    }
    
    public long getValue() {
        return this.value;
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public LongNBT copy() {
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
        final LongNBT longNBT = (LongNBT)o;
        return this.value == longNBT.value;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
    
    static class Cache
    {
        private static final int HIGH = 1024;
        private static final int LOW = -128;
        static final LongNBT[] cache;
        
        private Cache() {
        }
        
        static {
            cache = new LongNBT[1153];
            for (int i = 0; i < Cache.cache.length; ++i) {
                Cache.cache[i] = new LongNBT(-128 + i);
            }
        }
    }
}
