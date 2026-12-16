// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.rtree;

public interface Spatial
{
    float min(final int p0);
    
    void setMin(final int p0, final float p1);
    
    float max(final int p0);
    
    void setMax(final int p0, final float p1);
    
    Spatial clone(final long p0);
    
    long getId();
    
    boolean isNull();
    
    boolean equalsIgnoringId(final Spatial p0);
}
