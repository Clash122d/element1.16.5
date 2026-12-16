// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.io.DataOutput;
import java.io.IOException;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;

public final class StringTag implements Tag
{
    public static final int ID = 8;
    private String value;
    
    public StringTag() {
        this("");
    }
    
    public StringTag(final String value) {
        if (value == null) {
            throw new NullPointerException("value cannot be null");
        }
        this.value = value;
    }
    
    public static StringTag read(final DataInput in, final TagLimiter tagLimiter) throws IOException {
        final String value = in.readUTF();
        tagLimiter.countBytes(2 * value.length());
        return new StringTag(value);
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return this.value;
    }
    
    public void setValue(final String value) {
        if (value == null) {
            throw new NullPointerException("value cannot be null");
        }
        this.value = value;
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        out.writeUTF(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StringTag stringTag = (StringTag)o;
        return this.value.equals(stringTag.value);
    }
    
    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
    
    @Override
    public StringTag copy() {
        return new StringTag(this.value);
    }
    
    @Override
    public int getTagId() {
        return 8;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
}
