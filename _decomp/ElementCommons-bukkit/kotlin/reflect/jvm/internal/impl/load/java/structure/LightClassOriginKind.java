// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum LightClassOriginKind
{
    SOURCE, 
    BINARY;
    
    private static final /* synthetic */ LightClassOriginKind[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])LightClassOriginKind.$VALUES);
    }
}
