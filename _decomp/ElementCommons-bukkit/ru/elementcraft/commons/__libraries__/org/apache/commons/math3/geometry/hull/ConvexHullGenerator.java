// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.hull;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.ConvergenceException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NullArgumentException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Point;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Space;

public interface ConvexHullGenerator<S extends Space, P extends Point<S>>
{
    ConvexHull<S, P> generate(final Collection<P> p0) throws NullArgumentException, ConvergenceException;
}
