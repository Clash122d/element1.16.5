// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.random;

public class GaussianRandomGenerator implements NormalizedRandomGenerator
{
    private final RandomGenerator generator;
    
    public GaussianRandomGenerator(final RandomGenerator generator) {
        this.generator = generator;
    }
    
    public double nextNormalizedDouble() {
        return this.generator.nextGaussian();
    }
}
