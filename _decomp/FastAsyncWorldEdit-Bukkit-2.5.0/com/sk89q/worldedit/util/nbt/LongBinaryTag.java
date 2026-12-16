// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.nbt;

import org.jetbrains.annotations.NotNull;

public interface LongBinaryTag extends NumberBinaryTag
{
    @NotNull
    default LongBinaryTag of(final long value) {
        return new LongBinaryTagImpl(value);
    }
    
    @NotNull
    default BinaryTagType<LongBinaryTag> type() {
        return BinaryTagTypes.LONG;
    }
    
    long value();
}
