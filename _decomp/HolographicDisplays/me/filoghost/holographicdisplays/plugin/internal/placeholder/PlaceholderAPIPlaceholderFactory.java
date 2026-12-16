// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.placeholder;

import me.filoghost.holographicdisplays.plugin.bridge.placeholderapi.PlaceholderAPIHook;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.config.Settings;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholder;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderFactory;

public class PlaceholderAPIPlaceholderFactory implements IndividualPlaceholderFactory
{
    @Nullable
    @Override
    public IndividualPlaceholder getPlaceholder(@Nullable final String argument) {
        if (!Settings.placeholderAPIEnabled) {
            return new ImmutablePlaceholder("[PlaceholderAPI not enabled in configuration]");
        }
        if (argument == null) {
            return null;
        }
        return new PlaceholderAPIPlaceholder("%" + argument + "%");
    }
    
    private static class PlaceholderAPIPlaceholder implements IndividualPlaceholder
    {
        private final String content;
        
        PlaceholderAPIPlaceholder(final String content) {
            this.content = content;
        }
        
        @Override
        public int getRefreshIntervalTicks() {
            return Settings.placeholderAPIDefaultRefreshInternalTicks;
        }
        
        @Nullable
        @Override
        public String getReplacement(@NotNull final Player player, @Nullable final String argument) {
            if (!PlaceholderAPIHook.isEnabled()) {
                return null;
            }
            return PlaceholderAPIHook.replacePlaceholders(player, this.content);
        }
    }
}
