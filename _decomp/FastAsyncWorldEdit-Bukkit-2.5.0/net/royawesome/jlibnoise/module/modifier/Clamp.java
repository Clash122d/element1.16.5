// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class Clamp extends Module
{
    double lowerBound;
    double upperBound;
    
    public Clamp() {
        super(1);
        this.lowerBound = 0.0;
        this.upperBound = 1.0;
    }
    
    public double getLowerBound() {
        return this.lowerBound;
    }
    
    public void setLowerBound(final double lowerBound) {
        this.lowerBound = lowerBound;
    }
    
    public double getUpperBound() {
        return this.upperBound;
    }
    
    public void setUpperBound(final double upperBound) {
        this.upperBound = upperBound;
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
        if (value < this.lowerBound) {
            return this.lowerBound;
        }
        if (value > this.upperBound) {
            return this.upperBound;
        }
        return value;
    }
}
