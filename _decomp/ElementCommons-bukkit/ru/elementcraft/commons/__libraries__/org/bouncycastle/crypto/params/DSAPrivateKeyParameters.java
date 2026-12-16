// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class DSAPrivateKeyParameters extends DSAKeyParameters
{
    private BigInteger x;
    
    public DSAPrivateKeyParameters(final BigInteger x, final DSAParameters dsaParameters) {
        super(true, dsaParameters);
        this.x = x;
    }
    
    public BigInteger getX() {
        return this.x;
    }
}
