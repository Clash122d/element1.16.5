// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.heightmap;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.Vector3;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.sk89q.worldedit.math.transform.AffineTransform;

public class RotatableHeightMap extends AbstractDelegateHeightMap
{
    private AffineTransform transform;
    private final MutableVector3 mutable;
    
    public RotatableHeightMap(final HeightMap parent) {
        super(parent);
        this.mutable = new MutableVector3();
        this.transform = new AffineTransform();
    }
    
    public void rotate(final double angle) {
        this.transform = this.transform.rotateY(angle);
    }
    
    @Override
    public double getHeight(final int x, final int z) {
        this.mutable.mutX(x);
        this.mutable.mutZ(z);
        final BlockVector3 pos = this.transform.apply(this.mutable.setComponents(x, 0, z)).toBlockPoint();
        return super.getHeight(pos.getBlockX(), pos.getBlockZ());
    }
}
