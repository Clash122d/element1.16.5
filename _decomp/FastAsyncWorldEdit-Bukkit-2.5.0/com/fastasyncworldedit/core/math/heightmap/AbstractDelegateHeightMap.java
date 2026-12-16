// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.heightmap;

public class AbstractDelegateHeightMap implements HeightMap
{
    private final HeightMap parent;
    
    public AbstractDelegateHeightMap(final HeightMap parent) {
        this.parent = parent;
    }
    
    @Override
    public double getHeight(final int x, final int z) {
        return this.parent.getHeight(x, z);
    }
    
    @Override
    public void setSize(final int size) {
        this.parent.setSize(size);
    }
}
