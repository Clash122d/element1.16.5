// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.parsing;

import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;

class PlaceholderPart implements Part
{
    private final PlaceholderOccurrence placeholderOccurrence;
    private final String unreplacedString;
    
    PlaceholderPart(@NotNull final PlaceholderOccurrence placeholderOccurrence, @NotNull final String unreplacedString) {
        this.placeholderOccurrence = placeholderOccurrence;
        this.unreplacedString = unreplacedString;
    }
    
    @NotNull
    String getValue(@Nullable final Player player, final PlaceholderReplaceFunction placeholderReplaceFunction) {
        final String replacement = placeholderReplaceFunction.getReplacement(player, this.placeholderOccurrence);
        if (replacement != null) {
            return replacement;
        }
        return this.unreplacedString;
    }
    
    PlaceholderOccurrence getPlaceholderOccurrence() {
        return this.placeholderOccurrence;
    }
}
