// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.matrix;

import com.flowpowered.math.vector.Vectorf;

public interface Matrixf
{
    float get(final int p0, final int p1);
    
    Vectorf getRow(final int p0);
    
    Vectorf getColumn(final int p0);
    
    Matrixf mul(final float p0);
    
    Matrixf div(final float p0);
    
    Matrixf pow(final float p0);
    
    Matrixf ceil();
    
    Matrixf floor();
    
    Matrixf round();
    
    Matrixf abs();
    
    Matrixf negate();
    
    Matrixf transpose();
    
    float trace();
    
    float determinant();
    
    Matrixf invert();
    
    float[] toArray(final boolean p0);
    
    Matrixf toFloat();
    
    Matrixd toDouble();
}
