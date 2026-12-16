// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.math.noise.NoiseGenerator;
import java.util.function.Supplier;
import com.sk89q.worldedit.math.noise.RidgedMultiFractalNoise;
import com.sk89q.worldedit.WorldEdit;

public class RidgedMultiFractalPatternParser extends NoisePatternParser
{
    private static final String RIDGED_MULTI_FRACTAL_NAME = "rmf";
    
    public RidgedMultiFractalPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, "rmf", (Supplier<NoiseGenerator>)RidgedMultiFractalNoise::new);
    }
}
