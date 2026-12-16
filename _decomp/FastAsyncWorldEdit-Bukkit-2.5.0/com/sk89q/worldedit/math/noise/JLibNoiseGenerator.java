// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.noise;

import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.Vector2;
import java.util.Random;
import net.royawesome.jlibnoise.module.Module;

abstract class JLibNoiseGenerator<V extends Module> implements NoiseGenerator
{
    private static final Random RANDOM;
    private final V module;
    
    JLibNoiseGenerator() {
        this.module = this.createModule();
        this.setSeed(JLibNoiseGenerator.RANDOM.nextInt());
    }
    
    protected abstract V createModule();
    
    protected V getModule() {
        return this.module;
    }
    
    public abstract void setSeed(final int seed);
    
    public abstract int getSeed();
    
    @Override
    public float noise(final Vector2 position) {
        return this.forceRange(this.module.GetValue(position.getX(), 0.0, position.getZ()));
    }
    
    @Override
    public float noise(final Vector3 position) {
        return this.forceRange(this.module.GetValue(position.getX(), position.getY(), position.getZ()));
    }
    
    private float forceRange(final double value) {
        return (float)Math.max(0.0, Math.min(1.0, value / 2.0 + 0.5));
    }
    
    static {
        RANDOM = new Random();
    }
}
