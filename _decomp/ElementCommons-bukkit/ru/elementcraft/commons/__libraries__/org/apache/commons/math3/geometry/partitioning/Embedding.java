// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.partitioning;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Point;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Space;

public interface Embedding<S extends Space, T extends Space>
{
    Point<T> toSubSpace(final Point<S> p0);
    
    Point<S> toSpace(final Point<T> p0);
}
