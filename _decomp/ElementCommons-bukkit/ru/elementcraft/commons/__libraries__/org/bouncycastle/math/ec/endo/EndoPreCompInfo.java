// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.endo;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.PreCompInfo;

public class EndoPreCompInfo implements PreCompInfo
{
    protected ECEndomorphism endomorphism;
    protected ECPoint mappedPoint;
    
    public ECEndomorphism getEndomorphism() {
        return this.endomorphism;
    }
    
    public void setEndomorphism(final ECEndomorphism endomorphism) {
        this.endomorphism = endomorphism;
    }
    
    public ECPoint getMappedPoint() {
        return this.mappedPoint;
    }
    
    public void setMappedPoint(final ECPoint mappedPoint) {
        this.mappedPoint = mappedPoint;
    }
}
