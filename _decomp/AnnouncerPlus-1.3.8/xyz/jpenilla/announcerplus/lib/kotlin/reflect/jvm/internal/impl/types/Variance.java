// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum Variance
{
    @NotNull
    private final String label;
    private final boolean allowsInPosition;
    private final boolean allowsOutPosition;
    private final int superpositionFactor;
    
    INVARIANT("", true, true, 0), 
    IN_VARIANCE("in", true, false, -1), 
    OUT_VARIANCE("out", false, true, 1);
    
    private static final /* synthetic */ Variance[] $VALUES;
    
    private Variance(final String label, final boolean allowsInPosition, final boolean allowsOutPosition, final int superpositionFactor) {
        this.label = label;
        this.allowsInPosition = allowsInPosition;
        this.allowsOutPosition = allowsOutPosition;
        this.superpositionFactor = superpositionFactor;
    }
    
    @NotNull
    public final String getLabel() {
        return this.label;
    }
    
    public final boolean getAllowsOutPosition() {
        return this.allowsOutPosition;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.label;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Variance.$VALUES);
    }
}
