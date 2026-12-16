// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;

public enum AnnotationArgumentsRenderingPolicy
{
    private final boolean includeAnnotationArguments;
    private final boolean includeEmptyAnnotationArguments;
    
    NO_ARGUMENTS(false, false, 3, (DefaultConstructorMarker)null), 
    UNLESS_EMPTY(true, false, 2, (DefaultConstructorMarker)null), 
    ALWAYS_PARENTHESIZED(true, true);
    
    private static final /* synthetic */ AnnotationArgumentsRenderingPolicy[] $VALUES;
    
    private AnnotationArgumentsRenderingPolicy(final boolean includeAnnotationArguments, final boolean includeEmptyAnnotationArguments) {
        this.includeAnnotationArguments = includeAnnotationArguments;
        this.includeEmptyAnnotationArguments = includeEmptyAnnotationArguments;
    }
    
    public final boolean getIncludeAnnotationArguments() {
        return this.includeAnnotationArguments;
    }
    
    public final boolean getIncludeEmptyAnnotationArguments() {
        return this.includeEmptyAnnotationArguments;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])AnnotationArgumentsRenderingPolicy.$VALUES);
    }
}
