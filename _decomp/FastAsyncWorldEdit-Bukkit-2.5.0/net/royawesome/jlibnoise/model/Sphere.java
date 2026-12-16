// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.model;

import net.royawesome.jlibnoise.Utils;
import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class Sphere
{
    Module module;
    
    public Sphere(final Module module) {
        if (module == null) {
            throw new IllegalArgumentException("module cannot be null");
        }
        this.module = module;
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
    
    public double getValue(final double lat, final double log) {
        if (this.module == null) {
            throw new NoModuleException();
        }
        final double[] vec = Utils.LatLonToXYZ(lat, log);
        return this.module.GetValue(vec[0], vec[1], vec[2]);
    }
}
