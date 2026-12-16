// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;

public enum JavaTypeFlexibility
{
    INFLEXIBLE, 
    FLEXIBLE_UPPER_BOUND, 
    FLEXIBLE_LOWER_BOUND;
    
    private static final /* synthetic */ JavaTypeFlexibility[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])JavaTypeFlexibility.$VALUES);
    }
}
