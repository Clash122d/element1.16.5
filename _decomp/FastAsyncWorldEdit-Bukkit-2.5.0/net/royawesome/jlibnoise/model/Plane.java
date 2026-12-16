// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.model;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class Plane
{
    Module module;
    
    public Plane(final Module module) {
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
    
    double getValue(final double x, final double z) {
        if (this.module == null) {
            throw new NoModuleException();
        }
        return this.module.GetValue(x, 0.0, z);
    }
}
