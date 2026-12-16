// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt;

import net.william278.husksync.libraries.annotations.NotNull;

public interface IntBinaryTag extends NumberBinaryTag
{
    @NotNull
    default IntBinaryTag of(final int value) {
        return new IntBinaryTagImpl(value);
    }
    
    @NotNull
    default BinaryTagType<IntBinaryTag> type() {
        return BinaryTagTypes.INT;
    }
    
    int value();
}
