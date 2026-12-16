// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.nbt;

import org.jetbrains.annotations.NotNull;

public interface ByteArrayBinaryTag extends ArrayBinaryTag, Iterable<Byte>
{
    @NotNull
    default ByteArrayBinaryTag of(final byte... value) {
        return new ByteArrayBinaryTagImpl(value);
    }
    
    @NotNull
    default BinaryTagType<ByteArrayBinaryTag> type() {
        return BinaryTagTypes.BYTE_ARRAY;
    }
    
    byte[] value();
    
    int size();
    
    byte get(final int index);
}
