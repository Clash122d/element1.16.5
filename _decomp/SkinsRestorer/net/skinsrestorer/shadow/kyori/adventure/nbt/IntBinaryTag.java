// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.nbt;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface IntBinaryTag extends NumberBinaryTag
{
    @NotNull
    default IntBinaryTag intBinaryTag(final int value) {
        return new IntBinaryTagImpl(value);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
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
