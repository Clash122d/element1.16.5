// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.math.BlockVector2;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.noise.NoiseGenerator;

public class NoiseFilter2D extends AbstractMask2D
{
    private NoiseGenerator noiseGenerator;
    private double density;
    
    public NoiseFilter2D(final NoiseGenerator noiseGenerator, final double density) {
        this.setNoiseGenerator(noiseGenerator);
        this.setDensity(density);
    }
    
    public NoiseGenerator getNoiseGenerator() {
        return this.noiseGenerator;
    }
    
    public void setNoiseGenerator(final NoiseGenerator noiseGenerator) {
        Preconditions.checkNotNull((Object)noiseGenerator);
        this.noiseGenerator = noiseGenerator;
    }
    
    public double getDensity() {
        return this.density;
    }
    
    public void setDensity(final double density) {
        Preconditions.checkArgument(density >= 0.0, (Object)"density must be >= 0");
        Preconditions.checkArgument(density <= 1.0, (Object)"density must be <= 1");
        this.density = density;
    }
    
    @Override
    public boolean test(final BlockVector2 pos) {
        return this.noiseGenerator.noise(pos.toVector2()) <= this.density;
    }
    
    @Override
    public Mask2D copy2D() {
        return new NoiseFilter2D(this.noiseGenerator, this.density);
    }
}
