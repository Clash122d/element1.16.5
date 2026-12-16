// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum MutabilityQualifier
{
    READ_ONLY, 
    MUTABLE;
    
    private static final /* synthetic */ MutabilityQualifier[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])MutabilityQualifier.$VALUES);
    }
}
