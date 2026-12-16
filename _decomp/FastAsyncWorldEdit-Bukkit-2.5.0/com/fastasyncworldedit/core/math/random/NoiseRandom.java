// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.random;

import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.noise.NoiseGenerator;

record NoiseRandom(NoiseGenerator generator, double scale) implements SimpleRandom {
    @Override
    public double nextDouble(final int x, final int y, final int z) {
        return this.cap(this.generator.noise(Vector3.at(x, y, z).multiply(this.scale)));
    }
    
    private double cap(final double d) {
        if (d >= 1.0) {
            return 0.9999999999999999;
        }
        return d;
    }
}
