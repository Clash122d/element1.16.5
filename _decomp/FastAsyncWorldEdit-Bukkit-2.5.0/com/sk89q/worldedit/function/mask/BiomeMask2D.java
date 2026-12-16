// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.math.BlockVector2;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Collection;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Set;
import com.sk89q.worldedit.extent.Extent;

@Deprecated
public class BiomeMask2D extends AbstractMask2D
{
    private final Extent extent;
    private final Set<BiomeType> biomes;
    
    public BiomeMask2D(final Extent extent, final Collection<BiomeType> biomes) {
        this.biomes = new HashSet<BiomeType>();
        Preconditions.checkNotNull((Object)extent);
        Preconditions.checkNotNull((Object)biomes);
        this.extent = extent;
        this.biomes.addAll(biomes);
    }
    
    public BiomeMask2D(final Extent extent, final BiomeType... biome) {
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
    public boolean test(final BlockVector2 vector) {
        final BiomeType biome = this.extent.getBiome(vector);
        return this.biomes.contains(biome);
    }
    
    @Override
    public Mask2D copy2D() {
        return new BiomeMask2D(this.extent, new HashSet<BiomeType>(this.biomes));
    }
}
