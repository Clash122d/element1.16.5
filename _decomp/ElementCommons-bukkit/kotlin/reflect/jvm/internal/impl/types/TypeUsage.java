// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum TypeUsage
{
    SUPERTYPE, 
    COMMON;
    
    private static final /* synthetic */ TypeUsage[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])TypeUsage.$VALUES);
    }
}
