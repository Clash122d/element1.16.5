// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.io.DataOutput;
import java.io.IOException;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;

public final class ShortTag implements NumberTag
{
    public static final int ID = 2;
    public static final ShortTag ZERO;
    private final short value;
    
    public ShortTag(final short value) {
        this.value = value;
    }
    
    public static ShortTag read(final DataInput in, final TagLimiter tagLimiter) throws IOException {
        tagLimiter.countShort();
        return new ShortTag(in.readShort());
    }
    
    @Deprecated
    @Override
    public Short getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return Short.toString(this.value);
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        out.writeShort(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ShortTag shortTag = (ShortTag)o;
        return this.value == shortTag.value;
    }
    
    @Override
    public int hashCode() {
        return this.value;
    }
    
    @Override
    public byte asByte() {
        return (byte)this.value;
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
        return 2;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
    
    static {
        ZERO = new ShortTag((short)0);
    }
}
