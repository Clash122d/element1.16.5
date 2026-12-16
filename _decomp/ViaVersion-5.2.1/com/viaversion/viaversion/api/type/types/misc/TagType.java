// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.OptionalType;
import java.io.IOException;
import java.io.DataInput;
import com.viaversion.nbt.io.TagRegistry;
import io.netty.buffer.ByteBufInputStream;
import com.viaversion.nbt.limiter.TagLimiter;
import io.netty.buffer.ByteBuf;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.type.Type;

public class TagType extends Type<Tag>
{
    public TagType() {
        super(Tag.class);
    }
    
    @Override
    public Tag read(final ByteBuf buffer) {
        final byte id = buffer.readByte();
        if (id == 0) {
            return null;
        }
        final TagLimiter tagLimiter = TagLimiter.create(2097152, 512);
        try {
            return TagRegistry.read(id, (DataInput)new ByteBufInputStream(buffer), tagLimiter, 0);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void write(final ByteBuf buffer, final Tag tag) {
        try {
            NamedCompoundTagType.write(buffer, tag, null);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static final class OptionalTagType extends OptionalType<Tag>
    {
        public OptionalTagType() {
            super(Types.TAG);
        }
    }
}
