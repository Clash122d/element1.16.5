// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.imaginary;

public interface Imaginaryd
{
    Imaginaryd mul(final double p0);
    
    Imaginaryd div(final double p0);
    
    Imaginaryd conjugate();
    
    Imaginaryd invert();
    
    double length();
    
    double lengthSquared();
    
    Imaginaryd normalize();
    
    Imaginaryf toFloat();
    
    Imaginaryd toDouble();
}
