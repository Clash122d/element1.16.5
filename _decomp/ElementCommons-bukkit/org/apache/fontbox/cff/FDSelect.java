// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

public abstract class FDSelect
{
    protected final CFFCIDFont owner;
    
    public FDSelect(final CFFCIDFont owner) {
        this.owner = owner;
    }
    
    public abstract int getFDIndex(final int p0);
}
