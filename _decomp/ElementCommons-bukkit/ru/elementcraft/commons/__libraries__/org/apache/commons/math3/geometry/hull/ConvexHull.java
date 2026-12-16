// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.hull;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.InsufficientDataException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.partitioning.Region;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Point;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Space;

public interface ConvexHull<S extends Space, P extends Point<S>> extends Serializable
{
    P[] getVertices();
    
    Region<S> createRegion() throws InsufficientDataException;
}
