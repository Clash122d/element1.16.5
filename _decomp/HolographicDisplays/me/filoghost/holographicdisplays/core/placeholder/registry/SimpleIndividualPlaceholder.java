// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.registry;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderReplaceFunction;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholder;

class SimpleIndividualPlaceholder implements IndividualPlaceholder
{
    private final int refreshIntervalTicks;
    private final IndividualPlaceholderReplaceFunction replaceFunction;
    
    SimpleIndividualPlaceholder(final int refreshIntervalTicks, final IndividualPlaceholderReplaceFunction replaceFunction) {
        this.refreshIntervalTicks = refreshIntervalTicks;
        this.replaceFunction = replaceFunction;
    }
    
    @Override
    public int getRefreshIntervalTicks() {
        return this.refreshIntervalTicks;
    }
    
    @Override
    public String getReplacement(@NotNull final Player player, @Nullable final String argument) {
        return this.replaceFunction.getReplacement(player, argument);
    }
}
