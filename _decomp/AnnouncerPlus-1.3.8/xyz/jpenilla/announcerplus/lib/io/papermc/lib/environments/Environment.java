// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.environments;

import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.inventoryholdersnapshot.InventoryHolderSnapshotResult;
import org.bukkit.inventory.Inventory;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.blockstatesnapshot.BlockStateSnapshotResult;
import org.bukkit.block.Block;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.inventoryholdersnapshot.InventoryHolderSnapshotNoOption;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.blockstatesnapshot.BlockStateSnapshotNoOption;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.inventoryholdersnapshot.InventoryHolderSnapshotBeforeSnapshots;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.blockstatesnapshot.BlockStateSnapshotBeforeSnapshots;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.chunkisgenerated.ChunkIsGeneratedApiExists;
import java.util.Locale;
import java.util.regex.Pattern;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.bedspawnlocation.BedSpawnLocationSync;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.chunkisgenerated.ChunkIsGeneratedUnknown;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncteleport.AsyncTeleportSync;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks.AsyncChunksSync;
import org.bukkit.Bukkit;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.bedspawnlocation.BedSpawnLocation;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.inventoryholdersnapshot.InventoryHolderSnapshot;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.blockstatesnapshot.BlockStateSnapshot;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.chunkisgenerated.ChunkIsGenerated;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncteleport.AsyncTeleport;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks.AsyncChunks;

public abstract class Environment
{
    private final int minecraftVersion;
    private final int minecraftPatchVersion;
    private final int minecraftPreReleaseVersion;
    private final int minecraftReleaseCandidateVersion;
    protected AsyncChunks asyncChunksHandler;
    protected AsyncTeleport asyncTeleportHandler;
    protected ChunkIsGenerated isGeneratedHandler;
    protected BlockStateSnapshot blockStateSnapshotHandler;
    protected InventoryHolderSnapshot inventoryHolderSnapshotHandler;
    protected BedSpawnLocation bedSpawnLocationHandler;
    
    public Environment() {
        this(Bukkit.getVersion());
    }
    
    Environment(final String bukkitVersion) {
        this.asyncChunksHandler = new AsyncChunksSync();
        this.asyncTeleportHandler = new AsyncTeleportSync();
        this.isGeneratedHandler = new ChunkIsGeneratedUnknown();
        this.bedSpawnLocationHandler = new BedSpawnLocationSync();
        final Pattern versionPattern = Pattern.compile("(?i)\\(MC: (\\d)\\.(\\d+)\\.?(\\d+?)?(?: (Pre-Release|Release Candidate) )?(\\d)?\\)");
        final Matcher matcher = versionPattern.matcher(bukkitVersion);
        int version = 0;
        int patchVersion = 0;
        int preReleaseVersion = -1;
        int releaseCandidateVersion = -1;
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
            if (matchResult.groupCount() >= 5) {
                try {
                    final int ver = Integer.parseInt(matcher.group(5));
                    if (matcher.group(4).toLowerCase(Locale.ENGLISH).contains("pre")) {
                        preReleaseVersion = ver;
                    }
                    else {
                        releaseCandidateVersion = ver;
                    }
                }
                catch (final Exception ex3) {}
            }
        }
        this.minecraftVersion = version;
        this.minecraftPatchVersion = patchVersion;
        this.minecraftPreReleaseVersion = preReleaseVersion;
        this.minecraftReleaseCandidateVersion = releaseCandidateVersion;
        if (this.isVersion(13, 1)) {
            this.isGeneratedHandler = new ChunkIsGeneratedApiExists();
        }
        if (!this.isVersion(12)) {
            this.blockStateSnapshotHandler = new BlockStateSnapshotBeforeSnapshots();
            this.inventoryHolderSnapshotHandler = new InventoryHolderSnapshotBeforeSnapshots();
        }
        else {
            this.blockStateSnapshotHandler = new BlockStateSnapshotNoOption();
            this.inventoryHolderSnapshotHandler = new InventoryHolderSnapshotNoOption();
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
    
    public InventoryHolderSnapshotResult getHolder(final Inventory inventory, final boolean useSnapshot) {
        return this.inventoryHolderSnapshotHandler.getHolder(inventory, useSnapshot);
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
    
    public int getMinecraftReleaseCandidateVersion() {
        return this.minecraftReleaseCandidateVersion;
    }
    
    public boolean isSpigot() {
        return false;
    }
    
    public boolean isPaper() {
        return false;
    }
}
