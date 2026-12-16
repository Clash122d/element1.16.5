// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.source;

import net.royawesome.jlibnoise.Utils;
import net.royawesome.jlibnoise.MathHelper;
import net.royawesome.jlibnoise.module.Module;

public class Cylinders extends Module
{
    public static final double DEFAULT_CYLINDERS_FREQUENCY = 1.0;
    double frequency;
    
    public Cylinders() {
        super(0);
        this.frequency = 1.0;
    }
    
    public double getFrequency() {
        return this.frequency;
    }
    
    public void setFrequency(final double frequency) {
        this.frequency = frequency;
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 0;
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        double z2 = z;
        double x2 = x;
        x2 *= this.frequency;
        z2 *= this.frequency;
        final double distFromCenter = MathHelper.sqrt(x2 * x2 + z2 * z2);
        final double distFromSmallerSphere = distFromCenter - MathHelper.floor(distFromCenter);
        final double distFromLargerSphere = 1.0 - distFromSmallerSphere;
        final double nearestDist = Utils.GetMin(distFromSmallerSphere, distFromLargerSphere);
        return 1.0 - nearestDist * 4.0;
    }
}
