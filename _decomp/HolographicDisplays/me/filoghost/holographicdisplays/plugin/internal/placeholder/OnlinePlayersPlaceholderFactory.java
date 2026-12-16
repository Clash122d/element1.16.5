// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.placeholder;

import org.bukkit.Bukkit;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.bridge.bungeecord.BungeeServerTracker;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderFactory;

public class OnlinePlayersPlaceholderFactory implements GlobalPlaceholderFactory
{
    private final BungeeServerTracker bungeeServerTracker;
    
    public OnlinePlayersPlaceholderFactory(final BungeeServerTracker bungeeServerTracker) {
        this.bungeeServerTracker = bungeeServerTracker;
    }
    
    @Override
    public GlobalPlaceholder getPlaceholder(@Nullable final String argument) {
        if (argument == null) {
            return new LocalOnlinePlayersPlaceholder();
        }
        final String[] serverNames = Strings.splitAndTrim(argument, ",");
        return new BungeeOnlinePlayersPlaceholder(serverNames, this.bungeeServerTracker);
    }
    
    private static class LocalOnlinePlayersPlaceholder implements GlobalPlaceholder
    {
        @Override
        public int getRefreshIntervalTicks() {
            return 20;
        }
        
        @Override
        public String getReplacement(@Nullable final String argument) {
            return String.valueOf(Bukkit.getOnlinePlayers().size());
        }
    }
    
    private static class BungeeOnlinePlayersPlaceholder implements GlobalPlaceholder
    {
        private final String[] serverNames;
        private final BungeeServerTracker bungeeServerTracker;
        
        BungeeOnlinePlayersPlaceholder(final String[] serverNames, final BungeeServerTracker bungeeServerTracker) {
            this.serverNames = serverNames;
            this.bungeeServerTracker = bungeeServerTracker;
        }
        
        @Override
        public int getRefreshIntervalTicks() {
            return 20;
        }
        
        @Override
        public String getReplacement(@Nullable final String argument) {
            int count = 0;
            for (final String serverName : this.serverNames) {
                count += this.bungeeServerTracker.getCurrentServerInfo(serverName).getOnlinePlayers();
            }
            return String.valueOf(count);
        }
    }
}
