// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.OptionalType;
import java.io.DataOutput;
import io.netty.buffer.ByteBufOutputStream;
import java.io.DataInput;
import io.netty.buffer.ByteBufInputStream;
import com.viaversion.nbt.limiter.TagLimiter;
import com.viaversion.nbt.tag.Tag;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.type.Type;

public class NamedCompoundTagType extends Type<CompoundTag>
{
    public static final int MAX_NBT_BYTES = 2097152;
    public static final int MAX_NESTING_LEVEL = 512;
    
    public NamedCompoundTagType() {
        super(CompoundTag.class);
    }
    
    @Override
    public CompoundTag read(final ByteBuf buffer) {
        try {
            return read(buffer, true);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void write(final ByteBuf buffer, final CompoundTag object) {
        try {
            write(buffer, object, "");
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static CompoundTag read(final ByteBuf buffer, final boolean readName) throws IOException {
        final byte id = buffer.readByte();
        if (id == 0) {
            return null;
        }
        if (id != 10) {
            throw new IOException(String.format("Expected root tag to be a CompoundTag, was %s", id));
        }
        if (readName) {
            buffer.skipBytes(buffer.readUnsignedShort());
        }
        final TagLimiter tagLimiter = TagLimiter.create(2097152, 512);
        return CompoundTag.read((DataInput)new ByteBufInputStream(buffer), tagLimiter, 0);
    }
    
    public static void write(final ByteBuf buffer, final Tag tag, final String name) throws IOException {
        if (tag == null) {
            buffer.writeByte(0);
            return;
        }
        final ByteBufOutputStream out = new ByteBufOutputStream(buffer);
        out.writeByte(tag.getTagId());
        if (name != null) {
            out.writeUTF(name);
        }
        tag.write((DataOutput)out);
    }
    
    public static final class OptionalNamedCompoundTagType extends OptionalType<CompoundTag>
    {
        public OptionalNamedCompoundTagType() {
            super(Types.NAMED_COMPOUND_TAG);
        }
    }
}
