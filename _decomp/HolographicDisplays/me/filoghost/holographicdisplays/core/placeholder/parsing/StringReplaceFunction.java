// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.parsing;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface StringReplaceFunction
{
    public static final StringReplaceFunction NO_REPLACEMENTS = string -> string;
    
    @NotNull
    String getReplacement(@NotNull final String p0);
}
