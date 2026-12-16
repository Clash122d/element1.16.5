// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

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
