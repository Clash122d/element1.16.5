// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.registry;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import me.filoghost.holographicdisplays.core.placeholder.StandardPlaceholder;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderFactory;

class GlobalPlaceholderExpansion extends PlaceholderExpansion
{
    private final GlobalPlaceholderFactory placeholderFactory;
    
    GlobalPlaceholderExpansion(final Plugin plugin, final String identifier, final GlobalPlaceholderFactory placeholderFactory) {
        super(plugin, identifier);
        this.placeholderFactory = placeholderFactory;
    }
    
    @Override
    public boolean isIndividual() {
        return false;
    }
    
    @Nullable
    @Override
    public StandardPlaceholder createPlaceholder(final String argument) throws PlaceholderException {
        GlobalPlaceholder placeholder;
        try {
            placeholder = this.placeholderFactory.getPlaceholder(argument);
        }
        catch (final Throwable t) {
            throw new PlaceholderException(t, this);
        }
        if (placeholder != null) {
            return new GlobalStandardPlaceholder(placeholder, this);
        }
        return null;
    }
    
    private static class GlobalStandardPlaceholder extends StandardPlaceholder
    {
        @NotNull
        private final GlobalPlaceholder placeholder;
        
        GlobalStandardPlaceholder(@NotNull final GlobalPlaceholder placeholder, @NotNull final GlobalPlaceholderExpansion source) {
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
            return this.placeholder.getReplacement(argument);
        }
    }
}
