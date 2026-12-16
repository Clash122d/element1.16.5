// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.gmss;

public class GMSSPublicKeyParameters extends GMSSKeyParameters
{
    private byte[] gmssPublicKey;
    
    public GMSSPublicKeyParameters(final byte[] gmssPublicKey, final GMSSParameters gmssParameters) {
        super(false, gmssParameters);
        this.gmssPublicKey = gmssPublicKey;
    }
    
    public byte[] getPublicKey() {
        return this.gmssPublicKey;
    }
}
