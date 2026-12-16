// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.partitioning;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Point;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Space;

public interface Transform<S extends Space, T extends Space>
{
    Point<S> apply(final Point<S> p0);
    
    Hyperplane<S> apply(final Hyperplane<S> p0);
    
    SubHyperplane<T> apply(final SubHyperplane<T> p0, final Hyperplane<S> p1, final Hyperplane<S> p2);
}
