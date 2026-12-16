// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum AnnotationQualifierApplicabilityType
{
    @NotNull
    private final String javaTarget;
    
    METHOD_RETURN_TYPE("METHOD"), 
    VALUE_PARAMETER("PARAMETER"), 
    FIELD("FIELD"), 
    TYPE_USE("TYPE_USE"), 
    TYPE_PARAMETER_BOUNDS("TYPE_USE"), 
    TYPE_PARAMETER("TYPE_PARAMETER");
    
    private static final /* synthetic */ AnnotationQualifierApplicabilityType[] $VALUES;
    
    private AnnotationQualifierApplicabilityType(final String javaTarget) {
        this.javaTarget = javaTarget;
    }
    
    @NotNull
    public final String getJavaTarget() {
        return this.javaTarget;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])AnnotationQualifierApplicabilityType.$VALUES);
    }
}
