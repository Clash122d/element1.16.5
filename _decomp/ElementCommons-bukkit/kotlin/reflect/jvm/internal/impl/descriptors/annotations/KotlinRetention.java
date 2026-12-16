// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum KotlinRetention
{
    RUNTIME, 
    BINARY, 
    SOURCE;
    
    private static final /* synthetic */ KotlinRetention[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])KotlinRetention.$VALUES);
    }
}
