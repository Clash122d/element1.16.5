// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

public class SimplePointND implements PointND
{
    private final double[] ords;
    
    public SimplePointND(final double... ords) {
        this.ords = ords;
    }
    
    @Override
    public int getDimensions() {
        return this.ords.length;
    }
    
    @Override
    public double getOrd(final int axis) {
        return this.ords[axis];
    }
}
