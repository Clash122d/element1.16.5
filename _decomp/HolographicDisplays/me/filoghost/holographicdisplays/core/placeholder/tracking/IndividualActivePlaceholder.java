// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.tracking;

import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.core.placeholder.StandardPlaceholder;
import java.util.function.Function;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;

class IndividualActivePlaceholder extends ActivePlaceholder
{
    private final WeakHashMap<Player, ReplacementHolder> replacementHolderByPlayer;
    private final Function<Player, ReplacementHolder> mappingFunction;
    
    IndividualActivePlaceholder(@NotNull final StandardPlaceholder placeholder, @NotNull final PlaceholderOccurrence placeholderOccurrence) {
        super(placeholder.getSource());
        this.replacementHolderByPlayer = new WeakHashMap<Player, ReplacementHolder>();
        this.mappingFunction = (Function<Player, ReplacementHolder>)(key -> new ReplacementHolder(placeholder, placeholderOccurrence));
    }
    
    @Override
    boolean isIndividual() {
        return true;
    }
    
    @Nullable
    @Override
    String doComputeReplacement(final Player player, final long currentTick) throws PlaceholderException {
        return this.replacementHolderByPlayer.computeIfAbsent(player, this.mappingFunction).computeReplacement(player, currentTick);
    }
}
