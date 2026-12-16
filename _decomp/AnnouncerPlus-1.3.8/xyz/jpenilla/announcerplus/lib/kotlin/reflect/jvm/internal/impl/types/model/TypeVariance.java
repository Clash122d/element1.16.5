// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum TypeVariance
{
    @NotNull
    private final String presentation;
    
    IN("in"), 
    OUT("out"), 
    INV("");
    
    private static final /* synthetic */ TypeVariance[] $VALUES;
    
    private TypeVariance(final String presentation) {
        this.presentation = presentation;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.presentation;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])TypeVariance.$VALUES);
    }
}
