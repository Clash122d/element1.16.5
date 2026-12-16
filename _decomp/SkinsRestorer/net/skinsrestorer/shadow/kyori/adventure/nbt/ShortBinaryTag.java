// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.nbt;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface ShortBinaryTag extends NumberBinaryTag
{
    @NotNull
    default ShortBinaryTag shortBinaryTag(final short value) {
        return new ShortBinaryTagImpl(value);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    @NotNull
    default ShortBinaryTag of(final short value) {
        return new ShortBinaryTagImpl(value);
    }
    
    @NotNull
    default BinaryTagType<ShortBinaryTag> type() {
        return BinaryTagTypes.SHORT;
    }
    
    short value();
}
