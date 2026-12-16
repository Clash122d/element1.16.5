// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class ScaleBias extends Module
{
    public static final double DEFAULT_BIAS = 0.0;
    public static final double DEFAULT_SCALE = 1.0;
    double bias;
    double scale;
    
    public ScaleBias() {
        super(1);
        this.bias = 0.0;
        this.scale = 1.0;
    }
    
    public double getBias() {
        return this.bias;
    }
    
    public void setBias(final double bias) {
        this.bias = bias;
    }
    
    public double getScale() {
        return this.scale;
    }
    
    public void setScale(final double scale) {
        this.scale = scale;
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
        return this.SourceModule[0].GetValue(x, y, z) * this.scale + this.bias;
    }
}
