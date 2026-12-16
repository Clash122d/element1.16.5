// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.adventure.text.event;

import org.jetbrains.annotations.NotNull;
import com.earth2me.essentials.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import com.earth2me.essentials.libs.kyori.examination.Examinable;

public interface DataComponentValue extends Examinable
{
    default Removed removed() {
        return RemovedDataComponentValueImpl.REMOVED;
    }
    
    public interface Removed extends DataComponentValue
    {
    }
    
    public interface TagSerializable extends DataComponentValue
    {
        @NotNull
        BinaryTagHolder asBinaryTag();
    }
}
