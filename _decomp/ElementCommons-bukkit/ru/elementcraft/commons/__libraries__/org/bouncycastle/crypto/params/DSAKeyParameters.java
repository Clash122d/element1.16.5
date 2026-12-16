// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

public class DSAKeyParameters extends AsymmetricKeyParameter
{
    private DSAParameters params;
    
    public DSAKeyParameters(final boolean b, final DSAParameters params) {
        super(b);
        this.params = params;
    }
    
    public DSAParameters getParameters() {
        return this.params;
    }
}
