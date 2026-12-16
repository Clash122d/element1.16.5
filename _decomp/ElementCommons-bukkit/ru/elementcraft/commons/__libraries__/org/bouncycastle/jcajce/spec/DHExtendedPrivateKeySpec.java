// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class DHExtendedPrivateKeySpec extends DHPrivateKeySpec
{
    private final DHParameterSpec params;
    
    public DHExtendedPrivateKeySpec(final BigInteger x, final DHParameterSpec params) {
        super(x, params.getP(), params.getG());
        this.params = params;
    }
    
    public DHParameterSpec getParams() {
        return this.params;
    }
}
