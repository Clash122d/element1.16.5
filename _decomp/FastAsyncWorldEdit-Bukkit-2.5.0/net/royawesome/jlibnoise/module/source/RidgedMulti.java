// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.source;

import net.royawesome.jlibnoise.Noise;
import net.royawesome.jlibnoise.Utils;
import net.royawesome.jlibnoise.NoiseQuality;
import net.royawesome.jlibnoise.module.Module;

public class RidgedMulti extends Module
{
    public static final double DEFAULT_RIDGED_FREQUENCY = 1.0;
    public static final double DEFAULT_RIDGED_LACUNARITY = 2.0;
    public static final int DEFAULT_RIDGED_OCTAVE_COUNT = 6;
    public static final NoiseQuality DEFAULT_RIDGED_QUALITY;
    public static final int DEFAULT_RIDGED_SEED = 0;
    public static final int RIDGED_MAX_OCTAVE = 30;
    double frequency;
    double lacunarity;
    NoiseQuality noiseQuality;
    int octaveCount;
    double[] SpectralWeights;
    int seed;
    
    public RidgedMulti() {
        super(0);
        this.frequency = 1.0;
        this.lacunarity = 2.0;
        this.noiseQuality = RidgedMulti.DEFAULT_RIDGED_QUALITY;
        this.octaveCount = 6;
        this.seed = 0;
        this.CalcSpectralWeights();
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
        this.octaveCount = Utils.GetMin(octaveCount, 30);
    }
    
    public int getSeed() {
        return this.seed;
    }
    
    public void setSeed(final int seed) {
        this.seed = seed;
    }
    
    protected void CalcSpectralWeights() {
        final double h = 1.0;
        double frequency = 1.0;
        this.SpectralWeights = new double[30];
        for (int i = 0; i < 30; ++i) {
            this.SpectralWeights[i] = Math.pow(frequency, -h);
            frequency *= this.lacunarity;
        }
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
        x2 *= this.frequency;
        y2 *= this.frequency;
        z2 *= this.frequency;
        double value = 0.0;
        double weight = 1.0;
        final double offset = 1.0;
        final double gain = 2.0;
        for (int curOctave = 0; curOctave < this.octaveCount; ++curOctave) {
            final double nx = Utils.MakeInt32Range(x2);
            final double ny = Utils.MakeInt32Range(y2);
            final double nz = Utils.MakeInt32Range(z2);
            final int seed = this.seed + curOctave & Integer.MAX_VALUE;
            double signal = Noise.GradientCoherentNoise3D(nx, ny, nz, seed, this.noiseQuality);
            signal = Math.abs(signal);
            signal = offset - signal;
            signal *= signal;
            signal *= weight;
            weight = signal * gain;
            if (weight > 1.0) {
                weight = 1.0;
            }
            if (weight < 0.0) {
                weight = 0.0;
            }
            value += signal * this.SpectralWeights[curOctave];
            x2 *= this.lacunarity;
            y2 *= this.lacunarity;
            z2 *= this.lacunarity;
        }
        return value * 1.25 - 1.0;
    }
    
    static {
        DEFAULT_RIDGED_QUALITY = NoiseQuality.STANDARD;
    }
}
