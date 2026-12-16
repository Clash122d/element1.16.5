// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum ErrorEntity
{
    @NotNull
    private final String debugText;
    
    ERROR_CLASS("<Error class: %s>"), 
    ERROR_FUNCTION("<Error function>"), 
    ERROR_SCOPE("<Error scope>"), 
    ERROR_MODULE("<Error module>"), 
    ERROR_PROPERTY("<Error property>"), 
    ERROR_TYPE("[Error type: %s]"), 
    PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");
    
    private static final /* synthetic */ ErrorEntity[] $VALUES;
    
    private ErrorEntity(final String debugText) {
        this.debugText = debugText;
    }
    
    @NotNull
    public final String getDebugText() {
        return this.debugText;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ErrorEntity.$VALUES);
    }
}
