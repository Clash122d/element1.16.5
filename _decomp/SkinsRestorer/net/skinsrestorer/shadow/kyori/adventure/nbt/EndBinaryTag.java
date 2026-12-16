// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.nbt;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface EndBinaryTag extends BinaryTag
{
    @NotNull
    default EndBinaryTag endBinaryTag() {
        return EndBinaryTagImpl.INSTANCE;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    @NotNull
    default EndBinaryTag get() {
        return EndBinaryTagImpl.INSTANCE;
    }
    
    @NotNull
    default BinaryTagType<EndBinaryTag> type() {
        return BinaryTagTypes.END;
    }
}
