// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt;

import net.william278.husksync.libraries.annotations.NotNull;

public interface DoubleBinaryTag extends NumberBinaryTag
{
    @NotNull
    default DoubleBinaryTag of(final double value) {
        return new DoubleBinaryTagImpl(value);
    }
    
    @NotNull
    default BinaryTagType<DoubleBinaryTag> type() {
        return BinaryTagTypes.DOUBLE;
    }
    
    double value();
}
