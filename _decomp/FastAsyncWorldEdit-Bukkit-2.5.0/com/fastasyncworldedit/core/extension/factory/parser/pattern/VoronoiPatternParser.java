// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.math.noise.NoiseGenerator;
import java.util.function.Supplier;
import com.sk89q.worldedit.math.noise.VoronoiNoise;
import com.sk89q.worldedit.WorldEdit;

public class VoronoiPatternParser extends NoisePatternParser
{
    private static final String VORONOI_NAME = "voronoi";
    
    public VoronoiPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, "voronoi", (Supplier<NoiseGenerator>)VoronoiNoise::new);
    }
}
