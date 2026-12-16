// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public interface ValueVectorListener
{
    void valueChanged(final ValueVector p0, final int p1, final double p2);
    
    void valueInserted(final ValueVector p0, final int p1, final double p2);
    
    void valueRemoved(final ValueVector p0, final int p1, final double p2);
}
