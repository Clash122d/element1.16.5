// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.fastasyncworldedit.core.extent.HistoryExtent;
import com.fastasyncworldedit.core.history.changeset.AbstractChangeSet;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.sk89q.worldedit.extent.buffer.ForgetfulExtentBuffer;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.core.extent.NullExtent;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.sk89q.worldedit.function.operation.OperationQueue;
import com.sk89q.worldedit.function.operation.Operation;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import org.apache.logging.log4j.Logger;

public class AbstractDelegateExtent implements Extent
{
    private static final Logger LOGGER;
    public Extent extent;
    
    public AbstractDelegateExtent(final Extent extent) {
        Preconditions.checkNotNull((Object)extent);
        this.extent = extent;
    }
    
    public Extent getExtent() {
        return this.extent;
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        return this.extent.getBlock(position.getX(), position.getY(), position.getZ());
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return this.extent.getBlock(x, y, z);
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return this.extent.getFullBlock(position.getX(), position.getY(), position.getZ());
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        return this.extent.getFullBlock(x, y, z);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.extent.getMinimumPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.extent.getMaximumPoint();
    }
    
    @Override
    public List<? extends Entity> getEntities(final Region region) {
        return this.extent.getEntities(region);
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        return this.extent.getEntities();
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        return this.extent.createEntity(location, entity);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        return this.extent.createEntity(location, entity, uuid);
    }
    
    @Nullable
    @Override
    public Operation commit() {
        final Operation ours = this.commitBefore();
        Operation other = null;
        if (this.extent != this) {
            other = this.extent.commit();
        }
        if (ours != null && other != null) {
            return new OperationQueue(new Operation[] { ours, other });
        }
        if (ours != null) {
            return ours;
        }
        return other;
    }
    
    @Override
    public boolean cancel() {
        final ExtentTraverser<Extent> traverser = new ExtentTraverser<Extent>(this);
        final NullExtent nullExtent = new NullExtent(this.getExtent(), FaweCache.MANUAL);
        final ExtentTraverser<Extent> next = traverser.next();
        if (next != null) {
            final Extent child = next.get();
            if (child instanceof NullExtent) {
                return true;
            }
            traverser.setNext(nullExtent);
            child.cancel();
        }
        this.addProcessor(nullExtent);
        this.addPostProcessor(nullExtent);
        return true;
    }
    
    @Override
    public void removeEntity(final int x, final int y, final int z, final UUID uuid) {
        this.extent.removeEntity(x, y, z, uuid);
    }
    
    @Override
    public boolean isQueueEnabled() {
        return this.extent.isQueueEnabled();
    }
    
    @Override
    public void enableQueue() {
        try {
            this.extent.enableQueue();
        }
        catch (final FaweException enableQueue) {
            new ExtentTraverser<ForgetfulExtentBuffer>((ForgetfulExtentBuffer)this).setNext(new ForgetfulExtentBuffer(this.extent));
        }
    }
    
    @Override
    public void disableQueue() {
        try {
            if (!(this.extent instanceof ForgetfulExtentBuffer)) {
                this.extent.disableQueue();
            }
        }
        catch (final FaweException ex) {}
        if (this.extent instanceof final AbstractDelegateExtent abstractDelegateExtent) {
            final Extent next = abstractDelegateExtent.getExtent();
            new ExtentTraverser<Extent>(this).setNext(next);
        }
        else {
            AbstractDelegateExtent.LOGGER.error("Cannot disable queue");
        }
    }
    
    @Override
    public int getMaxY() {
        return this.extent.getMaxY();
    }
    
    @Override
    public int getMinY() {
        return this.extent.getMinY();
    }
    
    @Override
    public boolean relight(final int x, final int y, final int z) {
        return this.extent.relight(x, y, z);
    }
    
    @Override
    public boolean relightBlock(final int x, final int y, final int z) {
        return this.extent.relightBlock(x, y, z);
    }
    
    @Override
    public boolean relightSky(final int x, final int y, final int z) {
        return this.extent.relightSky(x, y, z);
    }
    
