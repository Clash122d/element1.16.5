// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum CaptureStatus
{
    FOR_SUBTYPING, 
    FOR_INCORPORATION, 
    FROM_EXPRESSION;
    
    private static final /* synthetic */ CaptureStatus[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])CaptureStatus.$VALUES);
    }
}
