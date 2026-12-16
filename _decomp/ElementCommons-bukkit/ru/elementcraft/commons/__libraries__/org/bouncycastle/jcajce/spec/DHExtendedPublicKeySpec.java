// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class DHExtendedPublicKeySpec extends DHPublicKeySpec
{
    private final DHParameterSpec params;
    
    public DHExtendedPublicKeySpec(final BigInteger y, final DHParameterSpec params) {
        super(y, params.getP(), params.getG());
        this.params = params;
    }
    
    public DHParameterSpec getParams() {
        return this.params;
    }
}
