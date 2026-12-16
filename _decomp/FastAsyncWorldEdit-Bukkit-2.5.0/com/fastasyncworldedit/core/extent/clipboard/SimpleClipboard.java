// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.clipboard.Clipboard;

public abstract class SimpleClipboard implements Clipboard
{
    protected BlockVector3 offset;
    private final BlockVector3 size;
    private final int area;
    private final int volume;
    private BlockVector3 origin;
    
    SimpleClipboard(final BlockVector3 dimensions, final BlockVector3 offset) {
        this.size = dimensions;
        this.offset = offset;
        final long longVolume = this.getWidth() * (long)this.getHeight() * this.getLength();
        if (longVolume >= 2147483647L) {
            throw new IllegalArgumentException("Dimensions are too large for this clipboard format.");
        }
        this.area = this.getWidth() * this.getLength();
        this.volume = (int)longVolume;
        this.origin = BlockVector3.ZERO;
    }
    
    SimpleClipboard(final Region region) {
        this(region.getDimensions(), region.getMinimumPoint());
    }
    
    protected void setOffset(final BlockVector3 offset) {
        this.offset = offset;
    }
    
    @Override
    public BlockVector3 getOrigin() {
        return this.origin;
    }
    
    @Override
    public void setOrigin(final BlockVector3 origin) {
        this.origin = origin;
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.size.subtract(BlockVector3.ONE);
    }
    
    @Override
    public Region getRegion() {
        return new CuboidRegion(null, BlockVector3.ZERO, BlockVector3.at(this.getWidth() - 1, this.getHeight() - 1, this.getLength() - 1), false);
    }
    
    @Override
    public final BlockVector3 getDimensions() {
        return this.size;
    }
    
    @Override
    public final int getWidth() {
        return this.size.getBlockX();
    }
    
    @Override
    public final int getHeight() {
        return this.size.getBlockY();
    }
    
    @Override
    public final int getLength() {
        return this.size.getBlockZ();
    }
    
    @Override
    public int getArea() {
        return this.area;
    }
    
    @Override
    public int getVolume() {
        return this.volume;
    }
}
