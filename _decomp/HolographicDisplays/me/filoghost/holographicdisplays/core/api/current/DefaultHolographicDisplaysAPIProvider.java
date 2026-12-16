// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import me.filoghost.holographicdisplays.core.base.ImmutablePosition;
import me.filoghost.holographicdisplays.api.Position;
import org.bukkit.World;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import me.filoghost.holographicdisplays.api.HolographicDisplaysAPI;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderRegistry;
import me.filoghost.holographicdisplays.api.internal.HolographicDisplaysAPIProvider;

public class DefaultHolographicDisplaysAPIProvider extends HolographicDisplaysAPIProvider
{
    private final APIHologramManager apiHologramManager;
    private final PlaceholderRegistry placeholderRegistry;
    
    public DefaultHolographicDisplaysAPIProvider(final APIHologramManager apiHologramManager, final PlaceholderRegistry placeholderRegistry) {
        this.apiHologramManager = apiHologramManager;
        this.placeholderRegistry = placeholderRegistry;
    }
    
    @Override
    public HolographicDisplaysAPI getHolographicDisplaysAPI(final Plugin plugin) {
        Preconditions.notNull(plugin, "plugin");
        return new DefaultHolographicDisplaysAPI(plugin, this.apiHologramManager, this.placeholderRegistry);
    }
    
    @Override
    public Position createPosition(final World world, final double x, final double y, final double z) {
        Preconditions.notNull(world, "world");
        return this.createPosition(world.getName(), x, y, z);
    }
    
    @Override
    public Position createPosition(final String worldName, final double x, final double y, final double z) {
        return new ImmutablePosition(worldName, x, y, z);
    }
    
    @Override
    public Position getPosition(final Location location) {
        return ImmutablePosition.of(location);
    }
    
    @Override
    public Position getPosition(final Entity entity) {
        Preconditions.notNull(entity, "entity");
        return this.getPosition(entity.getLocation());
    }
    
    @Override
    public Position getPosition(final Block block) {
        return this.createPosition(block.getWorld(), block.getX(), block.getY(), block.getZ());
    }
}
