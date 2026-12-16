// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.sk89q.worldedit.extent.transform.BlockTransformExtent;

public class TransformExtent extends BlockTransformExtent
{
    private final MutableVector3 mutable1;
    private final MutableBlockVector3 mutable2;
    private BlockVector3 min;
    
    public TransformExtent(final Extent parent) {
        super(parent);
        this.mutable1 = new MutableVector3();
        this.mutable2 = new MutableBlockVector3();
    }
    
    @Override
    public ResettableExtent setExtent(final Extent extent) {
        this.min = null;
        return super.setExtent(extent);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        final BlockVector3 pos1 = this.getPos(super.getMinimumPoint());
        final BlockVector3 pos2 = this.getPos(super.getMaximumPoint());
        return pos1.getMinimum(pos2);
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        final BlockVector3 pos1 = this.getPos(super.getMinimumPoint());
        final BlockVector3 pos2 = this.getPos(super.getMaximumPoint());
        return pos1.getMaximum(pos2);
    }
    
    public void setOrigin(final BlockVector3 pos) {
        this.min = pos;
    }
    
    public BlockVector3 getPos(final BlockVector3 pos) {
        if (this.min == null) {
            this.min = pos;
        }
        this.mutable1.mutX(pos.getX() - this.min.getX());
        this.mutable1.mutY(pos.getY() - this.min.getY());
        this.mutable1.mutZ(pos.getZ() - this.min.getZ());
        final Vector3 tmp = this.getTransform().apply(this.mutable1);
        this.mutable2.mutX(tmp.getX() + this.min.getX());
        this.mutable2.mutY(tmp.getY() + this.min.getY());
        this.mutable2.mutZ(tmp.getZ() + this.min.getZ());
        return this.mutable2;
    }
    
    public BlockVector3 getPos(final int x, final int y, final int z) {
        if (this.min == null) {
            this.min = BlockVector3.at(x, y, z);
        }
        this.mutable1.mutX(x - this.min.getX());
        this.mutable1.mutY(y - this.min.getY());
        this.mutable1.mutZ(z - this.min.getZ());
        final Vector3 tmp = this.getTransform().apply(this.mutable1);
        this.mutable2.mutX(tmp.getX() + this.min.getX());
        this.mutable2.mutY(tmp.getY() + this.min.getY());
        this.mutable2.mutZ(tmp.getZ() + this.min.getZ());
        return tmp.toBlockPoint();
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        final BlockVector3 p = this.getPos(x, y, z);
        return this.transform(super.getBlock(p.getX(), p.getY(), p.getZ()));
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return this.transform(super.getFullBlock(this.getPos(position)));
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        final BlockVector3 p = this.getPos(x, y, z);
        return super.getBiomeType(p.getX(), y, p.getZ());
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return super.setBlock(this.getPos(x, y, z), this.transformInverse(block));
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        return super.setBlock(this.getPos(location), this.transformInverse(block));
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        final BlockVector3 p = this.getPos(x, y, z);
        return super.setBiome(p.getX(), p.getY(), p.getZ(), biome);
    }
}
