// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions.plotsquared;

import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.util.SideEffectSet;
import com.plotsquared.core.queue.LightingMode;
import com.plotsquared.core.queue.subscriber.ProgressSubscriber;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import com.sk89q.worldedit.regions.CuboidRegion;
import java.util.Set;
import java.util.List;
import com.sk89q.worldedit.entity.Entity;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.plotsquared.core.queue.QueueCoordinator;

public class FaweQueueCoordinator extends QueueCoordinator
{
    public final IQueueExtent<IQueueChunk> instance;
    private final World world;
    private final BlockVector3 mutable;
    private boolean setbiome;
    
    public FaweQueueCoordinator(final World world) {
        super(world);
        this.mutable = new MutableBlockVector3();
        this.setbiome = false;
        this.world = world;
        this.instance = Fawe.instance().getQueueHandler().getQueue(world);
        Fawe.instance().getQueueHandler().unCache();
    }
    
    public int size() {
        return this.instance.isEmpty() ? 0 : 1;
    }
    
    public void setModified(final long l) {
    }
    
    public boolean setBlock(final int x, final int y, final int z, final BlockState id) {
        return this.instance.setBlock(x, y, z, id);
    }
    
    public boolean setBlock(final int x, final int y, final int z, final Pattern pattern) {
        this.mutable.setComponents(x, y, z);
        return pattern.apply(this.instance, this.mutable, this.mutable);
    }
    
    public boolean setBlock(final int x, final int y, final int z, final BaseBlock id) {
        return this.instance.setBlock(x, y, z, id);
    }
    
    public BlockState getBlock(final int x, final int y, final int z) {
        return this.instance.getBlock(x, y, z);
    }
    
    public boolean setBiome(final int x, final int z, final BiomeType biomeType) {
        this.setbiome = true;
        return this.instance.setBiome(BlockVector2.at(x, z), biomeType);
    }
    
    public boolean setBiome(final int x, final int y, final int z, @Nonnull final BiomeType biome) {
        return false;
    }
    
    public boolean isSettingBiomes() {
        return false;
    }
    
    public void setBiomesEnabled(final boolean enabled) {
    }
    
    public boolean setEntity(@Nonnull final Entity entity) {
        return false;
    }
    
    @Nonnull
    public List<BlockVector2> getReadChunks() {
        return null;
    }
    
    public void addReadChunks(@Nonnull final Set<BlockVector2> readChunks) {
    }
    
    public void addReadChunk(@Nonnull final BlockVector2 chunk) {
    }
    
    public boolean isUnloadAfter() {
        return false;
    }
    
    public void setUnloadAfter(final boolean unloadAfter) {
    }
    
    @Nullable
    public CuboidRegion getRegenRegion() {
        return null;
    }
    
    public void setRegenRegion(@Nonnull final CuboidRegion regenRegion) {
    }
    
    public boolean enqueue() {
        final boolean val = super.enqueue();
        this.instance.enableQueue();
        return val;
    }
    
    public void start() {
    }
    
    public void cancel() {
    }
    
    public Runnable getCompleteTask() {
        return null;
    }
    
    public void setCompleteTask(@Nullable final Runnable whenDone) {
    }
    
    @Nullable
    public Consumer<BlockVector2> getChunkConsumer() {
        return null;
    }
    
    public void setChunkConsumer(@Nonnull final Consumer<BlockVector2> consumer) {
    }
    
    public void addProgressSubscriber(@Nonnull final ProgressSubscriber progressSubscriber) {
    }
    
    @Nonnull
    public LightingMode getLightingMode() {
        return null;
    }
    
    public void setLightingMode(@Nullable final LightingMode mode) {
    }
    
    @Nullable
    public SideEffectSet getSideEffectSet() {
        return null;
    }
    
    public void setSideEffectSet(@Nullable final SideEffectSet sideEffectSet) {
    }
    
    public void regenChunk(final int x, final int z) {
        this.instance.regenerateChunk(x, z, null, null);
    }
    
    @Nullable
    public World getWorld() {
        return this.world;
    }
    
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tag) {
        this.instance.setTile(x, y, z, (CompoundTag)FaweCache.INSTANCE.asTag(tag));
        return true;
    }
    
    public boolean isSettingTiles() {
        return false;
    }
}
