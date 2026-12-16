// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum ParameterNameRenderingPolicy
{
    ALL, 
    ONLY_NON_SYNTHESIZED, 
    NONE;
    
    private static final /* synthetic */ ParameterNameRenderingPolicy[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ParameterNameRenderingPolicy.$VALUES);
    }
}
