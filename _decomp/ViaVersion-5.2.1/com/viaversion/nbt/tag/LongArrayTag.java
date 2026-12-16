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

public final class LongArrayTag implements NumberArrayTag
{
    public static final int ID = 12;
    private static final long[] EMPTY_ARRAY;
    private long[] value;
    
    public LongArrayTag() {
        this(LongArrayTag.EMPTY_ARRAY);
    }
    
    public LongArrayTag(final long[] value) {
        if (value == null) {
            throw new NullPointerException("value cannot be null");
        }
        this.value = value;
    }
    
    public static LongArrayTag read(final DataInput in, final TagLimiter tagLimiter) throws IOException {
        tagLimiter.countInt();
        final int length = in.readInt();
        tagLimiter.countBytes(8 * length);
        final long[] value = new long[length];
        for (int index = 0; index < value.length; ++index) {
            value[index] = in.readLong();
        }
        return new LongArrayTag(value);
    }
    
    @Override
    public long[] getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return Arrays.toString(this.value);
    }
    
    public void setValue(final long[] value) {
        if (value == null) {
            throw new NullPointerException("value cannot be null");
        }
        this.value = value;
    }
    
    public long get(final int index) {
        return this.value[index];
    }
    
    public void set(final int index, final long value) {
        this.value[index] = value;
    }
    
    @Override
    public int length() {
        return this.value.length;
    }
    
    @Override
    public ListTag<LongTag> toListTag() {
        final ListTag<LongTag> list = new ListTag<LongTag>(LongTag.class);
        for (final long l : this.value) {
            list.add(new LongTag(l));
        }
        return list;
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        out.writeInt(this.value.length);
        for (final long l : this.value) {
            out.writeLong(l);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LongArrayTag that = (LongArrayTag)o;
        return Arrays.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.value);
    }
    
    @Override
    public LongArrayTag copy() {
        return new LongArrayTag(this.value.clone());
    }
    
    @Override
    public int getTagId() {
        return 12;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
    
    static {
        EMPTY_ARRAY = new long[0];
    }
}
