// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.geom;

import com.graphbuilder.curve.Point;

public interface Point2d extends Point
{
    void setLocation(final double p0, final double p1);
    
    double getX();
    
    double getY();
}
