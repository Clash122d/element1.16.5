// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.nbt;

import lonelibs.org.jetbrains.annotations.NotNull;

public interface FloatBinaryTag extends NumberBinaryTag
{
    @NotNull
    default FloatBinaryTag of(final float value) {
        return new FloatBinaryTagImpl(value);
    }
    
    @NotNull
    default BinaryTagType<FloatBinaryTag> type() {
        return BinaryTagTypes.FLOAT;
    }
    
    float value();
}
