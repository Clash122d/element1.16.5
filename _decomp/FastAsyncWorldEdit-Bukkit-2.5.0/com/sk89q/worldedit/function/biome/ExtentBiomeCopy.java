// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.biome;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.FlatRegionFunction;

public class ExtentBiomeCopy implements FlatRegionFunction, RegionFunction
{
    private final Extent source;
    private final Extent destination;
    private final BlockVector3 from;
    private final BlockVector3 to;
    private final Transform transform;
    
    @Deprecated
    public ExtentBiomeCopy(final Extent source, final BlockVector2 from, final Extent destination, final BlockVector2 to, final Transform transform) {
        Preconditions.checkNotNull((Object)source);
        Preconditions.checkNotNull((Object)from);
        Preconditions.checkNotNull((Object)destination);
        Preconditions.checkNotNull((Object)to);
        Preconditions.checkNotNull((Object)transform);
        this.source = source;
        this.from = from.toBlockVector3();
        this.destination = destination;
        this.to = to.toBlockVector3();
        this.transform = transform;
    }
    
    public ExtentBiomeCopy(final Extent source, final BlockVector3 from, final Extent destination, final BlockVector3 to, final Transform transform) {
        Preconditions.checkNotNull((Object)source);
        Preconditions.checkNotNull((Object)from);
        Preconditions.checkNotNull((Object)destination);
        Preconditions.checkNotNull((Object)to);
        Preconditions.checkNotNull((Object)transform);
        this.source = source;
        this.from = from;
        this.destination = destination;
        this.to = to;
        this.transform = transform;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        final BiomeType biome = this.source.getBiome(position);
        final BlockVector3 orig = position.subtract(this.from);
        final BlockVector3 transformed = this.transform.apply(orig.toVector3()).toBlockPoint().add(this.to);
        return this.destination.setBiome(transformed, biome);
    }
    
    @Deprecated
    @Override
    public boolean apply(final BlockVector2 position) throws WorldEditException {
        boolean success = false;
        for (int y = this.destination.getMinimumPoint().getY(); y <= this.destination.getMaximumPoint().getY(); ++y) {
            success |= this.apply(position.toBlockVector3(y));
        }
        return success;
    }
}
