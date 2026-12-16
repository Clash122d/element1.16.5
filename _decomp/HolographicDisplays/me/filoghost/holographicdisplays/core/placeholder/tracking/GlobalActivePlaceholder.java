// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.tracking;

import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.core.placeholder.StandardPlaceholder;

class GlobalActivePlaceholder extends ActivePlaceholder
{
    private final ReplacementHolder replacementHolder;
    
    GlobalActivePlaceholder(@NotNull final StandardPlaceholder placeholder, @NotNull final PlaceholderOccurrence placeholderOccurrence) {
        super(placeholder.getSource());
        this.replacementHolder = new ReplacementHolder(placeholder, placeholderOccurrence);
    }
    
    @Override
    boolean isIndividual() {
        return false;
    }
    
    @Nullable
    @Override
    String doComputeReplacement(final Player player, final long currentTick) throws PlaceholderException {
        return this.replacementHolder.computeReplacement(player, currentTick);
    }
}
