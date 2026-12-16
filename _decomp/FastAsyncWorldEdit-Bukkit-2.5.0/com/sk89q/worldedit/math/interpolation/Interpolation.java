// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.interpolation;

import com.sk89q.worldedit.math.Vector3;
import java.util.List;

public interface Interpolation
{
    void setNodes(final List<Node> nodes);
    
    Vector3 getPosition(final double position);
    
    Vector3 get1stDerivative(final double position);
    
    double arcLength(final double positionA, final double positionB);
    
    int getSegment(final double position);
}
