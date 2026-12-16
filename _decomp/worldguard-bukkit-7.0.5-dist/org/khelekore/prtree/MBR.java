// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

public interface MBR
{
    int getDimensions();
    
    double getMin(final int p0);
    
    double getMax(final int p0);
    
    MBR union(final MBR p0);
    
    boolean intersects(final MBR p0);
    
     <T> boolean intersects(final T p0, final MBRConverter<T> p1);
}