    @Override
    public Extent addProcessor(final IBatchProcessor processor) {
        if (Settings.settings().EXPERIMENTAL.OTHER) {
            AbstractDelegateExtent.LOGGER.info("addProcessor Info: \t " + processor.getClass().getName());
            AbstractDelegateExtent.LOGGER.info("The following is not an error or a crash:");
            final StackTraceElement[] stackTrace2;
            final StackTraceElement[] stackTrace = stackTrace2 = Thread.currentThread().getStackTrace();
            for (final StackTraceElement stackTraceElement : stackTrace2) {
                AbstractDelegateExtent.LOGGER.info(stackTraceElement.toString());
            }
        }
        final Extent result = this.extent.addProcessor(processor);
        if (result != this.extent) {
            new ExtentTraverser<Extent>(this).setNext(result);
        }
        return this;
    }
    
    @Override
    public Extent addPostProcessor(final IBatchProcessor processor) {
        if (Settings.settings().EXPERIMENTAL.OTHER) {
            AbstractDelegateExtent.LOGGER.info("addPostProcessor Info: \t " + processor.getClass().getName());
            AbstractDelegateExtent.LOGGER.info("The following is not an error or a crash:");
            final StackTraceElement[] stackTrace2;
            final StackTraceElement[] stackTrace = stackTrace2 = Thread.currentThread().getStackTrace();
            for (final StackTraceElement stackTraceElement : stackTrace2) {
                AbstractDelegateExtent.LOGGER.info(stackTraceElement.toString());
            }
        }
        final Extent result = this.extent.addPostProcessor(processor);
        if (result != this.extent) {
            new ExtentTraverser<Extent>(this).setNext(result);
        }
        return this;
    }
    
    @Override
    public Extent disableHistory() {
        final Extent result = this.extent.disableHistory();
        if (result != this.extent) {
            new ExtentTraverser<Extent>(this).setNext(result);
        }
        return this;
    }
    
    protected Operation commitBefore() {
        return null;
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        return this.extent.getBiomeType(x, y, z);
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.extent.getBiome(position);
    }
    
    @Override
    public int getEmittedLight(final int x, final int y, final int z) {
        return this.extent.getEmittedLight(x, y, z);
    }
    
    @Override
    public int getSkyLight(final int x, final int y, final int z) {
        return this.extent.getSkyLight(x, y, z);
    }
    
    @Override
    public int getBrightness(final int x, final int y, final int z) {
        return this.extent.getBrightness(x, y, z);
    }
    
    public void setChangeSet(final AbstractChangeSet changeSet) {
        if (this.extent instanceof final HistoryExtent history) {
            if (changeSet == null) {
                new ExtentTraverser<Extent>(this).setNext(history.getExtent());
            }
            else {
                history.setChangeSet(changeSet);
            }
        }
        else if (this.extent instanceof final AbstractDelegateExtent abstractDelegateExtent) {
            abstractDelegateExtent.setChangeSet(changeSet);
        }
        else if (changeSet != null) {
            new ExtentTraverser<HistoryExtent>((HistoryExtent)this).setNext(new HistoryExtent(this.extent, changeSet));
        }
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 position, final T block) throws WorldEditException {
        return this.extent.setBlock(position.getX(), position.getY(), position.getZ(), block);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return this.extent.setBlock(x, y, z, block);
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        return this.setBlock(x, y, z, this.getBlock(x, y, z).toBaseBlock(tile));
    }
    
    @Override
    public boolean fullySupports3DBiomes() {
        return this.extent.fullySupports3DBiomes();
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return this.extent.setBiome(x, y, z, biome);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.extent.setBiome(position.getX(), position.getY(), position.getZ(), biome);
    }
    
    @Override
    public void setBlockLight(final int x, final int y, final int z, final int value) {
        this.extent.setSkyLight(x, y, z, value);
    }
    
    @Override
    public void setSkyLight(final int x, final int y, final int z, final int value) {
        this.extent.setSkyLight(x, y, z, value);
    }
    
    @Override
    public String toString() {
        return super.toString() + ":" + ((this.extent == this) ? "" : this.extent.toString());
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
