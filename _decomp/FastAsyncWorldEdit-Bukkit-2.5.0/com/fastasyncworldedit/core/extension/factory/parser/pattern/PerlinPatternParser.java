// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.math.noise.NoiseGenerator;
import java.util.function.Supplier;
import com.sk89q.worldedit.math.noise.PerlinNoise;
import com.sk89q.worldedit.WorldEdit;

public class PerlinPatternParser extends NoisePatternParser
{
    private static final String PERLIN_NAME = "perlin";
    
    public PerlinPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, "perlin", (Supplier<NoiseGenerator>)PerlinNoise::new);
    }
}
