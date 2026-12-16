// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class Exponent extends Module
{
    public static final double DEFAULT_EXPONENT = 1.0;
    protected double exponent;
    
    public Exponent() {
        super(1);
        this.exponent = 1.0;
    }
    
    public double getExponent() {
        return this.exponent;
    }
    
    public void setExponent(final double exponent) {
        this.exponent = exponent;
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
        final double value = this.SourceModule[0].GetValue(x, y, z);
        return Math.pow(Math.abs((value + 1.0) / 2.0), this.exponent) * 2.0 - 1.0;
    }
}
