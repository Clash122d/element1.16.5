// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import java.util.ArrayList;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.regions.Region;
import java.util.function.Supplier;
import com.sk89q.worldedit.extent.Extent;

public class WorldCopyClipboard extends ReadOnlyClipboard
{
    private final boolean hasBiomes;
    private final boolean hasEntities;
    private Extent extent;
    private Supplier<Extent> supplier;
    
    public WorldCopyClipboard(final Supplier<Extent> supplier, final Region region) {
        this(supplier, region, true, false);
    }
    
    public WorldCopyClipboard(final Supplier<Extent> supplier, final Region region, final boolean hasEntities, final boolean hasBiomes) {
        super(region);
        this.hasBiomes = hasBiomes;
        this.hasEntities = hasEntities;
        this.supplier = supplier;
    }
    
    public Extent getExtent() {
        if (this.extent != null) {
            return this.extent;
        }
        this.extent = this.supplier.get();
        this.supplier = null;
        return this.extent;
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        return this.getExtent().getFullBlock(x, y, z);
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return this.getExtent().getBlock(x, y, z);
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        return this.getExtent().getBiomeType(x, y, z);
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.getExtent().getBiomeType(position.getX(), position.getY(), position.getZ());
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        if (!this.hasEntities) {
            return new ArrayList<Entity>();
        }
        return this.getExtent().getEntities(this.getRegion());
    }
    
    @Override
    public boolean hasBiomes() {
        return this.hasBiomes;
    }
}
