// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import javax.annotation.Nullable;
import com.sk89q.worldedit.function.operation.Operation;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.jnbt.CompoundTag;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;

public interface OutputExtent
{
    @Deprecated
    default <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 position, final T block) throws WorldEditException {
        return this.setBlock(position.getX(), position.getY(), position.getZ(), block);
    }
    
    default <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        return this.setBlock(MutableBlockVector3.get(x, y, z), block);
    }
    
    boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException;
    
    default boolean fullySupports3DBiomes() {
        return true;
    }
    
    @Deprecated
    default boolean setBiome(final BlockVector2 position, final BiomeType biome) {
        boolean result = false;
        final int minY = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY();
        for (int maxY = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY(), y = minY; y < maxY; ++y) {
            result |= this.setBiome(position.toBlockVector3().mutY(y), biome);
        }
        return result;
    }
    
    @NonAbstractForCompatibility(delegateName = "setBiome", delegateParams = { int.class, int.class, int.class, BiomeType.class })
    default boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        DeprecationUtil.checkDelegatingOverride(this.getClass());
        return this.setBiome(MutableBlockVector3.get(x, y, z), biome);
    }
    
    @NonAbstractForCompatibility(delegateName = "setBiome", delegateParams = { BlockVector3.class, BiomeType.class })
    default boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        DeprecationUtil.checkDelegatingOverride(this.getClass());
        return this.setBiome(position.toBlockVector2(), biome);
    }
    
    default void setBlockLight(final BlockVector3 position, final int value) {
        this.setBlockLight(position.getX(), position.getY(), position.getZ(), value);
    }
    
    default void setBlockLight(final int x, final int y, final int z, final int value) {
    }
    
    default void setSkyLight(final BlockVector3 position, final int value) {
        this.setSkyLight(position.getX(), position.getY(), position.getZ(), value);
    }
    
    default void setSkyLight(final int x, final int y, final int z, final int value) {
    }
    
    default void setHeightMap(final HeightMapType type, final int[] heightMap) {
    }
    
    @Nullable
    Operation commit();
}
