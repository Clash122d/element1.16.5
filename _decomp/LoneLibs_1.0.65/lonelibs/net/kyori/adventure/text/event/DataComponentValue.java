// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.event;

import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.nbt.api.BinaryTagHolder;
import lonelibs.net.kyori.examination.Examinable;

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
