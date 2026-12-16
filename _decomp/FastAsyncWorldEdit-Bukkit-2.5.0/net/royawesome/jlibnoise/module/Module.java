// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module;

import net.royawesome.jlibnoise.exception.NoModuleException;

public abstract class Module
{
    protected Module[] SourceModule;
    
    public Module(final int sourceModuleCount) {
        this.SourceModule = null;
        if (sourceModuleCount > 0) {
            this.SourceModule = new Module[sourceModuleCount];
            for (int i = 0; i < sourceModuleCount; ++i) {
                this.SourceModule[i] = null;
            }
        }
        else {
            this.SourceModule = null;
        }
    }
    
    public Module getSourceModule(final int index) {
        if (index >= this.GetSourceModuleCount() || index < 0 || this.SourceModule[index] == null) {
            throw new NoModuleException();
        }
        return this.SourceModule[index];
    }
    
    public void SetSourceModule(final int index, final Module sourceModule) {
        if (this.SourceModule == null) {
            return;
        }
        if (index >= this.GetSourceModuleCount() || index < 0) {
            throw new IllegalArgumentException("Index must be between 0 and GetSourceMoudleCount()");
        }
        this.SourceModule[index] = sourceModule;
    }
    
    public abstract int GetSourceModuleCount();
    
    public abstract double GetValue(final double p0, final double p1, final double p2);
}
