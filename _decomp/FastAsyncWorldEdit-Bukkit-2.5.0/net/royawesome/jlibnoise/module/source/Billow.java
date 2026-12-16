// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.source;

import net.royawesome.jlibnoise.Noise;
import net.royawesome.jlibnoise.Utils;
import net.royawesome.jlibnoise.NoiseQuality;
import net.royawesome.jlibnoise.module.Module;

public class Billow extends Module
{
    public static final double DEFAULT_BILLOW_FREQUENCY = 1.0;
    public static final double DEFAULT_BILLOW_LACUNARITY = 2.0;
    public static final int DEFAULT_BILLOW_OCTAVE_COUNT = 6;
    public static final double DEFAULT_BILLOW_PERSISTENCE = 0.5;
    public static final NoiseQuality DEFAULT_BILLOW_QUALITY;
    public static final int DEFAULT_BILLOW_SEED = 0;
    public static final int BILLOW_MAX_OCTAVE = 30;
    protected double frequency;
    protected double lacunarity;
    protected NoiseQuality quality;
    protected double persistence;
    protected int seed;
    protected int octaveCount;
    
    public Billow() {
        super(0);
        this.frequency = 1.0;
        this.lacunarity = 2.0;
        this.quality = Billow.DEFAULT_BILLOW_QUALITY;
        this.persistence = 0.5;
        this.seed = 0;
        this.octaveCount = 6;
    }
    
    public int getOctaveCount() {
        return this.octaveCount;
    }
    
    public void setOctaveCount(final int octaveCount) {
        if (octaveCount < 1 || octaveCount > 30) {
            throw new IllegalArgumentException("octaveCount must be between 1 and BILLOW_MAX_OCTAVE: 30");
        }
        this.octaveCount = octaveCount;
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
    
    public NoiseQuality getQuality() {
        return this.quality;
    }
    
    public void setQuality(final NoiseQuality quality) {
        this.quality = quality;
    }
    
    public double getPersistence() {
        return this.persistence;
    }
    
    public void setPersistence(final double persistance) {
        this.persistence = persistance;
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
        double z2 = z;
        double y2 = y;
        double x2 = x;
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
            double signal = Noise.GradientCoherentNoise3D(nx, ny, nz, seed, this.quality);
            signal = 2.0 * Math.abs(signal) - 1.0;
            value += signal * curPersistence;
            x2 *= this.lacunarity;
            y2 *= this.lacunarity;
            z2 *= this.lacunarity;
            curPersistence *= this.persistence;
        }
        value += 0.5;
        return value;
    }
    
    static {
        DEFAULT_BILLOW_QUALITY = NoiseQuality.STANDARD;
    }
}
