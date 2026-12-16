// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.PaperMethods;

import org.bukkit.block.Block;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;
import net.Zrips.CMILib.Version.Version;

public abstract class Environment
{
    protected AsyncChunks asyncChunksHandler;
    protected AsyncTeleport asyncTeleportHandler;
    protected ChunkIsGenerated isGeneratedHandler;
    protected BlockStateSnapshot blockStateSnapshotHandler;
    
    public Environment() {
        this.asyncChunksHandler = new AsyncChunksSync();
        this.asyncTeleportHandler = new AsyncTeleportSync();
        this.isGeneratedHandler = new ChunkIsGeneratedUnknown();
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            this.isGeneratedHandler = new ChunkIsGeneratedApiExists();
        }
        if (Version.isCurrentLower(Version.v1_12_R1)) {
            this.blockStateSnapshotHandler = new BlockStateSnapshotBeforeSnapshots();
        }
        else {
            this.blockStateSnapshotHandler = new BlockStateSnapshotNoOption();
        }
    }
    
    public abstract String getName();
    
    public CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen) {
        return this.asyncChunksHandler.getChunkAtAsync(world, x, z, gen);
    }
    
    public CompletableFuture<Boolean> teleport(final Entity entity, final Location location, final PlayerTeleportEvent.TeleportCause cause) {
        return this.asyncTeleportHandler.teleportAsync(entity, location, cause);
    }
    
    public boolean isChunkGenerated(final World world, final int x, final int z) {
        return this.isGeneratedHandler.isChunkGenerated(world, x, z);
    }
    
    public BlockStateSnapshotResult getBlockState(final Block block, final boolean useSnapshot) {
        return this.blockStateSnapshotHandler.getBlockState(block, useSnapshot);
    }
    
    public boolean isSpigot() {
        return false;
    }
    
    public boolean isPaper() {
        return false;
    }
}
