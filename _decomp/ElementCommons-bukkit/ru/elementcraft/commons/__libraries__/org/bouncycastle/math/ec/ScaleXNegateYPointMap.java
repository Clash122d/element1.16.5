// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec;

public class ScaleXNegateYPointMap implements ECPointMap
{
    protected final ECFieldElement scale;
    
    public ScaleXNegateYPointMap(final ECFieldElement scale) {
        this.scale = scale;
    }
    
    public ECPoint map(final ECPoint ecPoint) {
        return ecPoint.scaleXNegateY(this.scale);
    }
}
