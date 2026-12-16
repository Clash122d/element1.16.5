// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.nbt.api.BinaryTagHolder;
import xyz.jpenilla.announcerplus.lib.net.kyori.examination.Examinable;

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
