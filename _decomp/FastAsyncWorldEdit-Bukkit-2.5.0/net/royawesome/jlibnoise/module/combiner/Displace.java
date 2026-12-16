// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.combiner;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class Displace extends Module
{
    public Displace() {
        super(4);
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 4;
    }
    
    public Module GetXDisplaceModule() {
        if (this.SourceModule == null || this.SourceModule[1] == null) {
            throw new NoModuleException();
        }
        return this.SourceModule[1];
    }
    
    public Module GetYDisplaceModule() {
        if (this.SourceModule == null || this.SourceModule[2] == null) {
            throw new NoModuleException();
        }
        return this.SourceModule[2];
    }
    
    public Module GetZDisplaceModule() {
        if (this.SourceModule == null || this.SourceModule[3] == null) {
            throw new NoModuleException();
        }
        return this.SourceModule[3];
    }
    
    public void SetXDisplaceModule(final Module x) {
        if (x == null) {
            throw new IllegalArgumentException("x cannot be null");
        }
        this.SourceModule[1] = x;
    }
    
    public void SetYDisplaceModule(final Module y) {
        if (y == null) {
            throw new IllegalArgumentException("y cannot be null");
        }
        this.SourceModule[2] = y;
    }
    
    public void SetZDisplaceModule(final Module z) {
        if (z == null) {
            throw new IllegalArgumentException("z cannot be null");
        }
        this.SourceModule[3] = z;
    }
    
    public void SetDisplaceModules(final Module x, final Module y, final Module z) {
        this.SetXDisplaceModule(x);
        this.SetYDisplaceModule(y);
        this.SetZDisplaceModule(z);
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        if (this.SourceModule[0] == null) {
            throw new NoModuleException();
        }
        if (this.SourceModule[1] == null) {
            throw new NoModuleException();
        }
        if (this.SourceModule[2] == null) {
            throw new NoModuleException();
        }
        if (this.SourceModule[3] == null) {
            throw new NoModuleException();
        }
        final double xDisplace = x + this.SourceModule[1].GetValue(x, y, z);
        final double yDisplace = y + this.SourceModule[2].GetValue(x, y, z);
        final double zDisplace = z + this.SourceModule[3].GetValue(x, y, z);
        return this.SourceModule[0].GetValue(xDisplace, yDisplace, zDisplace);
    }
}
