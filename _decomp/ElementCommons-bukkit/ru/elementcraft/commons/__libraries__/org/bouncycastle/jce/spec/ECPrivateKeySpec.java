// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec;

import java.math.BigInteger;

public class ECPrivateKeySpec extends ECKeySpec
{
    private BigInteger d;
    
    public ECPrivateKeySpec(final BigInteger d, final ECParameterSpec ecParameterSpec) {
        super(ecParameterSpec);
        this.d = d;
    }
    
    public BigInteger getD() {
        return this.d;
    }
}
