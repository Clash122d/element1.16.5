// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;

public class PositionTransformExtent extends ResettableExtent
{
    private transient MutableBlockVector3 mutable;
    private transient BlockVector3 min;
    private Transform transform;
    
    public PositionTransformExtent(final Extent parent, final Transform transform) {
        super(parent);
        this.mutable = new MutableBlockVector3();
        this.transform = transform;
    }
    
    @Override
    public ResettableExtent setExtent(final Extent extent) {
        this.mutable = new MutableBlockVector3();
        this.min = null;
        return super.setExtent(extent);
    }
    
    public void setOrigin(final BlockVector3 pos) {
        this.min = pos;
    }
    
    private BlockVector3 getPos(final BlockVector3 pos) {
        if (this.min == null) {
            this.min = pos;
        }
        this.mutable.mutX(pos.getX() - this.min.getX());
        this.mutable.mutY(pos.getY() - this.min.getY());
        this.mutable.mutZ(pos.getZ() - this.min.getZ());
        final MutableVector3 tmp = new MutableVector3(this.transform.apply(this.mutable.toVector3()));
        return this.min.add(tmp.roundHalfUp().toBlockPoint());
    }
    
    private BlockVector3 getPos(final int x, final int y, final int z) {
        if (this.min == null) {
            this.min = BlockVector3.at(x, y, z);
        }
        this.mutable.mutX(x - this.min.getX());
        this.mutable.mutY(y - this.min.getY());
        this.mutable.mutZ(z - this.min.getZ());
        final MutableVector3 tmp = new MutableVector3(this.transform.apply(this.mutable.toVector3()));
        return this.min.add(tmp.roundHalfUp().toBlockPoint());
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return super.getBlock(this.getPos(x, y, z));
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        return super.getBlock(this.getPos(position));
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return super.getFullBlock(this.getPos(position));
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        this.mutable.mutX(position.getBlockX());
        this.mutable.mutZ(position.getBlockZ());
        this.mutable.mutY(position.getBlockY());
        return super.getBiome(this.getPos(this.mutable.getX(), this.mutable.getY(), this.mutable.getZ()));
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        return this.setBlock(this.getPos(x, y, z), block);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        return super.setBlock(this.getPos(location), block);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        this.mutable.mutX(position.getBlockX());
        this.mutable.mutZ(position.getBlockZ());
        this.mutable.mutY(position.getBlockY());
        return super.setBiome(this.getPos(this.mutable.getX(), this.mutable.getY(), this.mutable.getZ()), biome);
    }
    
    public void setTransform(final Transform transform) {
        this.transform = transform;
    }
}
