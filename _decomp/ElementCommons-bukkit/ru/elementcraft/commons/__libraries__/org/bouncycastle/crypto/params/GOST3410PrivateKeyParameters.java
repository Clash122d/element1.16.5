// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class GOST3410PrivateKeyParameters extends GOST3410KeyParameters
{
    private BigInteger x;
    
    public GOST3410PrivateKeyParameters(final BigInteger x, final GOST3410Parameters gost3410Parameters) {
        super(true, gost3410Parameters);
        this.x = x;
    }
    
    public BigInteger getX() {
        return this.x;
    }
}
