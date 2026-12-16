// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;

public class ECPublicKeyParameters extends ECKeyParameters
{
    private final ECPoint q;
    
    public ECPublicKeyParameters(final ECPoint ecPoint, final ECDomainParameters ecDomainParameters) {
        super(false, ecDomainParameters);
        this.q = ecDomainParameters.validatePublicPoint(ecPoint);
    }
    
    public ECPoint getQ() {
        return this.q;
    }
}
