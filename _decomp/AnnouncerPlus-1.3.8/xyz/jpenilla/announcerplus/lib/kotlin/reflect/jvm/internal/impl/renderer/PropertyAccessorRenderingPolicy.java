// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;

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
