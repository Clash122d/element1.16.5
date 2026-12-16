// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt;

import net.william278.husksync.libraries.annotations.NotNull;

public interface NumberBinaryTag extends BinaryTag
{
    @NotNull
    BinaryTagType<? extends NumberBinaryTag> type();
    
    byte byteValue();
    
    double doubleValue();
    
    float floatValue();
    
    int intValue();
    
    long longValue();
    
    short shortValue();
}
