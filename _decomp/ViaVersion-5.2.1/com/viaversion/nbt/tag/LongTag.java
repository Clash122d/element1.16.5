// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.io.DataOutput;
import java.io.IOException;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;

public final class LongTag implements NumberTag
{
    public static final int ID = 4;
    public static final LongTag ZERO;
    private final long value;
    
    public LongTag(final long value) {
        this.value = value;
    }
    
    public static LongTag read(final DataInput in, final TagLimiter tagLimiter) throws IOException {
        tagLimiter.countLong();
        return new LongTag(in.readLong());
    }
    
    @Deprecated
    @Override
    public Long getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return Long.toString(this.value);
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        out.writeLong(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LongTag longTag = (LongTag)o;
        return this.value == longTag.value;
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(this.value);
    }
    
    @Override
    public byte asByte() {
        return (byte)this.value;
    }
    
    @Override
    public short asShort() {
        return (short)this.value;
    }
    
    @Override
    public int asInt() {
        return (int)this.value;
    }
    
    @Override
    public long asLong() {
        return this.value;
    }
    
    @Override
    public float asFloat() {
        return (float)this.value;
    }
    
    @Override
    public double asDouble() {
        return (double)this.value;
    }
    
    @Override
    public int getTagId() {
        return 4;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
    
    static {
        ZERO = new LongTag(0L);
    }
}
