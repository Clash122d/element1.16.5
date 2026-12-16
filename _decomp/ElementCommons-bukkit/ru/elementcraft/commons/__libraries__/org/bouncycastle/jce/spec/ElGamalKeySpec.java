// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec;

import java.security.spec.KeySpec;

public class ElGamalKeySpec implements KeySpec
{
    private ElGamalParameterSpec spec;
    
    public ElGamalKeySpec(final ElGamalParameterSpec spec) {
        this.spec = spec;
    }
    
    public ElGamalParameterSpec getParams() {
        return this.spec;
    }
}
