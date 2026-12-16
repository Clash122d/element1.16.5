// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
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
