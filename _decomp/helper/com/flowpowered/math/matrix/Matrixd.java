// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.matrix;

import com.flowpowered.math.vector.Vectord;

public interface Matrixd
{
    double get(final int p0, final int p1);
    
    Vectord getRow(final int p0);
    
    Vectord getColumn(final int p0);
    
    Matrixd mul(final double p0);
    
    Matrixd div(final double p0);
    
    Matrixd pow(final double p0);
    
    Matrixd ceil();
    
    Matrixd floor();
    
    Matrixd round();
    
    Matrixd abs();
    
    Matrixd negate();
    
    Matrixd transpose();
    
    double trace();
    
    double determinant();
    
    Matrixd invert();
    
    double[] toArray(final boolean p0);
    
    Matrixf toFloat();
    
    Matrixd toDouble();
}
