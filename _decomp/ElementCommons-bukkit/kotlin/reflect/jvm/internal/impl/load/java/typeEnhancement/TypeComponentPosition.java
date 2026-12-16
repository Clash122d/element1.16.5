// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum TypeComponentPosition
{
    FLEXIBLE_LOWER, 
    FLEXIBLE_UPPER, 
    INFLEXIBLE;
    
    private static final /* synthetic */ TypeComponentPosition[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])TypeComponentPosition.$VALUES);
    }
}
