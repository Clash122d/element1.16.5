// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;

public enum NullabilityQualifier
{
    FORCE_FLEXIBILITY, 
    NULLABLE, 
    NOT_NULL;
    
    private static final /* synthetic */ NullabilityQualifier[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])NullabilityQualifier.$VALUES);
    }
}
