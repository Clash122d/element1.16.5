// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.biome;

import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.function.pattern.BiomePattern;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.FlatRegionFunction;

public class BiomeReplace implements FlatRegionFunction, RegionFunction
{
    private final Extent extent;
    private final BiomePattern biome;
    
    public BiomeReplace(final Extent extent, final BiomeType biome) {
        this(extent, (BiomePattern)biome);
    }
    
    public BiomeReplace(final Extent extent, final BiomePattern pattern) {
        Preconditions.checkNotNull((Object)extent);
        Preconditions.checkNotNull((Object)pattern);
        this.extent = extent;
        this.biome = pattern;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        return this.extent.setBiome(position, this.biome.applyBiome(position));
    }
    
    @Deprecated
    @Override
    public boolean apply(final BlockVector2 position) throws WorldEditException {
        boolean success = false;
        for (int y = this.extent.getMinimumPoint().getY(); y <= this.extent.getMaximumPoint().getY(); ++y) {
            success |= this.apply(position.toBlockVector3(y));
        }
        return success;
    }
}
