// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.math.noise.NoiseGenerator;
import java.util.function.Supplier;
import com.fastasyncworldedit.core.math.random.SimplexNoiseGenerator;
import com.sk89q.worldedit.WorldEdit;

public class SimplexPatternParser extends NoisePatternParser
{
    private static final String SIMPLEX_NAME = "simplex";
    
    public SimplexPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, "simplex", (Supplier<NoiseGenerator>)SimplexNoiseGenerator::new);
    }
}
