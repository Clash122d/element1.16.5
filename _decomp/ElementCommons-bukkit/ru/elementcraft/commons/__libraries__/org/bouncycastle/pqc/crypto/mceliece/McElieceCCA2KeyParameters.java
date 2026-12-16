// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class McElieceCCA2KeyParameters extends AsymmetricKeyParameter
{
    private String params;
    
    public McElieceCCA2KeyParameters(final boolean b, final String params) {
        super(b);
        this.params = params;
    }
    
    public String getDigest() {
        return this.params;
    }
}
