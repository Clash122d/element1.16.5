// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

enum State
{
    BEGINNING, 
    MIDDLE, 
    AFTER_DOT;
    
    private static final /* synthetic */ State[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])State.$VALUES);
    }
}
