// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.source;

import net.royawesome.jlibnoise.MathHelper;
import net.royawesome.jlibnoise.Utils;
import net.royawesome.jlibnoise.module.Module;

public class Checkerboard extends Module
{
    public Checkerboard() {
        super(0);
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 0;
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        final int ix = MathHelper.floor(Utils.MakeInt32Range(x));
        final int iy = MathHelper.floor(Utils.MakeInt32Range(y));
        final int iz = MathHelper.floor(Utils.MakeInt32Range(z));
        return (((ix & 0x1) ^ (iy & 0x1) ^ (iz & 0x1)) != 0x0) ? -1.0 : 1.0;
    }
}
