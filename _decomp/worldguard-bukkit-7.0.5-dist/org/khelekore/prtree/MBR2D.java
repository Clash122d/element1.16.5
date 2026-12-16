// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

public interface MBR2D
{
    double getMinX();
    
    double getMinY();
    
    double getMaxX();
    
    double getMaxY();
    
    MBR2D union(final MBR2D p0);
    
    boolean intersects(final MBR2D p0);
}
