// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.endo;

import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ScaleXPointMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPointMap;

public class GLVTypeBEndomorphism implements GLVEndomorphism
{
    protected final GLVTypeBParameters parameters;
    protected final ECPointMap pointMap;
    
    public GLVTypeBEndomorphism(final ECCurve ecCurve, final GLVTypeBParameters parameters) {
        this.parameters = parameters;
        this.pointMap = new ScaleXPointMap(ecCurve.fromBigInteger(parameters.getBeta()));
    }
    
    public BigInteger[] decomposeScalar(final BigInteger bigInteger) {
        return EndoUtil.decomposeScalar(this.parameters.getSplitParams(), bigInteger);
    }
    
    public ECPointMap getPointMap() {
        return this.pointMap;
    }
    
    public boolean hasEfficientPointMap() {
        return true;
    }
}
