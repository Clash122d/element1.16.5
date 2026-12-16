// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.noise;

import net.royawesome.jlibnoise.module.Module;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.Vector3;
import net.royawesome.jlibnoise.module.source.Voronoi;

public class VoronoiNoise extends JLibNoiseGenerator<Voronoi>
{
    @Override
    protected Voronoi createModule() {
        return new Voronoi();
    }
    
    public double getFrequency() {
        return this.getModule().getFrequency();
    }
    
    public void setFrequency(final double frequency) {
        this.getModule().setFrequency(frequency);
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
