// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.noise;

import net.royawesome.jlibnoise.module.Module;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.Vector3;
import net.royawesome.jlibnoise.module.source.RidgedMulti;

public class RidgedMultiFractalNoise extends JLibNoiseGenerator<RidgedMulti>
{
    @Override
    protected RidgedMulti createModule() {
        return new RidgedMulti();
    }
    
    public double getFrequency() {
        return this.getModule().getFrequency();
    }
    
    public void setFrequency(final double frequency) {
        this.getModule().setFrequency(frequency);
    }
    
    public double getLacunarity() {
        return this.getModule().getLacunarity();
    }
    
    public void setLacunarity(final double lacunarity) {
        this.getModule().setLacunarity(lacunarity);
    }
    
    public int getOctaveCount() {
        return this.getModule().getOctaveCount();
    }
    
    public void setOctaveCount(final int octaveCount) {
        this.getModule().setOctaveCount(octaveCount);
    }
    
    @Override
    public void setSeed(final int seed) {
        this.getModule().setSeed(seed);
    }
    
    @Override
    public int getSeed() {
        return this.getModule().getSeed();
    }
}
