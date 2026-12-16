// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.stringified;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.Tag;

public final class SNBT
{
    private SNBT() {
    }
    
    public static Tag deserialize(final String snbt) {
        final CharBuffer buffer = new CharBuffer(snbt);
        final TagStringReader parser = new TagStringReader(buffer);
        final Tag tag = parser.tag();
        if (buffer.skipWhitespace().hasMore()) {
            throw new StringifiedTagParseException("Input has trailing content", buffer.index());
        }
        return tag;
    }
    
    public static CompoundTag deserializeCompoundTag(final String snbt) {
        final CharBuffer buffer = new CharBuffer(snbt);
        final TagStringReader reader = new TagStringReader(buffer);
        final CompoundTag tag = reader.compound();
        if (buffer.skipWhitespace().hasMore()) {
            throw new StringifiedTagParseException("Input has trailing content", buffer.index());
        }
        return tag;
    }
    
    public static String serialize(final Tag tag) {
        final StringBuilder builder = new StringBuilder();
        final TagStringWriter writer = new TagStringWriter(builder);
        writer.writeTag(tag);
        return builder.toString();
    }
}
