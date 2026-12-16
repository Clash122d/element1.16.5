// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks.worldguard;

import java.util.Collection;
import org.bukkit.entity.Player;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class WorldGuardHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "WorldGuard";
    private final Config config;
    private final WorldGuardHandler handler;
    
    public WorldGuardHook(final DuelsPlugin plugin) {
        super(plugin, "WorldGuard");
        this.config = plugin.getConfiguration();
        this.handler = new WorldGuard6Handler();
    }
    
    public String findDuelZone(final Player player) {
        if (!this.config.isDuelzoneEnabled()) {
            return null;
        }
        final Collection<String> allowedRegions = this.config.getDuelzones();
        if (allowedRegions.isEmpty()) {
            return null;
        }
        return this.handler.findRegion(player, allowedRegions);
    }
}
