// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt;

import org.jetbrains.annotations.NotNull;
import net.kyori.examination.Examinable;

public interface BinaryTag extends BinaryTagLike, Examinable
{
    @NotNull
    BinaryTagType<? extends BinaryTag> type();
    
    @NotNull
    default BinaryTag asBinaryTag() {
        return this;
    }
}
