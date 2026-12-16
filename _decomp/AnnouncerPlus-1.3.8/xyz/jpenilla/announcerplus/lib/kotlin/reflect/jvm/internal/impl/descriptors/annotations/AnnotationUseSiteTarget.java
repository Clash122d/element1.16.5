// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum AnnotationUseSiteTarget
{
    @NotNull
    private final String renderName;
    
    FIELD((String)null, 1, (DefaultConstructorMarker)null), 
    FILE((String)null, 1, (DefaultConstructorMarker)null), 
    PROPERTY((String)null, 1, (DefaultConstructorMarker)null), 
    PROPERTY_GETTER("get"), 
    PROPERTY_SETTER("set"), 
    RECEIVER((String)null, 1, (DefaultConstructorMarker)null), 
    CONSTRUCTOR_PARAMETER("param"), 
    SETTER_PARAMETER("setparam"), 
    PROPERTY_DELEGATE_FIELD("delegate");
    
    private static final /* synthetic */ AnnotationUseSiteTarget[] $VALUES;
    
    private AnnotationUseSiteTarget(final String renderName) {
        String lowerCaseAsciiOnly = renderName;
        if (renderName == null) {
            lowerCaseAsciiOnly = CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(this.name());
        }
        this.renderName = lowerCaseAsciiOnly;
    }
    
    @NotNull
    public final String getRenderName() {
        return this.renderName;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])AnnotationUseSiteTarget.$VALUES);
    }
}
