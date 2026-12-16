// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.parsing;

import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;

@FunctionalInterface
public interface PlaceholderReplaceFunction
{
    public static final PlaceholderReplaceFunction NO_REPLACEMENTS = (player, placeholderOccurrence) -> null;
    
    @Nullable
    String getReplacement(@Nullable final Player p0, @NotNull final PlaceholderOccurrence p1);
}
