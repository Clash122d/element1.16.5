// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.parsing;

import org.jetbrains.annotations.NotNull;

class StringPart implements Part
{
    private final String value;
    
    StringPart(@NotNull final String value) {
        this.value = value;
    }
    
    @NotNull
    String getValue(final StringReplaceFunction stringReplaceFunction) {
        return stringReplaceFunction.getReplacement(this.value);
    }
}
