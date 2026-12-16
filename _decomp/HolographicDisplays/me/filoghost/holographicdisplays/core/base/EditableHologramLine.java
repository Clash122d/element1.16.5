// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

public interface EditableHologramLine
{
    void setCoordinates(final double p0, final double p1, final double p2);
    
    double getHeight();
    
    void setDeleted();
}
