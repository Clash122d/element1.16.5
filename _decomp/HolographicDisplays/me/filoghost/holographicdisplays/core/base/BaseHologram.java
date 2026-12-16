// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import org.bukkit.Chunk;
import me.filoghost.holographicdisplays.core.CorePreconditions;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import org.bukkit.Location;
import org.jetbrains.annotations.Nullable;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;
import me.filoghost.holographicdisplays.core.api.current.DefaultVisibilitySettings;

public abstract class BaseHologram extends BaseHologramComponent
{
    private final HologramPosition hologramPosition;
    private final DefaultVisibilitySettings visibilitySettings;
    private final LineTrackerManager lineTrackerManager;
    
    public BaseHologram(final ImmutablePosition position, final LineTrackerManager lineTrackerManager) {
        this.hologramPosition = new HologramPosition(position);
        this.visibilitySettings = new DefaultVisibilitySettings();
        this.lineTrackerManager = lineTrackerManager;
    }
    
    public abstract BaseHologramLines<? extends EditableHologramLine> getLines();
    
    public abstract Plugin getCreatorPlugin();
    
    protected final LineTrackerManager getTrackerManager() {
        return this.lineTrackerManager;
    }
    
    @Override
    public final void setDeleted() {
        super.setDeleted();
        this.getLines().setDeleted();
    }
    
    @NotNull
    public ImmutablePosition getPosition() {
        return this.hologramPosition.getPosition();
    }
    
    @NotNull
    public DefaultVisibilitySettings getVisibilitySettings() {
        return this.visibilitySettings;
    }
    
    @Nullable
    public World getWorldIfLoaded() {
        return this.hologramPosition.getWorldIfLoaded();
    }
    
    public void setPosition(@NotNull final Location location) {
        Preconditions.notNull(location, "location");
        Preconditions.notNull(location.getWorld(), "location.getWorld()");
        this.setPosition(location.getWorld().getName(), location.getX(), location.getY(), location.getZ());
    }
    
    public void setPosition(@NotNull final World world, final double x, final double y, final double z) {
        Preconditions.notNull(world, "world");
        this.setPosition(world.getName(), x, y, z);
    }
    
    public void setPosition(@NotNull final String worldName, final double x, final double y, final double z) {
        Preconditions.notNull(worldName, "worldName");
        this.setPosition(new ImmutablePosition(worldName, x, y, z));
    }
    
    public void setPosition(@NotNull final ImmutablePosition position) {
        CorePreconditions.checkMainThread();
        Preconditions.notNull(position, "position");
        this.checkNotDeleted();
        this.hologramPosition.set(position);
        this.getLines().updatePositions();
    }
    
    protected void onWorldLoad(final World world) {
        this.hologramPosition.onWorldLoad(world);
    }
    
    protected void onWorldUnload(final World world) {
        this.hologramPosition.onWorldUnload(world);
    }
    
    protected void onChunkLoad(final Chunk chunk) {
        this.hologramPosition.onChunkLoad(chunk);
    }
    
    protected void onChunkUnload(final Chunk chunk) {
        this.hologramPosition.onChunkUnload(chunk);
    }
    
    protected boolean isInLoadedChunk() {
        return this.hologramPosition.isChunkLoaded();
    }
    
    @Override
    public String toString() {
        return "Hologram{position=" + this.hologramPosition + ", lines=" + this.getLines() + ", deleted=" + this.isDeleted() + "}";
    }
}
