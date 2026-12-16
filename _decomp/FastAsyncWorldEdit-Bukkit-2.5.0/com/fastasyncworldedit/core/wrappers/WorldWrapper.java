// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.wrappers;

import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.UUID;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.fastasyncworldedit.core.queue.implementation.packet.ChunkPacket;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.regions.Region;
import java.util.Collection;
import com.fastasyncworldedit.core.util.task.RunnableVal;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.weather.WeatherType;
import javax.annotation.Nullable;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.AbstractWorld;

public class WorldWrapper extends AbstractWorld
{
    private final World parent;
    
    private WorldWrapper(final World parent) {
        this.parent = parent;
    }
    
    public static WorldWrapper wrap(final World world) {
        if (world == null) {
            return null;
        }
        if (world instanceof final WorldWrapper worldWrapper) {
            return worldWrapper;
        }
        return new WorldWrapper(world);
    }
    
    public static World unwrap(final World world) {
        if (world instanceof final WorldWrapper worldWrapper) {
            return unwrap(worldWrapper.getParent());
        }
        if (world instanceof final EditSession editSession) {
            return unwrap(editSession.getWorld());
        }
        return world;
    }
    
    public static World unwrap(final Extent extent) {
        if (extent.isWorld()) {
            if (extent instanceof final World world) {
                return unwrap(world);
            }
            if (extent instanceof AbstractDelegateExtent) {
                return unwrap(new ExtentTraverser(extent).find(World.class).get());
            }
        }
        return null;
    }
    
    public World getParent() {
        return (this.parent instanceof WorldWrapper) ? ((WorldWrapper)this.parent).getParent() : this.parent;
    }
    
    @Override
    public boolean useItem(final BlockVector3 position, final BaseItem item, final Direction face) {
        return this.parent.useItem(position, item, face);
    }
    
    @Override
    public int getMaxY() {
        return this.parent.getMaxY();
    }
    
    @Override
    public int getMinY() {
        return this.parent.getMinY();
    }
    
    @Override
    public Mask createLiquidMask() {
        return this.parent.createLiquidMask();
    }
    
    @Override
    public void dropItem(final Vector3 pt, final BaseItemStack item, final int times) {
        this.parent.dropItem(pt, item, times);
    }
    
    @Override
    public void checkLoadedChunk(final BlockVector3 pt) {
        this.parent.checkLoadedChunk(pt);
    }
    
    @Override
    public void fixAfterFastMode(final Iterable<BlockVector2> chunks) {
        this.parent.fixAfterFastMode(chunks);
    }
    
    @Override
    public void fixLighting(final Iterable<BlockVector2> chunks) {
        this.parent.fixLighting(chunks);
    }
    
    @Override
    public boolean playEffect(final Vector3 position, final int type, final int data) {
        return this.parent.playEffect(position, type, data);
    }
    
    @Override
    public boolean playBlockBreakEffect(final Vector3 position, final BlockType type) {
        return this.parent.playBlockBreakEffect(position, type);
    }
    
    @Override
    public boolean queueBlockBreakEffect(final Platform server, final BlockVector3 position, final BlockType blockType, final double priority) {
        return this.parent.queueBlockBreakEffect(server, position, blockType, priority);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.parent.getMinimumPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.parent.getMaximumPoint();
    }
    
    @Nullable
    @Override
    public Operation commit() {
        return this.parent.commit();
    }
    
    @Override
    public WeatherType getWeather() {
        return null;
    }
    
    @Override
    public long getRemainingWeatherDuration() {
        return this.parent.getRemainingWeatherDuration();
    }
    
    @Override
    public void setWeather(final WeatherType weatherType) {
        this.parent.setWeather(weatherType);
    }
    
    @Override
    public void setWeather(final WeatherType weatherType, final long duration) {
        this.parent.setWeather(weatherType, duration);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return this.parent.setBlock(x, y, z, block);
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        return this.parent.setTile(x, y, z, tile);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return this.parent.setBiome(x, y, z, biome);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.parent.setBiome(position, biome);
    }
    
    @Override
    public String getName() {
        return this.parent.getName();
    }
    
    @Override
    public String getNameUnsafe() {
        return this.parent.getNameUnsafe();
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block, final boolean notifyAndLight) throws WorldEditException {
        return this.parent.setBlock(position, block, notifyAndLight);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block, final SideEffectSet sideEffects) throws WorldEditException {
        return this.parent.setBlock(position, block, sideEffects);
    }
    
    @Override
    public boolean notifyAndLightBlock(final BlockVector3 position, final BlockState previousType) throws WorldEditException {
        return this.parent.notifyAndLightBlock(position, previousType);
    }
    
    @Override
    public Set<SideEffect> applySideEffects(final BlockVector3 position, final BlockState previousType, final SideEffectSet sideEffectSet) throws WorldEditException {
        return this.parent.applySideEffects(position, previousType, sideEffectSet);
    }
    
    @Override
    public int getBlockLightLevel(final BlockVector3 position) {
        return this.parent.getBlockLightLevel(position);
    }
    
    @Override
    public boolean clearContainerBlockContents(final BlockVector3 position) {
        return this.parent.clearContainerBlockContents(position);
    }
    
    @Override
    public void dropItem(final Vector3 position, final BaseItemStack item) {
        this.parent.dropItem(position, item);
    }
    
    @Override
    public void simulateBlockMine(final BlockVector3 pt) {
        TaskManager.taskManager().sync((RunnableVal<Object>)new RunnableVal<Object>() {
            @Override
            public void run(final Object value) {
                WorldWrapper.this.parent.simulateBlockMine(pt);
            }
        });
    }
    
    @Override
    public Collection<BaseItemStack> getBlockDrops(final BlockVector3 position) {
        return TaskManager.taskManager().sync(() -> this.parent.getBlockDrops(position));
    }
    
    @Override
    public boolean regenerate(final Region region, final EditSession session) {
        return this.parent.regenerate(region, session);
    }
    
    @Override
    public boolean regenerate(final Region region, final Extent extent, final RegenOptions options) {
        return this.parent.regenerate(region, extent, options);
    }
    
    @Override
    public boolean generateTree(final TreeGenerator.TreeType type, final EditSession editSession, final BlockVector3 position) throws MaxChangedBlocksException {
        try {
            return this.parent.generateTree(type, editSession, position);
        }
        catch (final MaxChangedBlocksException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public BlockVector3 getSpawnPosition() {
        return this.parent.getSpawnPosition();
    }
    
    @Override
    public void refreshChunk(final int chunkX, final int chunkZ) {
        this.parent.refreshChunk(chunkX, chunkZ);
    }
    
    @Override
    public IChunkGet get(final int x, final int z) {
        return this.parent.get(x, z);
    }
    
    @Override
    public void sendFakeChunk(@Nullable final Player player, final ChunkPacket packet) {
        this.parent.sendFakeChunk(player, packet);
    }
    
    @Override
    public int hashCode() {
        return this.parent.hashCode();
    }
    
    @Override
    public boolean equals(final Object other) {
        return this.parent.equals(other);
    }
    
    @Override
    public List<? extends Entity> getEntities(final Region region) {
        return this.parent.getEntities(region);
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        return this.parent.getEntities();
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        return this.parent.createEntity(location, entity);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        return this.parent.createEntity(location, entity, uuid);
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        return this.parent.getBlock(position);
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return this.parent.getFullBlock(position);
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.parent.getBiome(position);
    }
    
    @Override
    public void flush() {
        this.parent.flush();
    }
}
