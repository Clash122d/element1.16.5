// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.io.DataOutput;
import java.io.IOException;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;

public final class FloatTag implements NumberTag
{
    public static final int ID = 5;
    public static final FloatTag ZERO;
    private final float value;
    
    public FloatTag(final float value) {
        this.value = value;
    }
    
    public static FloatTag read(final DataInput in, final TagLimiter tagLimiter) throws IOException {
        tagLimiter.countFloat();
        return new FloatTag(in.readFloat());
    }
    
    @Deprecated
    @Override
    public Float getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return Float.toString(this.value);
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        out.writeFloat(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FloatTag floatTag = (FloatTag)o;
        return this.value == floatTag.value;
    }
    
    @Override
    public int hashCode() {
        return Float.hashCode(this.value);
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
        return (long)this.value;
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
        return 5;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
    
    static {
        ZERO = new FloatTag(0.0f);
    }
}
