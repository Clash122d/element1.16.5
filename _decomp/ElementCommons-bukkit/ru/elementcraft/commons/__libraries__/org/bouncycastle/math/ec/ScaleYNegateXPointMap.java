// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec;

public class ScaleYNegateXPointMap implements ECPointMap
{
    protected final ECFieldElement scale;
    
    public ScaleYNegateXPointMap(final ECFieldElement scale) {
        this.scale = scale;
    }
    
    public ECPoint map(final ECPoint ecPoint) {
        return ecPoint.scaleYNegateX(this.scale);
    }
}
