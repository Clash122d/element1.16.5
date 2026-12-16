// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.source.Perlin;
import net.royawesome.jlibnoise.module.Module;

public class Turbulence extends Module
{
    public static final double DEFAULT_TURBULENCE_FREQUENCY = 1.0;
    public static final double DEFAULT_TURBULENCE_POWER = 1.0;
    public static final int DEFAULT_TURBULENCE_ROUGHNESS = 3;
    public static final int DEFAULT_TURBULENCE_SEED = 0;
    double power;
    final Perlin xDistortModule;
    final Perlin yDistortModule;
    final Perlin zDistortModule;
    
    public Turbulence() {
        super(1);
        this.power = 1.0;
        this.xDistortModule = new Perlin();
        this.yDistortModule = new Perlin();
        this.zDistortModule = new Perlin();
    }
    
    public double getPower() {
        return this.power;
    }
    
    public void setPower(final double power) {
        this.power = power;
    }
    
    public int getRoughnessCount() {
        return this.xDistortModule.getOctaveCount();
    }
    
    public double getFrequency() {
        return this.xDistortModule.getFrequency();
    }
    
    public int getSeed() {
        return this.xDistortModule.getSeed();
    }
    
    public void setSeed(final int seed) {
        this.xDistortModule.setSeed(seed);
        this.yDistortModule.setSeed(seed + 1);
        this.zDistortModule.setSeed(seed + 2);
    }
    
    public void setFrequency(final double frequency) {
        this.xDistortModule.setFrequency(frequency);
        this.yDistortModule.setFrequency(frequency);
        this.zDistortModule.setFrequency(frequency);
    }
    
    public void setRoughness(final int roughness) {
        this.xDistortModule.setOctaveCount(roughness);
        this.yDistortModule.setOctaveCount(roughness);
        this.zDistortModule.setOctaveCount(roughness);
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 1;
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        if (this.SourceModule[0] == null) {
            throw new NoModuleException();
        }
        final double x2 = x + 0.189422607421875;
        final double y2 = y + 0.99371337890625;
        final double z2 = z + 0.4781646728515625;
        final double x3 = x + 0.4046478271484375;
        final double y3 = y + 0.276611328125;
        final double z3 = z + 0.9230499267578125;
        final double x4 = x + 0.82122802734375;
        final double y4 = y + 0.1710968017578125;
        final double z4 = z + 0.6842803955078125;
        final double xDistort = x + this.xDistortModule.GetValue(x2, y2, z2) * this.power;
        final double yDistort = y + this.yDistortModule.GetValue(x3, y3, z3) * this.power;
        final double zDistort = z + this.zDistortModule.GetValue(x4, y4, z4) * this.power;
        return this.SourceModule[0].GetValue(xDistort, yDistort, zDistort);
    }
}
