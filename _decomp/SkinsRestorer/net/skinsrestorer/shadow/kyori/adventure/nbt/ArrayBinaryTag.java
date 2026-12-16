// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.nbt;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface ArrayBinaryTag extends BinaryTag
{
    @NotNull
    BinaryTagType<? extends ArrayBinaryTag> type();
}
