// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum DeprecationLevelValue
{
    WARNING, 
    ERROR, 
    HIDDEN;
    
    private static final /* synthetic */ DeprecationLevelValue[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])DeprecationLevelValue.$VALUES);
    }
}
