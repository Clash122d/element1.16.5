// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.PaperMethods;

import org.bukkit.block.Block;
import org.bukkit.World;
import org.bukkit.Chunk;
import org.bukkit.event.player.PlayerTeleportEvent;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;
import javax.annotation.Nonnull;
import org.bukkit.entity.Entity;
import net.Zrips.CMILib.Version.Version;

public class PaperLib
{
    private static Environment ENVIRONMENT;
    
    private static Environment initialize() {
        switch (Version.getPlatform()) {
            case paper: {
                return new PaperEnvironment();
            }
            case spigot: {
                return new SpigotEnvironment();
            }
            default: {
                return new CraftBukkitEnvironment();
            }
        }
    }
    
    @Nonnull
    public static CompletableFuture<Boolean> teleportAsync(@Nonnull final Entity entity, @Nonnull final Location location) {
        return PaperLib.ENVIRONMENT.teleport(entity, location, PlayerTeleportEvent.TeleportCause.PLUGIN);
    }
    
    @Nonnull
    public static CompletableFuture<Boolean> teleportAsync(@Nonnull final Entity entity, @Nonnull final Location location, final PlayerTeleportEvent.TeleportCause cause) {
        return PaperLib.ENVIRONMENT.teleport(entity, location, cause);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final Location loc) {
        return getChunkAtAsync(loc.getWorld(), loc.getBlockX() >> 4, loc.getBlockZ() >> 4, true);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final Location loc, final boolean gen) {
        return getChunkAtAsync(loc.getWorld(), loc.getBlockX() >> 4, loc.getBlockZ() >> 4, gen);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final World world, final int x, final int z) {
        return getChunkAtAsync(world, x, z, true);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final World world, final int x, final int z, final boolean gen) {
        return PaperLib.ENVIRONMENT.getChunkAtAsync(world, x, z, gen);
    }
    
    public static boolean isChunkGenerated(@Nonnull final Location loc) {
        return isChunkGenerated(loc.getWorld(), loc.getBlockX() >> 4, loc.getBlockZ() >> 4);
    }
    
    public static boolean isChunkGenerated(@Nonnull final World world, final int x, final int z) {
        return PaperLib.ENVIRONMENT.isChunkGenerated(world, x, z);
    }
    
    @Nonnull
    public static BlockStateSnapshotResult getBlockState(@Nonnull final Block block, final boolean useSnapshot) {
        return PaperLib.ENVIRONMENT.getBlockState(block, useSnapshot);
    }
    
    static {
        PaperLib.ENVIRONMENT = initialize();
    }
}
