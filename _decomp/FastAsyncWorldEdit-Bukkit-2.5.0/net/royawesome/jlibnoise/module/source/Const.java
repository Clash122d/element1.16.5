// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.source;

import net.royawesome.jlibnoise.module.Module;

public class Const extends Module
{
    double value;
    
    public Const() {
        super(0);
        this.value = 0.0;
    }
    
    public double getValue() {
        return this.value;
    }
    
    public void setValue(final double value) {
        this.value = value;
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 0;
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        return this.value;
    }
}
