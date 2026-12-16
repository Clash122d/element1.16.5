// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt;

import net.william278.husksync.libraries.annotations.NotNull;

public interface StringBinaryTag extends BinaryTag
{
    @NotNull
    default StringBinaryTag of(@NotNull final String value) {
        return new StringBinaryTagImpl(value);
    }
    
    @NotNull
    default BinaryTagType<StringBinaryTag> type() {
        return BinaryTagTypes.STRING;
    }
    
    @NotNull
    String value();
}
