// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.placeholder;

import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderFactory;

public class WorldPlayersPlaceholderFactory implements GlobalPlaceholderFactory
{
    @Override
    public GlobalPlaceholder getPlaceholder(@Nullable final String argument) {
        if (argument == null) {
            return new ImmutablePlaceholder("[No world specified]");
        }
        final String[] worldNames = Strings.splitAndTrim(argument, ",");
        return new WorldPlayersPlaceholder(worldNames);
    }
    
    private static class WorldPlayersPlaceholder implements GlobalPlaceholder
    {
        private final String[] worldNames;
        
        WorldPlayersPlaceholder(final String[] worldNames) {
            this.worldNames = worldNames;
        }
        
        @Override
        public int getRefreshIntervalTicks() {
            return 20;
        }
        
        @Override
        public String getReplacement(@Nullable final String argument) {
            int count = 0;
            for (final String worldName : this.worldNames) {
                final World world = Bukkit.getWorld(worldName);
                if (world == null) {
                    return "[World \"" + worldName + "\" not found]";
                }
                for (final Player player : world.getPlayers()) {
                    if (!player.hasMetadata("NPC")) {
                        ++count;
                    }
                }
            }
            return String.valueOf(count);
        }
    }
}
