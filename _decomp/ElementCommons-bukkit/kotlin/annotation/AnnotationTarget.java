// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.annotation;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import kotlin.enums.EnumEntries;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013" }, d2 = { "Lkotlin/annotation/AnnotationTarget;", "", "<init>", "(Ljava/lang/String;I)V", "CLASS", "ANNOTATION_CLASS", "TYPE_PARAMETER", "PROPERTY", "FIELD", "LOCAL_VARIABLE", "VALUE_PARAMETER", "CONSTRUCTOR", "FUNCTION", "PROPERTY_GETTER", "PROPERTY_SETTER", "TYPE", "EXPRESSION", "FILE", "TYPEALIAS", "kotlin-stdlib" })
public enum AnnotationTarget
{
    CLASS, 
    ANNOTATION_CLASS, 
    TYPE_PARAMETER, 
    PROPERTY, 
    FIELD, 
    LOCAL_VARIABLE, 
    VALUE_PARAMETER, 
    CONSTRUCTOR, 
    FUNCTION, 
    PROPERTY_GETTER, 
    PROPERTY_SETTER, 
    TYPE, 
    EXPRESSION, 
    FILE, 
    @SinceKotlin(version = "1.1")
    TYPEALIAS;
    
    private static final /* synthetic */ AnnotationTarget[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    @NotNull
    public static EnumEntries<AnnotationTarget> getEntries() {
        return AnnotationTarget.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])AnnotationTarget.$VALUES);
    }
}
