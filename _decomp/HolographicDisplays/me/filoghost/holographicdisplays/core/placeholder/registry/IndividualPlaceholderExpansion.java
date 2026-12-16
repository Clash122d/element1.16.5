// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.registry;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholder;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import me.filoghost.holographicdisplays.core.placeholder.StandardPlaceholder;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderFactory;

class IndividualPlaceholderExpansion extends PlaceholderExpansion
{
    private final IndividualPlaceholderFactory placeholderFactory;
    
    IndividualPlaceholderExpansion(final Plugin plugin, final String identifier, final IndividualPlaceholderFactory placeholderFactory) {
        super(plugin, identifier);
        this.placeholderFactory = placeholderFactory;
    }
    
    @Override
    public boolean isIndividual() {
        return true;
    }
    
    @Nullable
    @Override
    public StandardPlaceholder createPlaceholder(final String argument) throws PlaceholderException {
        IndividualPlaceholder placeholder;
        try {
            placeholder = this.placeholderFactory.getPlaceholder(argument);
        }
        catch (final Throwable t) {
            throw new PlaceholderException(t, this);
        }
        if (placeholder != null) {
            return new IndividualStandardPlaceholder(placeholder, this);
        }
        return null;
    }
    
    private static class IndividualStandardPlaceholder extends StandardPlaceholder
    {
        @NotNull
        private final IndividualPlaceholder placeholder;
        
        IndividualStandardPlaceholder(@NotNull final IndividualPlaceholder placeholder, @NotNull final IndividualPlaceholderExpansion source) {
            super(source);
            this.placeholder = placeholder;
        }
        
        @Override
        protected int doGetRefreshIntervalTicks() {
            return this.placeholder.getRefreshIntervalTicks();
        }
        
        @Nullable
        @Override
        protected String doGetReplacement(final Player player, @Nullable final String argument) {
            return this.placeholder.getReplacement(player, argument);
        }
    }
}
