// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class ScalePoint extends Module
{
    public static final double DEFAULT_SCALE_POINT_X = 1.0;
    public static final double DEFAULT_SCALE_POINT_Y = 1.0;
    public static final double DEFAULT_SCALE_POINT_Z = 1.0;
    double xScale;
    double yScale;
    double zScale;
    
    public ScalePoint() {
        super(1);
        this.xScale = 1.0;
        this.yScale = 1.0;
        this.zScale = 1.0;
    }
    
    public double getxScale() {
        return this.xScale;
    }
    
    public void setxScale(final double xScale) {
        this.xScale = xScale;
    }
    
    public double getyScale() {
        return this.yScale;
    }
    
    public void setyScale(final double yScale) {
        this.yScale = yScale;
    }
    
    public double getzScale() {
        return this.zScale;
    }
    
    public void setzScale(final double zScale) {
        this.zScale = zScale;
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
        return this.SourceModule[0].GetValue(x * this.xScale, y * this.yScale, z * this.zScale);
    }
}
