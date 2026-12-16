// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import org.by1337.blib.nbt.NBT;
import org.by1337.blib.nbt.NbtType;
import org.by1337.blib.nbt.NumericNBT;

public class ShortNBT extends NumericNBT
{
    private final short value;
    
    private ShortNBT(final short value) {
        super(value);
        this.value = value;
    }
    
    @Override
    public NbtType getType() {
        return NbtType.SHORT;
    }
    
    public static ShortNBT valueOf(final short i) {
        return (i >= -128 && i <= 1024) ? Cache.cache[i + 128] : new ShortNBT(i);
    }
    
    public short getValue() {
        return this.value;
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public ShortNBT copy() {
        return this;
    }
    
    static class Cache
    {
        private static final int HIGH = 1024;
        private static final int LOW = -128;
        static final ShortNBT[] cache;
        
        private Cache() {
        }
        
        static {
            cache = new ShortNBT[1153];
            for (int i = 0; i < Cache.cache.length; ++i) {
                Cache.cache[i] = new ShortNBT((short)(-128 + i));
            }
        }
    }
}
