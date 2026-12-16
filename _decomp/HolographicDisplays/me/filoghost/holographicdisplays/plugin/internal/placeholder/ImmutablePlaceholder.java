// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.placeholder;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholder;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;

public class ImmutablePlaceholder implements GlobalPlaceholder, IndividualPlaceholder
{
    private final String text;
    
    public ImmutablePlaceholder(final String text) {
        this.text = text;
    }
    
    @Override
    public int getRefreshIntervalTicks() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public String getReplacement(@Nullable final String argument) {
        return this.text;
    }
    
    @Override
    public String getReplacement(@NotNull final Player player, @Nullable final String argument) {
        return this.text;
    }
}
