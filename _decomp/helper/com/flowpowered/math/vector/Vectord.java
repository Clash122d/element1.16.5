// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

public interface Vectord
{
    Vectord mul(final double p0);
    
    Vectord div(final double p0);
    
    Vectord pow(final double p0);
    
    Vectord ceil();
    
    Vectord floor();
    
    Vectord round();
    
    Vectord abs();
    
    Vectord negate();
    
    double length();
    
    double lengthSquared();
    
    Vectord normalize();
    
    int getMinAxis();
    
    int getMaxAxis();
    
    double[] toArray();
    
    Vectori toInt();
    
    Vectorl toLong();
    
    Vectorf toFloat();
    
    Vectord toDouble();
}
