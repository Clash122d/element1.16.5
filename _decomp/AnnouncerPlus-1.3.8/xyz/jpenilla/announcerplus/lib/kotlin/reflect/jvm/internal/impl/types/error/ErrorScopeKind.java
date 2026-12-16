// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum ErrorScopeKind
{
    @NotNull
    private final String debugMessage;
    
    CAPTURED_TYPE_SCOPE("No member resolution should be done on captured type, it used only during constraint system resolution"), 
    INTEGER_LITERAL_TYPE_SCOPE("Scope for integer literal type (%s)"), 
    ERASED_RECEIVER_TYPE_SCOPE("Error scope for erased receiver type"), 
    SCOPE_FOR_ABBREVIATION_TYPE("Scope for abbreviation %s"), 
    STUB_TYPE_SCOPE("Scope for stub type %s"), 
    NON_CLASSIFIER_SUPER_TYPE_SCOPE("A scope for common supertype which is not a normal classifier"), 
    ERROR_TYPE_SCOPE("Scope for error type %s"), 
    UNSUPPORTED_TYPE_SCOPE("Scope for unsupported type %s"), 
    SCOPE_FOR_ERROR_CLASS("Error scope for class %s with arguments: %s"), 
    SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE("Error resolution candidate for call %s");
    
    private static final /* synthetic */ ErrorScopeKind[] $VALUES;
    
    private ErrorScopeKind(final String debugMessage) {
        this.debugMessage = debugMessage;
    }
    
    @NotNull
    public final String getDebugMessage() {
        return this.debugMessage;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ErrorScopeKind.$VALUES);
    }
}
