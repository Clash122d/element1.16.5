// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.paperlib.environments;

import org.bukkit.entity.Player;
import com.sk89q.worldedit.bukkit.paperlib.features.blockstatesnapshot.BlockStateSnapshotResult;
import org.bukkit.block.Block;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import com.sk89q.worldedit.bukkit.paperlib.features.blockstatesnapshot.BlockStateSnapshotNoOption;
import com.sk89q.worldedit.bukkit.paperlib.features.blockstatesnapshot.BlockStateSnapshotBeforeSnapshots;
import com.sk89q.worldedit.bukkit.paperlib.features.chunkisgenerated.ChunkIsGeneratedApiExists;
import org.bukkit.Bukkit;
import java.util.regex.Pattern;
import com.sk89q.worldedit.bukkit.paperlib.features.bedspawnlocation.BedSpawnLocationSync;
import com.sk89q.worldedit.bukkit.paperlib.features.chunkisgenerated.ChunkIsGeneratedUnknown;
import com.sk89q.worldedit.bukkit.paperlib.features.asyncteleport.AsyncTeleportSync;
import com.sk89q.worldedit.bukkit.paperlib.features.asyncchunks.AsyncChunksSync;
import com.sk89q.worldedit.bukkit.paperlib.features.bedspawnlocation.BedSpawnLocation;
import com.sk89q.worldedit.bukkit.paperlib.features.blockstatesnapshot.BlockStateSnapshot;
import com.sk89q.worldedit.bukkit.paperlib.features.chunkisgenerated.ChunkIsGenerated;
import com.sk89q.worldedit.bukkit.paperlib.features.asyncteleport.AsyncTeleport;
import com.sk89q.worldedit.bukkit.paperlib.features.asyncchunks.AsyncChunks;

public abstract class Environment
{
    private final int minecraftVersion;
    private final int minecraftPatchVersion;
    private final int minecraftPreReleaseVersion;
    protected AsyncChunks asyncChunksHandler;
    protected AsyncTeleport asyncTeleportHandler;
    protected ChunkIsGenerated isGeneratedHandler;
    protected BlockStateSnapshot blockStateSnapshotHandler;
    protected BedSpawnLocation bedSpawnLocationHandler;
    
    public Environment() {
        this.asyncChunksHandler = new AsyncChunksSync();
        this.asyncTeleportHandler = new AsyncTeleportSync();
        this.isGeneratedHandler = new ChunkIsGeneratedUnknown();
        this.bedSpawnLocationHandler = new BedSpawnLocationSync();
        final Pattern versionPattern = Pattern.compile("(?i)\\(MC: (\\d)\\.(\\d+)\\.?(\\d+?)?(?: Pre-Release )?(\\d)?\\)");
        final Matcher matcher = versionPattern.matcher(Bukkit.getVersion());
        int version = 0;
        int patchVersion = 0;
        int preReleaseVersion = 0;
        if (matcher.find()) {
            final MatchResult matchResult = matcher.toMatchResult();
            try {
                version = Integer.parseInt(matchResult.group(2), 10);
            }
            catch (final Exception ex) {}
            if (matchResult.groupCount() >= 3) {
                try {
                    patchVersion = Integer.parseInt(matchResult.group(3), 10);
                }
                catch (final Exception ex2) {}
            }
            if (matchResult.groupCount() >= 4) {
                try {
                    preReleaseVersion = Integer.parseInt(matcher.group(4));
                }
                catch (final Exception ex3) {}
            }
        }
        this.minecraftVersion = version;
        this.minecraftPatchVersion = patchVersion;
        this.minecraftPreReleaseVersion = preReleaseVersion;
        if (this.isVersion(13, 1)) {
            this.isGeneratedHandler = new ChunkIsGeneratedApiExists();
        }
        if (!this.isVersion(12)) {
            this.blockStateSnapshotHandler = new BlockStateSnapshotBeforeSnapshots();
        }
        else {
            this.blockStateSnapshotHandler = new BlockStateSnapshotNoOption();
        }
    }
    
    public abstract String getName();
    
    public CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen) {
        return this.asyncChunksHandler.getChunkAtAsync(world, x, z, gen, false);
    }
    
    public CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen, final boolean isUrgent) {
        return this.asyncChunksHandler.getChunkAtAsync(world, x, z, gen, isUrgent);
    }
    
    public CompletableFuture<Chunk> getChunkAtAsyncUrgently(final World world, final int x, final int z, final boolean gen) {
        return this.asyncChunksHandler.getChunkAtAsync(world, x, z, gen, true);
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
    
    public CompletableFuture<Location> getBedSpawnLocationAsync(final Player player, final boolean isUrgent) {
        return this.bedSpawnLocationHandler.getBedSpawnLocationAsync(player, isUrgent);
    }
    
    public boolean isVersion(final int minor) {
        return this.isVersion(minor, 0);
    }
    
    public boolean isVersion(final int minor, final int patch) {
        return this.minecraftVersion > minor || (this.minecraftVersion >= minor && this.minecraftPatchVersion >= patch);
    }
    
    public int getMinecraftVersion() {
        return this.minecraftVersion;
    }
    
    public int getMinecraftPatchVersion() {
        return this.minecraftPatchVersion;
    }
    
    public int getMinecraftPreReleaseVersion() {
        return this.minecraftPreReleaseVersion;
    }
    
    public boolean isSpigot() {
        return false;
    }
    
    public boolean isPaper() {
        return false;
    }
}
