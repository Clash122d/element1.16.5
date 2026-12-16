// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.model;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class Line
{
    boolean attenuate;
    Module module;
    double x0;
    double x1;
    double y0;
    double y1;
    double z0;
    double z1;
    
    public Line(final Module module) {
        this.attenuate = false;
        this.x0 = 0.0;
        this.x1 = 1.0;
        this.y0 = 0.0;
        this.y1 = 1.0;
        this.z0 = 0.0;
        this.z1 = 1.0;
        if (module == null) {
            throw new IllegalArgumentException("module cannot be null");
        }
        this.module = module;
    }
    
    public boolean attenuate() {
        return this.attenuate;
    }
    
    public void setAttenuate(final boolean att) {
        this.attenuate = att;
    }
    
    public void setStartPoint(final double x, final double y, final double z) {
        this.x0 = x;
        this.y0 = y;
        this.z0 = z;
    }
    
    public void setEndPoint(final double x, final double y, final double z) {
        this.x1 = x;
        this.y1 = y;
        this.z1 = z;
    }
    
    public Module getModule() {
        return this.module;
    }
    
    public void setModule(final Module module) {
        if (module == null) {
            throw new IllegalArgumentException("module cannot be null");
        }
        this.module = module;
    }
    
    public double getValue(final double p) {
        if (this.module == null) {
            throw new NoModuleException();
        }
        final double x = (this.x1 - this.x0) * p + this.x0;
        final double y = (this.y1 - this.y0) * p + this.y0;
        final double z = (this.z1 - this.z0) * p + this.z0;
        final double value = this.module.GetValue(x, y, z);
        if (this.attenuate) {
            return p * (1.0 - p) * 4.0 * value;
        }
        return value;
    }
}
