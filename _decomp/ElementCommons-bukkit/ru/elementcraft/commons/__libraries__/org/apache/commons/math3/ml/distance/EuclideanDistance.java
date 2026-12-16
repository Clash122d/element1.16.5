// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.distance;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.MathArrays;

public class EuclideanDistance implements DistanceMeasure
{
    private static final long serialVersionUID = 1717556319784040040L;
    
    public double compute(final double[] a, final double[] b) throws DimensionMismatchException {
        return MathArrays.distance(a, b);
    }
}
