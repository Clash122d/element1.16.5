// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.Nullable;

public enum ClassKind
{
    @Nullable
    private final String codeRepresentation;
    
    CLASS("class"), 
    INTERFACE("interface"), 
    ENUM_CLASS("enum class"), 
    ENUM_ENTRY((String)null), 
    ANNOTATION_CLASS("annotation class"), 
    OBJECT("object");
    
    private static final /* synthetic */ ClassKind[] $VALUES;
    
    private ClassKind(final String codeRepresentation) {
        this.codeRepresentation = codeRepresentation;
    }
    
    public final boolean isSingleton() {
        return this == ClassKind.OBJECT || this == ClassKind.ENUM_ENTRY;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ClassKind.$VALUES);
    }
}
