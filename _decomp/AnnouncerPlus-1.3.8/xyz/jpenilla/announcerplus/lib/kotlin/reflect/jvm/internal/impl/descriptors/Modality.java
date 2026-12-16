// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum Modality
{
    @NotNull
    public static final Companion Companion;
    
    FINAL, 
    SEALED, 
    OPEN, 
    ABSTRACT;
    
    private static final /* synthetic */ Modality[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Modality.$VALUES);
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Modality convertFromFlags(final boolean sealed, final boolean abstract, final boolean open) {
            return sealed ? Modality.SEALED : (abstract ? Modality.ABSTRACT : (open ? Modality.OPEN : Modality.FINAL));
        }
    }
}
