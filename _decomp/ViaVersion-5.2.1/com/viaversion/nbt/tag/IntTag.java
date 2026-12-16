// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.io.DataOutput;
import java.io.IOException;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;

public final class IntTag implements NumberTag
{
    public static final int ID = 3;
    private final int value;
    
    public IntTag() {
        this(0);
    }
    
    public IntTag(final int value) {
        this.value = value;
    }
    
    public static IntTag read(final DataInput in, final TagLimiter tagLimiter) throws IOException {
        tagLimiter.countInt();
        return new IntTag(in.readInt());
    }
    
    @Deprecated
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return Integer.toString(this.value);
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        out.writeInt(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IntTag intTag = (IntTag)o;
        return this.value == intTag.value;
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
        return (short)this.value;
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
        return (float)this.value;
    }
    
    @Override
    public double asDouble() {
        return this.value;
    }
    
    @Override
    public int getTagId() {
        return 3;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
}
