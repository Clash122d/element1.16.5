// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class ECPrivateKeyParameters extends ECKeyParameters
{
    private final BigInteger d;
    
    public ECPrivateKeyParameters(final BigInteger bigInteger, final ECDomainParameters ecDomainParameters) {
        super(true, ecDomainParameters);
        this.d = ecDomainParameters.validatePrivateScalar(bigInteger);
    }
    
    public BigInteger getD() {
        return this.d;
    }
}
