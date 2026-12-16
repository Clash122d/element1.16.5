// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec;

import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;

public class ECNamedCurveParameterSpec extends ECParameterSpec
{
    private String name;
    
    public ECNamedCurveParameterSpec(final String name, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger bigInteger) {
        super(ecCurve, ecPoint, bigInteger);
        this.name = name;
    }
    
    public ECNamedCurveParameterSpec(final String name, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger bigInteger, final BigInteger bigInteger2) {
        super(ecCurve, ecPoint, bigInteger, bigInteger2);
        this.name = name;
    }
    
    public ECNamedCurveParameterSpec(final String name, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger bigInteger, final BigInteger bigInteger2, final byte[] array) {
        super(ecCurve, ecPoint, bigInteger, bigInteger2, array);
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
