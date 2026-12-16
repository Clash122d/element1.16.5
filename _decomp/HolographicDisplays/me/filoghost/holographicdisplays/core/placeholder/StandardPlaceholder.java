// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder;

import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderExpansion;

public abstract class StandardPlaceholder
{
    @NotNull
    private final PlaceholderExpansion source;
    
    protected StandardPlaceholder(@NotNull final PlaceholderExpansion source) {
        this.source = source;
    }
    
    @NotNull
    public final PlaceholderExpansion getSource() {
        return this.source;
    }
    
    public boolean isIndividual() {
        return this.source.isIndividual();
    }
    
    public final int getRefreshIntervalTicks() throws PlaceholderException {
        try {
            return this.doGetRefreshIntervalTicks();
        }
        catch (final Throwable t) {
            throw new PlaceholderException(t, this.getSource());
        }
    }
    
    @Nullable
    public final String getReplacement(final Player player, @Nullable final String argument) throws PlaceholderException {
        try {
            return this.doGetReplacement(player, argument);
        }
        catch (final Throwable t) {
            throw new PlaceholderException(t, this.getSource());
        }
    }
    
    protected abstract int doGetRefreshIntervalTicks() throws Throwable;
    
    @Nullable
    protected abstract String doGetReplacement(final Player p0, @Nullable final String p1) throws Throwable;
}
