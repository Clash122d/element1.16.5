// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Collection;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Set;

public class BiomeMask extends AbstractExtentMask
{
    private final Set<BiomeType> biomes;
    
    public BiomeMask(final Extent extent, final Collection<BiomeType> biomes) {
        super(extent);
        this.biomes = new HashSet<BiomeType>();
        Preconditions.checkNotNull((Object)biomes);
        this.biomes.addAll(biomes);
    }
    
    public BiomeMask(final Extent extent, final BiomeType... biome) {
        this(extent, Arrays.asList((BiomeType[])Preconditions.checkNotNull((Object)biome)));
    }
    
    public void add(final Collection<BiomeType> biomes) {
        Preconditions.checkNotNull((Object)biomes);
        this.biomes.addAll(biomes);
    }
    
    public void add(final BiomeType... biome) {
        this.add(Arrays.asList((BiomeType[])Preconditions.checkNotNull((Object)biome)));
    }
    
    public Collection<BiomeType> getBiomes() {
        return this.biomes;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final BiomeType biome = this.getExtent().getBiome(vector);
        return this.biomes.contains(biome);
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask copy() {
        return new BiomeMask(this.getExtent(), new HashSet<BiomeType>(this.biomes));
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 position) {
        final BiomeType biome = this.getExtent().getBiome(position);
        return this.biomes.contains(biome);
    }
}
