// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.tracking;

import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.core.placeholder.StandardPlaceholder;

class ReplacementHolder
{
    @NotNull
    private final StandardPlaceholder placeholder;
    @NotNull
    private final PlaceholderOccurrence placeholderOccurrence;
    @Nullable
    private String currentReplacement;
    private long lastUpdateTick;
    
    ReplacementHolder(@NotNull final StandardPlaceholder placeholder, @NotNull final PlaceholderOccurrence placeholderOccurrence) {
        this.lastUpdateTick = -1L;
        this.placeholder = placeholder;
        this.placeholderOccurrence = placeholderOccurrence;
    }
    
    @Nullable
    String computeReplacement(final Player player, final long currentTick) throws PlaceholderException {
        if (this.needsRefresh(currentTick)) {
            this.currentReplacement = this.placeholder.getReplacement(player, this.placeholderOccurrence.getArgument());
            this.lastUpdateTick = currentTick;
        }
        return this.currentReplacement;
    }
    
    private boolean needsRefresh(final long currentTick) throws PlaceholderException {
        return this.lastUpdateTick != currentTick && (this.lastUpdateTick == -1L || currentTick - this.lastUpdateTick >= this.placeholder.getRefreshIntervalTicks());
    }
}
