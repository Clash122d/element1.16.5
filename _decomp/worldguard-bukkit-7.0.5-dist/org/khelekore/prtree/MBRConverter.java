// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

public interface MBRConverter<T>
{
    int getDimensions();
    
    double getMin(final int p0, final T p1);
    
    double getMax(final int p0, final T p1);
}
