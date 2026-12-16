// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.io.DataOutput;
import java.io.IOException;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;

public final class ByteTag implements NumberTag
{
    public static final int ID = 1;
    public static final ByteTag ZERO;
    private final byte value;
    
    public ByteTag(final byte value) {
        this.value = value;
    }
    
    public ByteTag(final boolean value) {
        this.value = (byte)(value ? 1 : 0);
    }
    
    public static ByteTag read(final DataInput in, final TagLimiter tagLimiter) throws IOException {
        tagLimiter.countByte();
        return new ByteTag(in.readByte());
    }
    
    @Deprecated
    @Override
    public Byte getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return Byte.toString(this.value);
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        out.writeByte(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ByteTag byteTag = (ByteTag)o;
        return this.value == byteTag.value;
    }
    
    @Override
    public int hashCode() {
        return this.value;
    }
    
    @Override
    public byte asByte() {
        return this.value;
    }
    
    @Override
    public short asShort() {
        return this.value;
    }
    
    @Override
    public int asInt() {
        return this.value;
    }
    
    @Override
    public long asLong() {
        return this.value;
    }
    
    @Override
    public float asFloat() {
        return this.value;
    }
    
    @Override
    public double asDouble() {
        return this.value;
    }
    
    @Override
    public int getTagId() {
        return 1;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
    
    static {
        ZERO = new ByteTag((byte)0);
    }
}
