// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.noise.NoiseGenerator;
import com.fastasyncworldedit.core.math.MutableVector3;

public class NoiseFilter extends AbstractMask
{
    private MutableVector3 mutable;
    private NoiseGenerator noiseGenerator;
    private double density;
    
    public NoiseFilter(final NoiseGenerator noiseGenerator, final double density) {
        this.setNoiseGenerator(noiseGenerator);
        this.setDensity(density);
    }
    
    public NoiseGenerator getNoiseGenerator() {
        return this.noiseGenerator;
    }
    
    public void setNoiseGenerator(final NoiseGenerator noiseGenerator) {
        Preconditions.checkNotNull((Object)noiseGenerator);
        this.noiseGenerator = noiseGenerator;
        this.mutable = new MutableVector3();
    }
    
    public double getDensity() {
        return this.density;
    }
    
    public void setDensity(final double density) {
        Preconditions.checkArgument(density >= 0.0, (Object)"density must be >= 0");
        Preconditions.checkArgument(density <= 1.0, (Object)"density must be <= 1");
        this.density = density;
        this.mutable = new MutableVector3();
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.noiseGenerator.noise(this.mutable.setComponents(vector.getX(), vector.getZ(), vector.getZ())) <= this.density;
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return new NoiseFilter2D(this.getNoiseGenerator(), this.getDensity());
    }
    
    @Override
    public Mask copy() {
        return new NoiseFilter(this.noiseGenerator, this.density);
    }
}
