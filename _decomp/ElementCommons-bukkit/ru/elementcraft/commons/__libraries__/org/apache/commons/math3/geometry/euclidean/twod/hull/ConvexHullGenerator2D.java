// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.euclidean.twod.hull;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.ConvergenceException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NullArgumentException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.euclidean.twod.Euclidean2D;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.hull.ConvexHullGenerator;

public interface ConvexHullGenerator2D extends ConvexHullGenerator<Euclidean2D, Vector2D>
{
    ConvexHull2D generate(final Collection<Vector2D> p0) throws NullArgumentException, ConvergenceException;
}
