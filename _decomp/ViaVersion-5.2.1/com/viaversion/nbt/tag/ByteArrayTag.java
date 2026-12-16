// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.io.DataOutput;
import java.util.Arrays;
import java.io.IOException;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;

public final class ByteArrayTag implements NumberArrayTag
{
    public static final int ID = 7;
    private static final byte[] EMPTY_ARRAY;
    private byte[] value;
    
    public ByteArrayTag() {
        this(ByteArrayTag.EMPTY_ARRAY);
    }
    
    public ByteArrayTag(final byte[] value) {
        if (value == null) {
            throw new NullPointerException("value cannot be null");
        }
        this.value = value;
    }
    
    public static ByteArrayTag read(final DataInput in, final TagLimiter tagLimiter) throws IOException {
        tagLimiter.countInt();
        final int length = in.readInt();
        tagLimiter.countBytes(length);
        final byte[] value = new byte[length];
        in.readFully(value);
        return new ByteArrayTag(value);
    }
    
    @Override
    public byte[] getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return Arrays.toString(this.value);
    }
    
    public void setValue(final byte[] value) {
        if (value == null) {
            return;
        }
        this.value = value;
    }
    
    public byte get(final int index) {
        return this.value[index];
    }
    
    public void set(final int index, final byte value) {
        this.value[index] = value;
    }
    
    @Override
    public int length() {
        return this.value.length;
    }
    
    @Override
    public ListTag<ByteTag> toListTag() {
        final ListTag<ByteTag> list = new ListTag<ByteTag>(ByteTag.class);
        for (final byte b : this.value) {
            list.add(new ByteTag(b));
        }
        return list;
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        out.writeInt(this.value.length);
        out.write(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ByteArrayTag that = (ByteArrayTag)o;
        return Arrays.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.value);
    }
    
    @Override
    public ByteArrayTag copy() {
        return new ByteArrayTag(this.value.clone());
    }
    
    @Override
    public int getTagId() {
        return 7;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
    
    static {
        EMPTY_ARRAY = new byte[0];
    }
}
