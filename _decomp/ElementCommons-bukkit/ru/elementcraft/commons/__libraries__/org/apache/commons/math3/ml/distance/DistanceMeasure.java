// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.distance;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import java.io.Serializable;

public interface DistanceMeasure extends Serializable
{
    double compute(final double[] p0, final double[] p1) throws DimensionMismatchException;
}
