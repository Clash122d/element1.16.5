// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.model;

import net.royawesome.jlibnoise.MathHelper;
import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class Cylinder
{
    Module module;
    
    public Cylinder(final Module mod) {
        this.module = mod;
    }
    
    public Module getModule() {
        return this.module;
    }
    
    public void setModule(final Module mod) {
        if (mod == null) {
            throw new IllegalArgumentException("Mod cannot be null");
        }
        this.module = mod;
    }
    
    double getValue(final double angle, final double height) {
        if (this.module == null) {
            throw new NoModuleException();
        }
        final double x = MathHelper.cos(angle * 0.017453292519943295);
        final double y = height;
        final double z = MathHelper.sin(angle * 0.017453292519943295);
        return this.module.GetValue(x, y, z);
    }
}
