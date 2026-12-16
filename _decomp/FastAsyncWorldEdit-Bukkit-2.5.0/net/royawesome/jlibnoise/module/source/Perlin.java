// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.source;

import net.royawesome.jlibnoise.Noise;
import net.royawesome.jlibnoise.Utils;
import net.royawesome.jlibnoise.NoiseQuality;
import net.royawesome.jlibnoise.module.Module;

public class Perlin extends Module
{
    public static final double DEFAULT_PERLIN_FREQUENCY = 1.0;
    public static final double DEFAULT_PERLIN_LACUNARITY = 2.0;
    public static final int DEFAULT_PERLIN_OCTAVE_COUNT = 6;
    public static final double DEFAULT_PERLIN_PERSISTENCE = 0.5;
    public static final NoiseQuality DEFAULT_PERLIN_QUALITY;
    public static final int DEFAULT_PERLIN_SEED = 0;
    public static final int PERLIN_MAX_OCTAVE = 30;
    double frequency;
    double lacunarity;
    NoiseQuality noiseQuality;
    int octaveCount;
    double persistence;
    int seed;
    
    public Perlin() {
        super(0);
        this.frequency = 1.0;
        this.lacunarity = 2.0;
        this.noiseQuality = Perlin.DEFAULT_PERLIN_QUALITY;
        this.octaveCount = 6;
        this.persistence = 0.5;
        this.seed = 0;
    }
    
    public double getFrequency() {
        return this.frequency;
    }
    
    public void setFrequency(final double frequency) {
        this.frequency = frequency;
    }
    
    public double getLacunarity() {
        return this.lacunarity;
    }
    
    public void setLacunarity(final double lacunarity) {
        this.lacunarity = lacunarity;
    }
    
    public NoiseQuality getNoiseQuality() {
        return this.noiseQuality;
    }
    
    public void setNoiseQuality(final NoiseQuality noiseQuality) {
        this.noiseQuality = noiseQuality;
    }
    
    public int getOctaveCount() {
        return this.octaveCount;
    }
    
    public void setOctaveCount(final int octaveCount) {
        if (octaveCount < 1 || octaveCount > 30) {
            throw new IllegalArgumentException("octaveCount must be between 1 and MAX OCTAVE: 30");
        }
        this.octaveCount = octaveCount;
    }
    
    public double getPersistence() {
        return this.persistence;
    }
    
    public void setPersistence(final double persistence) {
        this.persistence = persistence;
    }
    
    public int getSeed() {
        return this.seed;
    }
    
    public void setSeed(final int seed) {
        this.seed = seed;
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 0;
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        double x2 = x;
        double y2 = y;
        double z2 = z;
        double value = 0.0;
        double curPersistence = 1.0;
        x2 *= this.frequency;
        y2 *= this.frequency;
        z2 *= this.frequency;
        for (int curOctave = 0; curOctave < this.octaveCount; ++curOctave) {
            final double nx = Utils.MakeInt32Range(x2);
            final double ny = Utils.MakeInt32Range(y2);
            final double nz = Utils.MakeInt32Range(z2);
            final int seed = this.seed + curOctave;
            final double signal = Noise.GradientCoherentNoise3D(nx, ny, nz, seed, this.noiseQuality);
            value += signal * curPersistence;
            x2 *= this.lacunarity;
            y2 *= this.lacunarity;
            z2 *= this.lacunarity;
            curPersistence *= this.persistence;
        }
        return value;
    }
    
    static {
        DEFAULT_PERLIN_QUALITY = NoiseQuality.STANDARD;
    }
}
