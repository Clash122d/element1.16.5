// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import org.by1337.blib.nbt.NBT;
import java.util.Objects;
import org.by1337.blib.nbt.NbtType;
import org.by1337.blib.nbt.NumericNBT;

public class ByteNBT extends NumericNBT
{
    private final byte value;
    
    private ByteNBT(final byte value) {
        super(value);
        this.value = value;
    }
    
    @Override
    public NbtType getType() {
        return NbtType.BYTE;
    }
    
    public byte getValue() {
        return this.value;
    }
    
    public static ByteNBT valueOf(final byte b) {
        return Cache.cache[128 + b];
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public ByteNBT copy() {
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
        final ByteNBT byteNBT = (ByteNBT)o;
        return this.value == byteNBT.value;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
    
    static class Cache
    {
        static final ByteNBT[] cache;
        
        private Cache() {
        }
        
        static {
            cache = new ByteNBT[256];
            for (int i = 0; i < Cache.cache.length; ++i) {
                Cache.cache[i] = new ByteNBT((byte)(i - 128));
            }
        }
    }
}
