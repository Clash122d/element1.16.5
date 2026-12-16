// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import org.bukkit.util.Vector;

public class EyeHeightBoundingBox extends BoundingBox
{
    public double eyeHeight;
    
    public EyeHeightBoundingBox(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ, final double eyeHeight) {
        super(minX, minY, minZ, maxX, maxY, maxZ);
        this.eyeHeight = eyeHeight;
    }
    
    public Vector getCenter() {
        final double cx = (this.minX + this.maxX) / 2.0;
        final double cy = (this.minY + this.maxY) / 2.0;
        final double cz = (this.minZ + this.maxZ) / 2.0;
        return new Vector(-cx, cy, -cz);
    }
}
