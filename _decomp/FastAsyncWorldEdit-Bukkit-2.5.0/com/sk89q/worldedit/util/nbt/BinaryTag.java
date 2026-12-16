// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.nbt;

import org.jetbrains.annotations.NotNull;
import com.fastasyncworldedit.core.adventure.examination.Examinable;

public interface BinaryTag extends BinaryTagLike, Examinable
{
    @NotNull
    BinaryTagType<? extends BinaryTag> type();
    
    @NotNull
    default BinaryTag asBinaryTag() {
        return this;
    }
}
