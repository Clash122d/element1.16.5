// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum PropertyAccessorRenderingPolicy
{
    PRETTY, 
    DEBUG, 
    NONE;
    
    private static final /* synthetic */ PropertyAccessorRenderingPolicy[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])PropertyAccessorRenderingPolicy.$VALUES);
    }
}
