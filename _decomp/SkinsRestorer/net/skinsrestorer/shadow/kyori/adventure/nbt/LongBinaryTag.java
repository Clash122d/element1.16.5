// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.nbt;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface LongBinaryTag extends NumberBinaryTag
{
    @NotNull
    default LongBinaryTag longBinaryTag(final long value) {
        return new LongBinaryTagImpl(value);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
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
