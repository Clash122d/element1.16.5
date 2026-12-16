// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.nbt;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface DoubleBinaryTag extends NumberBinaryTag
{
    @NotNull
    default DoubleBinaryTag doubleBinaryTag(final double value) {
        return new DoubleBinaryTagImpl(value);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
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
