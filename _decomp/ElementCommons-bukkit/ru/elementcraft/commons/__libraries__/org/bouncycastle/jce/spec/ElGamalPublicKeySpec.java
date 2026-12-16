// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec;

import java.math.BigInteger;

public class ElGamalPublicKeySpec extends ElGamalKeySpec
{
    private BigInteger y;
    
    public ElGamalPublicKeySpec(final BigInteger y, final ElGamalParameterSpec elGamalParameterSpec) {
        super(elGamalParameterSpec);
        this.y = y;
    }
    
    public BigInteger getY() {
        return this.y;
    }
}
