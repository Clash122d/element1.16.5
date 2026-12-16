// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;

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
