// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.placeholder;

import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface GlobalPlaceholderReplaceFunction
{
    @Nullable
    String getReplacement(@Nullable final String p0);
}
