// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.io;

import java.io.DataOutput;
import java.io.IOException;
import org.jetbrains.annotations.Nullable;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;
import com.viaversion.nbt.tag.Tag;

public final class NBTIO
{
    private NBTIO() {
    }
    
    public static TagReader<Tag> reader() {
        return new TagReader<Tag>(null);
    }
    
    public static <T extends Tag> TagReader<T> reader(final Class<T> expectedTagType) {
        return new TagReader<T>(expectedTagType);
    }
    
    public static TagWriter writer() {
        return new TagWriter();
    }
    
    public static <T extends Tag> T readTag(final DataInput in, final TagLimiter tagLimiter, final boolean named, @Nullable final Class<T> expectedTagType) throws IOException {
        final int id = in.readByte();
        if (expectedTagType != null && expectedTagType != TagRegistry.getClassFor(id)) {
            throw new IOException("Expected tag type " + expectedTagType.getSimpleName() + " but got " + TagRegistry.getClassFor(id).getSimpleName());
        }
        if (named) {
            in.skipBytes(in.readUnsignedShort());
        }
        return (T)TagRegistry.read(id, in, tagLimiter, 0);
    }
    
    public static void writeTag(final DataOutput out, final Tag tag, final boolean named) throws IOException {
        out.writeByte(tag.getTagId());
        if (named) {
            out.writeUTF("");
        }
        tag.write(out);
    }
}
