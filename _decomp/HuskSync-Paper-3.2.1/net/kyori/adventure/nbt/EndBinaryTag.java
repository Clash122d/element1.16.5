// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt;

import net.william278.husksync.libraries.annotations.NotNull;

public interface EndBinaryTag extends BinaryTag
{
    @NotNull
    default EndBinaryTag get() {
        return EndBinaryTagImpl.INSTANCE;
    }
    
    @NotNull
    default BinaryTagType<EndBinaryTag> type() {
        return BinaryTagTypes.END;
    }
}
