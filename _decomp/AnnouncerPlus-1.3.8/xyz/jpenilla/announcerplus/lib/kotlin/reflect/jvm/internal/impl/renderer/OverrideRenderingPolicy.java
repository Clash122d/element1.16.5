// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;

public enum OverrideRenderingPolicy
{
    RENDER_OVERRIDE, 
    RENDER_OPEN, 
    RENDER_OPEN_OVERRIDE;
    
    private static final /* synthetic */ OverrideRenderingPolicy[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])OverrideRenderingPolicy.$VALUES);
    }
}
