// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum DeserializedContainerAbiStability
{
    STABLE, 
    UNSTABLE;
    
    private static final /* synthetic */ DeserializedContainerAbiStability[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])DeserializedContainerAbiStability.$VALUES);
    }
}
