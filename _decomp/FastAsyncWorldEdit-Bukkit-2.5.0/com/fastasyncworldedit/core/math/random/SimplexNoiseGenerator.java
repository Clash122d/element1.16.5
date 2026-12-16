// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.random;

import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.noise.NoiseGenerator;

public class SimplexNoiseGenerator implements NoiseGenerator
{
    @Override
    public float noise(final Vector2 position) {
        return this.convert(SimplexNoise.noise(position.getX(), position.getZ()));
    }
    
    @Override
    public float noise(final Vector3 position) {
        return this.convert(SimplexNoise.noise(position.getX(), position.getY(), position.getZ()));
    }
    
    private float convert(final double d) {
        return (float)((d + 1.0) * 0.5);
    }
}
