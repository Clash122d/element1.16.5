// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.nbt;

import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.examination.Examinable;

public interface BinaryTag extends BinaryTagLike, Examinable
{
    @NotNull
    BinaryTagType<? extends BinaryTag> type();
    
    @NotNull
    default BinaryTag asBinaryTag() {
        return this;
    }
}
