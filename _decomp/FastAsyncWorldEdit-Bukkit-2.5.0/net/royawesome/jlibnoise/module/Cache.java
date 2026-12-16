// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module;

import net.royawesome.jlibnoise.exception.NoModuleException;

public class Cache extends Module
{
    double cachedValue;
    boolean isCached;
    double xCache;
    double yCache;
    double zCache;
    
    public Cache() {
        super(1);
        this.isCached = false;
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 1;
    }
    
    @Override
    public void SetSourceModule(final int index, final Module sourceModule) {
        super.SetSourceModule(index, sourceModule);
        this.isCached = false;
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        if (this.SourceModule[0] == null) {
            throw new NoModuleException();
        }
        if (!this.isCached || x != this.xCache || y != this.yCache || z != this.zCache) {
            this.cachedValue = this.SourceModule[0].GetValue(x, y, z);
            this.xCache = x;
            this.yCache = y;
            this.zCache = z;
        }
        this.isCached = true;
        return this.cachedValue;
    }
}
