// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.nbt;

import net.skinsrestorer.shadow.jbannotations.NotNull;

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
